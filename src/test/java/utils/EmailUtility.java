package utils;

import lombok.extern.slf4j.Slf4j;

import javax.mail.*;
import javax.mail.event.MessageCountEvent;
import javax.mail.event.MessageCountListener;
import javax.mail.search.AndTerm;
import javax.mail.search.FlagTerm;
import javax.mail.search.SearchTerm;
import java.util.Properties;

@Slf4j
public class EmailUtility {

    public static Session createPop3Session(String host, String port) {
        Properties properties = new Properties();
        properties.put("mail.pop3.host", host);
        properties.put("mail.pop3.port", port);
        properties.put("mail.pop3.starttls.enable", "true");
        properties.put("mail.store.protocol", "pop3s");

        return Session.getDefaultInstance(properties);
    }

    public static Session createImapSession(String host, String port) {
        Properties properties = new Properties();

        // server setting
        properties.put("mail.imap.host", host);
        properties.put("mail.imap.port", port);
        properties.put("mail.store.protocol", "imap");

        // SSL setting
        properties.setProperty("mail.imap.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        properties.setProperty("mail.imap.socketFactory.fallback", "false");
        properties.setProperty("mail.imap.socketFactory.port", String.valueOf(port));

        return Session.getDefaultInstance(properties);
    }

    public static SearchTerm getUnreadSearchTerm() {
        return new FlagTerm(new Flags(Flags.Flag.SEEN), false);
    }

    public static SearchTerm getRecentSerchTerm() {
        return new FlagTerm(new Flags(Flags.Flag.RECENT), true);
    }

    public static SearchTerm getUnreadCustomSearchTerm(SearchTerm customSearchTerm) {
        return getCombinedSearchTerm(getUnreadSearchTerm(), customSearchTerm);
    }

    public static SearchTerm getCombinedSearchTerm(SearchTerm... searchTerms) {
        return new AndTerm(searchTerms);
    }

    public static void printInbox(String host, String storeType, String user,
                             String password) {
        try {

            //create properties field
            Properties properties = new Properties();
            properties.put("mail.pop3.host", host);
            properties.put("mail.pop3.port", "995");
            properties.put("mail.pop3.starttls.enable", "true");

            Session emailSession = Session.getDefaultInstance(properties);

            //create the POP3 store object and connect with the pop server
            Store store = emailSession.getStore("pop3s");
            store.connect(host, user, password);

            //create the folder object and open it
            Folder emailFolder = store.getFolder("INBOX");
            emailFolder.open(Folder.READ_ONLY);
            emailFolder.addMessageCountListener(new MessageCountListener() {
                @Override
                public void messagesAdded(MessageCountEvent messageCountEvent) {
                    
                }

                @Override
                public void messagesRemoved(MessageCountEvent messageCountEvent) {

                }
            });

            // retrieve the messages from the folder in an array and print it
            Message[] messages = emailFolder.getMessages();
            System.out.println("messages.length---" + messages.length);
            int limit = Math.min(messages.length, 5);
            for (int i = 0, n = limit; i < n; i++) {
                Message message = messages[i];
                log.info("---------------------------------");
                log.info("Email Number {}", i + 1);
                log.info("Subject: {}", message.getSubject());
                log.info("From: {}", message.getFrom()[0]);
                log.info("Text: {}", message.getContent().toString());
            }

            //close the store and folder objects
            emailFolder.close(false);
            store.close();

        } catch (NoSuchProviderException e) {
            e.printStackTrace();
        } catch (MessagingException e) {
            log.error("error: "+e.getLocalizedMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
