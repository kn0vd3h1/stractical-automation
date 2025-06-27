package utils;

import globalmanagers.Constants;
import globalmanagers.GlobalManager;
import io.cucumber.spring.ScenarioScope;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.mail.*;
import java.net.MalformedURLException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


@Component
@ScenarioScope
public class SeleniumUtil {
    public enum VerifyMethod {
        SOFT,
        HARD,
        IGNORETRAILING,
        IGNOREHASHMARK
    }

    private GlobalManager globalManager;

    @Autowired
    private SessionStorage sessionStorage;

    @Autowired
    public SeleniumUtil(GlobalManager globalManager) {
        this.globalManager = globalManager;
    }

    public WebDriver getDriver() {
        return this.globalManager.driver;
    }

    public void waitUntilFinishRedirectToURL(String url) {
        try {
            waitFor(ExpectedConditions.urlToBe(StringUtil.urlNormalizer(url)));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    public void waitUntilFinishRedirectToURLWithOptionalTrailingSlash(String url) {
        waitFor(ExpectedConditions.urlMatches("^" + url + "\\/?$"));
    }

    public void waitUntilFinishRedirectToURLContains(String url) {
        waitFor(ExpectedConditions.urlContains(url));
    }

    public void waitUntilElementVisible(WebElement element) {
        waitFor(ExpectedConditions.visibilityOf(element));
    }

    public void waitUntilElementVisible(final By locator) {
        waitFor(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitUntilElementClickable(WebElement element) {
        waitFor(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitUntilElementClickable(final By locator) {
        waitFor(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitUntilElementGone(WebElement element) {
        waitFor(ExpectedConditions.invisibilityOf(element));
    }

    public void waitUntilElementGone(final By locator) {
        waitFor(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitUntilAttributeElementTobe(WebElement element, String attribute, String valueToBe) {
        waitFor(ExpectedConditions.attributeToBe(element, attribute, valueToBe));
    }

    public void waitUntilAttributeElementTobe(By locator, String attribute, String valueToBe) {
        waitFor(ExpectedConditions.attributeToBe(locator, attribute, valueToBe));
    }

    public void waitUntilAttributeElementContains(WebElement element, String attribute, String valueToContain) {
        waitFor(ExpectedConditions.attributeContains(element, attribute, valueToContain));
    }

    public void waitUntilAttributeElementContains(By locator, String attribute, String valueToContain) {
        waitFor(ExpectedConditions.attributeContains(locator, attribute, valueToContain));
    }

    public void waitUntilChildElementVisible(WebElement parentElement, By childLocator) {
        waitFor(ExpectedConditions.visibilityOfNestedElementsLocatedBy(parentElement, childLocator));
    }

    public void waitUntilTextPresentInElement(WebElement element, String expectedTextToPresent) {
        waitFor(ExpectedConditions.textToBePresentInElementValue(element, expectedTextToPresent));
    }

    public void waitFor(ExpectedCondition<?> waitCondition) {
        waitFor(waitCondition, globalManager.timeout);
    }

    public void waitFor(ExpectedCondition<?> waitCondition, int timeoutInSecond) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds((long) timeoutInSecond));
        wait.until(waitCondition);
    }

    public void verifyPageUrl(String url, VerifyMethod verifyMethod) {
        switch (verifyMethod) {
            case HARD:
                waitUntilFinishRedirectToURL(url);
                assertURL(url);
                break;
            case SOFT:
                waitUntilFinishRedirectToURLContains(url);
                assertTrue(getDriver().getCurrentUrl().contains(url));
                break;
            case IGNORETRAILING:
                waitUntilFinishRedirectToURLContains(url);
                assertURLWithOptionalTrailingSlash(url);
                break;
            case IGNOREHASHMARK:
                waitUntilFinishRedirectToURLContains(url);
                if (url.contains("#"))
                    url = url.split("#")[0];
                break;
        }
    }

    public void clickElement(WebElement element) {
        waitUntilElementVisible(element);
        waitUntilElementClickable(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            clickElementUsingScript(element);
        }

    }

    public void clickElementByLocator(By locator) {
        waitUntilElementVisible(locator);
        waitUntilElementClickable(locator);
        getDriver().findElement(locator).click();
    }

    public void clickElementByLocatorUsingScript(By locator) {
        waitUntilElementVisible(locator);
        waitUntilElementClickable(locator);
        clickUsingScript(getDriver().findElement(locator));
    }

    public void clickElementUsingScript(WebElement element) {
        waitUntilElementVisible(element);
        waitUntilElementClickable(element);
        clickUsingScript(element);
    }

    public void clickUsingScript(WebElement element) {
        JavascriptExecutor executor = (JavascriptExecutor) getDriver();
        executor.executeScript("arguments[0].click();", element);
    }

    public void checkCheckBoxElement(By cbLocator, boolean check) {
        waitUntilElementVisible(cbLocator);
        WebElement checkbox = getDriver().findElement(cbLocator);
        if (checkbox.isSelected() != check)
            checkbox.click();
    }

    public void checkCheckBoxElement(WebElement checkbox, boolean check) {
        waitUntilElementVisible(checkbox);
        if (checkbox.isSelected() != check)
            checkbox.click();
    }

    public void enterInputWithTextByLocator(String text, By locator, boolean usingJavascript, boolean ensureElementTextEqual) {
        enterInputWithTextByElement(text, getDriver().findElement(locator), usingJavascript, ensureElementTextEqual);
    }

    public void enterInputWithTextByElement(String text, WebElement element, boolean usingJavascript, boolean ensureElementTextEqual) {
        waitUntilElementVisible(element);
        waitUntilElementClickable(element);
        element.click();
        String value = element.getAttribute("value");
        if (value != null && !value.isEmpty()) {
            System.out.println("input has existing value: " + value);
            element.clear();
            value = element.getAttribute("value");
            System.out.println("input value after clear command: " + value);
        }

        if (usingJavascript) {
            JavascriptExecutor executor = (JavascriptExecutor) getDriver();
            executor.executeScript("arguments[0].value='" + text + "'", element);
        } else
            element.sendKeys(text);
        if (ensureElementTextEqual)
            waitUntilTextPresentInElement(element, text);
    }

    public void selectDropdownWithValueByLocator(String text, By locator, int numOfElementMoreThan) {
        waitUntilElementVisible(locator);
        selectDropdownWithValueByElement(text, getDriver().findElement(locator), numOfElementMoreThan);
    }

    public void selectDropdownWithValueByElement(String text, WebElement element, int numOfElementMoreThan) {
        waitUntilElementVisible(element);
        waitUntilElementClickable(element);
        Select aDropdown = new Select(element);
        waitFor((ExpectedCondition<Boolean>) webDriver -> aDropdown.getOptions().size() > numOfElementMoreThan);

        aDropdown.selectByVisibleText(text);
    }

    public void scrollIntoElement(WebElement element) {
        scrollIntoElement(element, true);
    }

    public void scrollIntoElement(WebElement element, boolean asAWhole) {
        scrollIntoElement(element, asAWhole, 0);
    }

    public void scrollIntoElement(WebElement element, boolean asAWhole, int topOffset) {
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView(true);", element);
        waitUntilElementAppearOnViewPort(element, asAWhole, topOffset);
    }

    public void scrollElementToMiddle(WebElement element) {
        String scrollElementIntoMiddle = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
                + "var elementTop = arguments[0].getBoundingClientRect().top;"
                + "window.scrollBy(0, elementTop-(viewPortHeight/2));";
        JavascriptExecutor jse2 = (JavascriptExecutor) getDriver();
        jse2.executeScript(scrollElementIntoMiddle, element);
    }

    public void scrollElementToBelowElement(WebElement element, WebElement anchor) {
        String scrollElementToBelowAnchor = "var headerBottom = arguments[0].getBoundingClientRect().bottom;"
                + "var elementTop = arguments[1].getBoundingClientRect().top;"
                + "window.scrollBy(0, elementTop-headerBottom);";

        JavascriptExecutor jse2 = (JavascriptExecutor) getDriver();
        jse2.executeScript(scrollElementToBelowAnchor, anchor, element);
    }

    public void scrollElementWithinScrollViewIntoView(WebElement element) {
        JavascriptExecutor jse = (JavascriptExecutor) getDriver();
        jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'nearest'})", element);
    }

    public void waitUntilElementsGetCloseWithSpecificYOffset(WebElement element1, WebElement element2, int yOffset) {
        waitFor(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                String script = "var headerBottom = arguments[0].getBoundingClientRect().bottom;"
                        + "var elementY = arguments[1].getBoundingClientRect().y;"
                        + "return Math.abs(elementY - headerBottom) < " + yOffset + ";";

                return (Boolean) ((JavascriptExecutor) getDriver()).executeScript(script, element1, element2);
            }
        });
    }

    public void waitUntilElementsGetScrolledToMiddle(WebElement element) {
        final int toleration = 20;
        waitFor(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                String script = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
                        + "var elementY = arguments[0].getBoundingClientRect().y;"
                        + "return elementY <= (viewPortHeight/2)+" + toleration + ";";

                return (Boolean) ((JavascriptExecutor) getDriver()).executeScript(script, element);
            }
        });
    }

    public void waitUntilElementAppearOnViewPort(WebElement element) {
        waitUntilElementAppearOnViewPort(element, true);
    }

    public void waitUntilElementAppearOnViewPort(WebElement element, boolean asAWhole) {
        waitUntilElementAppearOnViewPort(element, asAWhole, 0);
    }

    public void waitUntilElementAppearOnViewPort(WebElement element, boolean asAWhole, int topOffset) {
        waitFor(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return isElementVisibleOnViewPort(element, asAWhole, topOffset);
            }
        });
    }

    public boolean isElementVisibleOnViewPort(WebElement element) {
        return isElementVisibleOnViewPort(element, true);
    }

    public boolean isElementVisibleOnViewPort(WebElement element, boolean asAWhole) {
        return isElementVisibleOnViewPort(element, asAWhole, 0);
    }

    public boolean isElementVisibleOnViewPort(WebElement element, boolean asAWhole, int topOffset) {
        String asAWholeScript = "var rect = arguments[0].getBoundingClientRect(); "
                + "return (" +
                "        rect.top >= " + topOffset + " &&" +
                "        rect.left >= 0 &&" +
                "        rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) && " +
                "        rect.right <= (window.innerWidth || document.documentElement.clientWidth) " +
                "  );";

        String partialScript = "var rect = arguments[0].getBoundingClientRect();"
                + "return (" +
                "        (rect.top >= 0 &&" +
                "        rect.left >= 0 ) || " +
                "        (rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) && " +
                "        rect.right <= (window.innerWidth || document.documentElement.clientWidth)) " +
                "  );";

        return (Boolean) ((JavascriptExecutor) getDriver()).executeScript(asAWhole ? asAWholeScript : partialScript, element);
    }

    public void waitForJQueryToBeInactive() {
        Boolean isJqueryUsed = (Boolean) ((JavascriptExecutor) getDriver())
                .executeScript("return (typeof(jQuery) != 'undefined')");
        if (!isJqueryUsed)
            return;

        waitFor(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                Boolean ajaxIsComplete = (Boolean) (((JavascriptExecutor) getDriver())
                        .executeScript("return jQuery.active == 0"));

                return ajaxIsComplete;
            }
        });

    }

    public void assertURL(String url) {
        System.out.println("asserting current url: " + getDriver().getCurrentUrl() + " with: " + url);
        assertEquals(getDriver().getCurrentUrl(), url);
    }

    public void assertURLWithRegex(String regex) {
        assertTrue(getDriver().getCurrentUrl().matches(regex));
    }

    public void assertURLWithOptionalTrailingSlash(String url) {
        assertTrue(getDriver().getCurrentUrl().matches("^" + url + "\\/?$"));
    }

    public void assertURLIgnoringHashtag(String url) {
        assertEquals(StringUtil.getUrlWithoutHashtag(getDriver().getCurrentUrl()), StringUtil.getUrlWithoutHashtag(url));
    }

    public boolean elementExist(By locator) {
        return getDriver().findElements(locator).size() != 0;
    }

    public void verifyElementContent(Map<By, String> elementContentMap) {
        Iterator<Map.Entry<By, String>> it = elementContentMap.entrySet().iterator();
        boolean elementExist = false;
        while (it.hasNext() && !elementExist) {
            Map.Entry<By, String> pair = it.next();
            if (elementExist(pair.getKey())) {
                elementExist = true;
                assertEquals(getDriver().findElement(pair.getKey()).getText().trim(), pair.getValue());
            }
        }
    }

    public void hoverToElement(WebElement elem) {
        Actions actions = new Actions(getDriver());
        actions.moveToElement(elem);
        actions.perform();
    }

    public WebElement getElement(By locator) {
        waitUntilElementVisible(locator);
        return getDriver().findElement(locator);
    }

    public List<WebElement> getElements(By locator) {
        waitUntilElementVisible(locator);
        return getDriver().findElements(locator);
    }

    public void swithToWindow(int indexOfwindow) {
        List<String> windowHandles = new ArrayList<>(getDriver().getWindowHandles());
        getDriver().switchTo().window(windowHandles.get(indexOfwindow));
    }

    public void uploadImage(WebElement inpuFileType) {
        uploadImage(inpuFileType, Constants.IMAGE_NAME);
    }

    public void uploadImage(WebElement inpuFileType, String fileName) {
        inpuFileType.sendKeys(Paths.get(".").toAbsolutePath().normalize().toFile()+"/resources/imageCTOS/"+ fileName);
    }

    public String getCookieValue(String cookieName) {
        Cookie cookie = getDriver().manage().getCookieNamed(cookieName);
        if (cookie == null)
            return "";
        return cookie.getValue();
    }

    public String getSessionStorageValue(String sessionKey) {
        String value = sessionStorage.getItemFromSessionStorage(sessionKey);
        return StringUtils.isEmpty(value)? "" : value;
    }

    public void setSessionStorage(String key, String value) {
        sessionStorage.setItemInSessionStorage(key, value);
    }

    public void refreshSessionStorage() {
        sessionStorage.refreshSessionStorage(globalManager);
    }

    public void clearSessionStorage() {
        sessionStorage.clearSessionStorage();
    }

    public void closesTheTab() {
        JavascriptExecutor jse = (JavascriptExecutor) getDriver();
        jse.executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(getDriver().getWindowHandles());
        String secondTabId = tabs.get(1);
        getDriver().close();
        getDriver().switchTo().window(secondTabId);
    }

    public void removeCache() {
        sessionStorage.clearSessionStorage();
        getDriver().manage().deleteAllCookies();
        JavascriptExecutor jse = (JavascriptExecutor) getDriver();
        getDriver().get("chrome://settings/clearBrowserData");
        WebElement clearData =  (WebElement) jse.executeScript("return document.querySelector('body > settings-ui').shadowRoot.querySelector('#main').shadowRoot.querySelector('settings-basic-page').shadowRoot.querySelector('#basicPage > settings-section:nth-child(8) > settings-privacy-page').shadowRoot.querySelector('settings-clear-browsing-data-dialog').shadowRoot.querySelector('#clearBrowsingDataConfirm')");
        ((JavascriptExecutor)getDriver()).executeScript("arguments[0].click();", clearData);
    }

    public boolean checkEmail(String email, String password, Date beforeSubmitDate) throws MessagingException {
        EmailReceiveHelper emailReceiveHelper = new EmailReceiveHelper();
        return emailReceiveHelper.checkEmailBeforeSubmit(email, password, beforeSubmitDate);
    }

    public void check(String user, String password, Date afterTime) {
        try {
            Properties properties = new Properties();
            properties.put("mail.imap.host", "imap.gmail.com");
            properties.put("mail.imap.port", "993");
            properties.put("mail.imap.starttls.enable", "true");
            properties.put("mail.imap.ssl.trust", "imap.gmail.com");

            Session emailSession = Session.getDefaultInstance(properties);
            Store store = emailSession.getStore("imaps");
            store.connect("imap.gmail.com", user, password);

            Folder inbox = store.getFolder("Inbox");
            inbox.open(Folder.READ_WRITE);

            int messageCount = inbox.getMessageCount();
            Message message2 = inbox.getMessage(messageCount);
            System.out.println(message2);

            inbox.close(false);
            store.close();

        } catch (NoSuchProviderException e) {
            e.printStackTrace();
        } catch (MessagingException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
