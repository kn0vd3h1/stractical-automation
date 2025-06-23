package utils;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtil {

    public static String getQueryParamValueFromUrl(String url, String paramKey) {
        try {
            URL _url = new URL(url);
            String urlQuery = _url.getQuery();
            if (urlQuery != null) {
                String paramValue = getQueryMap(urlQuery).get(paramKey);
                if (paramValue != null)
                    return paramValue;
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();

        }

        return "";
    }

    public static String parseTextIntoMultipleContains(String text, boolean escapeWholeText) {
        if (escapeWholeText) {
            String escaper = text.contains("\"")? "'" : "\"";
            return "contains(.,"+escaper+text+escaper+")";
        }
        StringBuilder compactContainsString = new StringBuilder();
        Matcher m = Pattern.compile("([^']\\S*|'.+?')\\s*").matcher(text);
        int i = 0;
        while (m.find()) {
            if (i > 0)
                compactContainsString.append(" and ");

            String escaper = m.group(1).contains("\"")? "'" : "\"";
            compactContainsString
                    .append("contains(.,")
                    .append(escaper)
                    .append(m.group(1))
                    .append(escaper)
                    .append(")");
            i++;
        }

        return compactContainsString.toString();
    }

    public static String removeTrailingSlash(String text) {
        if (text.endsWith("/")) {
            text = text.substring(0, text.length() - 1);
        }
        return text;
    }

    //removes unwanted trailing slash in the url endpoint
    public static String urlNormalizer(String url) throws MalformedURLException {
        try {
            URL _url = new URL(url);
            StringBuilder urlBuilder = new StringBuilder(StringUtil.removeTrailingSlash(getUrlWithoutParameters(url)));
            if (_url.getQuery() != null) {
                urlBuilder.append("?");
                urlBuilder.append(_url.getQuery());
            }

            return urlBuilder.toString();
        } catch (MalformedURLException | URISyntaxException e) {
            throw new MalformedURLException();
        }
    }

    private static String getUrlWithoutParameters(String url) throws URISyntaxException {
        URI uri = new URI(url);
        return new URI(uri.getScheme(),
                uri.getAuthority(),
                uri.getPath(),
                null, // Ignore the query part of the input url
                uri.getFragment()).toString();
    }

    public static String getUrlWithoutHashtag(String url) {
        if (url.contains("#"))
            url = url.split("#")[0];
        return url;
    }

    private static Map<String, String> getQueryMap(String query) {
        String[] params = query.split("&");
        Map<String, String> map = new HashMap<String, String>();

        for (String param : params) {
            String name = param.split("=")[0];
            String value = param.split("=")[1];
            map.put(name, value);
        }
        return map;
    }
}
