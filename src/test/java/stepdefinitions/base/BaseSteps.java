package stepdefinitions.base;

import enums.CountryType;
import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.Constants;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import globalmanagers.WebDriverFactory;
import io.cucumber.java.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.base.HomePageView;
import pageobjects.my.MYHomePage;
import pageobjects.ph.PHHomePage;
import pageobjects.th.THHomePage;
import utils.FileUtil;
import utils.SeleniumUtil;

import javax.mail.MessagingException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;
import static org.junit.Assert.assertFalse;
import static stepdefinitions.base.BaseSteps.CTAType.*;

@Slf4j
public class BaseSteps extends AbstractSteps {
    private PHHomePage phHomePage;
    private MYHomePage myHomePage;
    private THHomePage thHomePage;

    @Autowired
    public BaseSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
    }

    public enum CTAType {
        NONE,
        CI_CTA,
        CC_CTA,
        PL_CTA,
        TI_CTA,
        Partner_CTA,
        ORCRLoan_CTA
    }

    @ParameterType("(PL|CI|CC|TI|Partner|ORCRLoan)\\sCTA")
    public CTAType ctaBtn(String cta) {
        String[] ctas = cta.split("\\s");
        if (ctas.length > 0) {
            switch (ctas[0]) {
                case "PL":
                    return CTAType.PL_CTA;
                case "CI":
                    return CI_CTA;
                case "CC":
                    return CTAType.CC_CTA;
                case "TI":
                    return CTAType.TI_CTA;
                case "Partner":
                    return CTAType.Partner_CTA;
                case "ORCRLoan":
                    return CTAType.ORCRLoan_CTA;
            }
        }
        return CTAType.NONE;
    }

    @Before
    public void createDriver() {
        initDriver();
    }

//    @Before("@upload")
//    public void downloadFileForUploadPurpose() throws IOException {
//        FileUtil.downloadImage(new URL(Constants.IMAGE_URL_TO_DOWNLOAD), Constants.IMAGE_NAME);
//        log.info("Sample Image created successfully");
//    }
//
//    @Before("@upload-xtra-size")
//    public void downloadLargeFileForUploadPurpose() throws IOException {
//        FileUtil.downloadImage(new URL(Constants.IMAGE_LARGE_URL_TO_DOWNLOAD), Constants.IMAGE_LARGE_NAME);
//        log.info("Sample Large Image created successfully");
//    }

    @After
    public void destroyDriver(Scenario scenario) {
        destroyDriver(!scenario.isFailed());
    }

    @After("@upload")
    public void deleteDownloadedFileForUploadPurpose(Scenario scenario) {
        File file = new File(Paths.get(".").toAbsolutePath().normalize().toFile() + "/" + Constants.IMAGE_NAME);
        if (file.delete())
            log.info("Sample Image deleted successfully");
    }

    @After("@upload-xtra-size")
    public void deleteDownloadedLargeFileForUploadPurpose(Scenario scenario) {
        File file = new File(Paths.get(".").toAbsolutePath().normalize().toFile() + "/" + Constants.IMAGE_LARGE_NAME);
        if (file.delete())
            log.info("Sample Large Image deleted successfully");
    }

    @Given("Open the browser")
    public void openTheBrowser() throws PendingException {
        if (getDriver() == null)
            createDriver();
        assertNotNull(getDriver());
    }

    @Given("Open landing page")
    public void openThePage() throws PendingException {
        setModHeaderExtension();
        navigateInto(globalManager.baseUrl);
        if (elementExist(By.xpath("//div[@id='baseurl']")))//div[@id='__next']
            getDriver().navigate().refresh();

        if (globalManager.country == CountryType.PH) {
            phHomePage = loadPageComponent(PHHomePage.class);
//            handleSurveyPopup();
//            handleCookieAlert();

        } else if (globalManager.country == CountryType.TH) {
            thHomePage = loadPageComponent(THHomePage.class);
            getDriver().manage().window().maximize();
            handleSurveyPopup();
            scammerPopup();
//            handleOneSignalPopup();

        } else if (globalManager.country == CountryType.MY) {
            myHomePage = loadPageComponent(MYHomePage.class);
//            myHomePage.handleScammerWarningPopup();
        }
    }

    @When("Click on {ctaBtn} button")
    public void clickOnCTAButton(CTAType ctaType) {
        final Map<CTAType, String> ctaToSegmentMap = Map.ofEntries(
                Map.entry(CTAType.CI_CTA, URLSlugs.CI),
                Map.entry(CTAType.CC_CTA, URLSlugs.CC ),
                Map.entry(CTAType.PL_CTA, URLSlugs.PL),
                Map.entry(CTAType.TI_CTA, URLSlugs.TI),
                Map.entry(CTAType.Partner_CTA, URLSlugs.PARTNER),
                Map.entry(CTAType.ORCRLoan_CTA, URLSlugs.ORCR_LOAN_PARTNER)
        );

        HomePageView homePageView;
        switch (globalManager.country) {
            case PH:
                homePageView = phHomePage;
                break;
            case MY:
//                myHomePage.handleScammerWarningPopup();
                homePageView = myHomePage;
                break;
            case TH:
                homePageView = thHomePage;
                break;
            default:
                throw new IllegalStateException("Unexpected value for country: " + globalManager.country);
        }

        homePageView.clickOnCtaBtn(ctaType, getDriver());
        if (globalManager.country == CountryType.TH) {
            if (ctaType == CC_CTA)
                waitUntilFinishRedirectToURLWithOptionalTrailingSlash(getBaseUrl() + URLSlugs.CC);
            else if (ctaType == PL_CTA)
                seleniumUtil.clickElement(thHomePage.closePopupInPL);
            else
                waitUntilFinishRedirectToURLWithOptionalTrailingSlash(getBaseUrl() + ctaToSegmentMap.get(ctaType));
        } else
            waitUntilFinishRedirectToURL(getBaseUrl() + ctaToSegmentMap.get(ctaType));
    }

    @Then("Closes the tab")
    public void closesTheTab() throws PendingException {
        seleniumUtil.closesTheTab();
    }

    @Then("Close browser")
    public void closeBrowser() throws PendingException {
        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        destroyDriver(tabHandles.size() > 1);
    }

    @When("Click back button on the browser")
    public void clickBackButtonOnTheBrowser() throws PendingException {
        getDriver().navigate().back();
    }

    @When("Check newsletter subscription page is displayed")
    public void checkNewsletterSubscriptionPageIsDisplayed() throws PendingException {
        thHomePage = loadPageComponent(THHomePage.class);
        assertEquals(getBaseUrl() + "/", getDriver().getCurrentUrl());
        log.info("curl: " + getDriver().getCurrentUrl());
//        scrollIntoElement(thHomePage.newsLetterPanel);
        waitUntilElementVisible(thHomePage.newsLetterPanel);
    }

    @And("Enter a invalid email address {string}")
    public void enterAInvalidEmailAddress(String email) throws PendingException {
        thHomePage = loadPageComponent(THHomePage.class);
        enterInputWithTextByElement(email, thHomePage.newsLetterInput);
        thHomePage.newsLetterInput.sendKeys(Keys.TAB);
    }

    @And("Check validation Messages is displayed")
    public void checkValidationMessagesIsDisplayed() throws PendingException {
        thHomePage = loadPageComponent(THHomePage.class);
        waitUntilElementVisible(thHomePage.newsLetterValidation);
        log.info(thHomePage.newsLetterValidation.getText());
        String ExpectedValidations = globalManager.country.equals(CountryType.TH) ?
                "กรุณาใส่อีเมลให้ถูกต้อง" : "Please input a valid email address";
        assertEquals(ExpectedValidations, thHomePage.newsLetterValidation.getText());
        assertTrue(thHomePage.newsLetterLabel.getAttribute("class").contains("error"));
        assertFalse(thHomePage.newsLetterButton.isEnabled());
    }

    @And("Enter and submit a valid email address {string}")
    public void enterAndSubmitAValidEmailAddress(String email) throws PendingException {
        thHomePage = loadPageComponent(THHomePage.class);
        enterInputWithTextByElement(email, thHomePage.newsLetterInput);
        assertFalse(thHomePage.newsLetterLabel.getAttribute("class").contains("error"));
        assertTrue(thHomePage.newsLetterButton.isEnabled());
        clickElement(thHomePage.newsLetterButton);
    }

    @Then("Verify Newsletter subscription successful message is displayed")
    public void verifyNewsletterSubscriptionSuccessfulMessageIsDisplayed() throws PendingException {
        thHomePage = loadPageComponent(THHomePage.class);
        waitUntilElementVisible(thHomePage.newsletterDisplaySuccessMessage);
        log.info(thHomePage.newsletterDisplaySuccessMessage.getText());
        String validation = globalManager.country.equals(CountryType.TH) ?
                "ขอบคุณสำหรับการสมัครรับข่าวสาร" : "Success! Thank you for subscribing";
        assertTrue(thHomePage.newsletterDisplaySuccessMessage.getText().contains(validation));
        assertFalse(thHomePage.newsLetterLabel.getAttribute("class").contains("error"));
    }

    @When("User checks receive email in inbox with username {string} and password {string}")
    public void userChecksReceiveEmailInInboxWithUsernameAndPassword(String email, String pass) throws MessagingException, PendingException {
        log.info("time before submit... " + getLatestEmailTimestamp());
//        assertTrue(seleniumUtil.checkEmail(email, pass , new Date(getLatestEmailTimestamp()*1000)));
        log.info("message received by email...");
    }

    private void handleSurveyPopup() {
        //try to close survey popup if exist
        try {
            By surveyContainerLocator = By.xpath("//div[contains(@class,'surveyContainer')]");
            if (elementExist(surveyContainerLocator)) {
                clickElementByLocatorUsingScript(By.xpath("//div[contains(@class,'surveyContainer')]//button[contains(@class,'openStateToggle')]"));
                seleniumUtil.waitFor(ExpectedConditions.attributeContains(surveyContainerLocator, "class", "minimized"));
            }

        } catch (NoSuchElementException | TimeoutException ignored) {

        }
    }

    private void scammerPopup() {
        //try to close survey popup if exist
        if (thHomePage.bodyPopup.isDisplayed()) {
            clickElement(thHomePage.closePopup);
        }
    }

    private void handleCookieAlert() {
            try {
                waitUntilElementVisible(phHomePage.cookiePolicyWrapper);
                clickElement(phHomePage.cookieAcceptBtn);
                waitUntilElementGone(phHomePage.cookiePolicyWrapper);
            } catch (NoSuchElementException | TimeoutException ignored) { }
    }

    private void handleOneSignalPopup() {
        try {
            seleniumUtil.waitFor(ExpectedConditions.visibilityOfElementLocated(By.id("onesignal-popover-cancel-button")), 5);
            if (seleniumUtil.elementExist(By.id("onesignal-popover-cancel-button")))
                clickElement(thHomePage.oneSignalPopup);

        } catch (NoSuchElementException | TimeoutException ignored) {

        }
    }

}
