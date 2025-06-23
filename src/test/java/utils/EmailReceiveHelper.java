package utils;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import javax.mail.*;
import javax.mail.internet.MimeMultipart;
import java.io.IOException;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
public class EmailReceiveHelper {
    private static final String GMAIL_IMAP_HOST = "imap.gmail.com";
    private static final String GMAIL_IMAP_PORT = "993";

    private static final Pattern urlPattern = Pattern.compile(
            "(?:^|[\\W])(http(s?):\\/\\/|www\\.)"
                    + "(([\\w\\-]+\\.){1,}?([\\w\\-.~]+\\/?)*"
                    + "[\\p{Alnum}.,%_=?&#\\-+()\\[\\]\\*$~@!:/{};']*)",
            Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);

    private static final Pattern hrefPattern = Pattern.compile("\\s*(?i)href\\s*=\\s*(\\\"([^\"]*\\\")|'[^']*'|([^'\">\\s]+))");

    @Getter
    private final Session emailSession;
    private final int waitSec;
    private final Pattern anchorPattern;
    private Folder emailFolder;
    private Store emailStore;

    public EmailReceiveHelper() {
        emailSession = EmailUtility.createImapSession(GMAIL_IMAP_HOST, GMAIL_IMAP_PORT);//use this param for POP server: GMAIL_POP3_HOST, GMAIL_POP3_PORT
        waitSec = 3;
        anchorPattern = Pattern.compile("(?i)<a([^>]+)>"+ "FORGOT_PASSWORD_BTN_TEXT" +"</a>");
    }

    private Message connect(String email, String password) throws MessagingException {
        log.info("Connect to inbox...");
        emailStore = emailSession.getStore();
        emailStore.connect(GMAIL_IMAP_HOST, email, password);

        //create the folder object and open it
        emailFolder = emailStore.getFolder("INBOX");
        emailFolder.open(Folder.READ_WRITE);
        return emailFolder.getMessage(emailFolder.getMessageCount());
    }

    public boolean checkEmailBeforeSubmit(String email, String password, Date beforeSubmitDate) throws MessagingException {
        if (connect(email, password).getReceivedDate().getTime() > beforeSubmitDate.getTime()){
            emailFolder.close(false);
            emailStore.close();
            return true;
        } else {
            emailFolder.close(false);
            emailStore.close();
            return false;
        }
    }

    private String getTextFromMessage(Message message) throws MessagingException, IOException {
        String result = "";
        if (message.isMimeType("text/plain")) {
            result = message.getContent().toString();
        } else if (message.isMimeType("multipart/*")) {
            MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
            result = getTextFromMimeMultipart(mimeMultipart);
        }
        return result;
    }

    private String getTextFromMimeMultipart(
            MimeMultipart mimeMultipart)  throws MessagingException, IOException{
        StringBuilder result = new StringBuilder();
        int count = mimeMultipart.getCount();
        for (int i = 0; i < count; i++) {
            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
            if (bodyPart.isMimeType("text/plain")) {
                result.append("\n").append(bodyPart.getContent());
                break; // without break same text appears twice in my tests
            } else if (bodyPart.isMimeType("text/html")) {
                String html = (String) bodyPart.getContent();
//                result.append("\n").append(org.jsoup.Jsoup.parse(html).html());
            } else if (bodyPart.getContent() instanceof MimeMultipart){
                result.append(getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent()));


            }
        }
        return result.toString();
    }

    public String getMessageEmailBeforeSubmit(String email, String password, Date beforeSubmitDate) throws MessagingException, IOException {
        log.info("wait {} second(s) before trying to read inbox", waitSec);
        String messageContent;
        String link = "";
        Message message = connect(email, password);
        if (checkEmailBeforeSubmit(email, password, beforeSubmitDate)){
            if (message.getContent() instanceof MimeMultipart) {
                messageContent = getTextFromMessage(message);
            }else
                messageContent = message.getContent().toString();

            //extract (OTP) url
            Matcher matcher = anchorPattern.matcher(messageContent);
            if (matcher.find()) {
                Matcher urlMatcher = hrefPattern.matcher(matcher.group(0));
                if (urlMatcher.find()) {
                    link = urlMatcher.group(2);
                    link = link.replaceAll("\"","");
                }
            }
        }
        return link;
    }
}
