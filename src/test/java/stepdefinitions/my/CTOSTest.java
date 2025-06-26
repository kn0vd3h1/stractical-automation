package stepdefinitions.my;

import enums.DisplayType;
import globalmanagers.Constants;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.*;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.CCResultPage;
import pageobjects.my.CCSubmitFormPage;
import pageobjects.my.FinancialHealthPage;
import pageobjects.my.MYHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.HashSet;
import java.util.Set;

import static org.testng.Assert.*;

@Slf4j
public class CTOSTest extends AbstractSteps {

    @Autowired
    private CCResultPage ccResultPage;

    @Autowired
    private FinancialHealthPage financialHealthPage;

    @Autowired
    private CCSubmitFormPage ccSubmitFormPage;

    private MYHomePage myHomePage;

    enum CTOS_SCORE {
        POOR,
        LOW,
        FAIR,
        GOOD,
        VERY_GOOD,
        EXCELLENT,
        NO_SCORE,
        INVALID
    }

    @Autowired
    public CTOSTest(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.myHomePage = loadPageComponent(MYHomePage.class);
    }

    @Given("User is on landing page with CTOS page")
    public void userIsOnLandingPageWithCTOSPage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl());
        if (elementExist(By.xpath("//div[@id='__next']")))//div[@id='baseurl']
            getDriver().navigate().refresh();

        myHomePage = loadPageComponent(MYHomePage.class);
        myHomePage.handleScammerWarningPopup();
        setAsCTOSPage();
        assertCtosJourney();
    }

    @Given("User is on CC results page with CTOS page")
    public void userIsOnCCResultsPageWithCTOSPage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CC);
        setAsCTOSPage();
        assertCtosJourney();
    }

    @Given("CTOS image button is displayed on the header page")
    public void ctosImageButtonAreDisplayedOnTheHeaderPage() throws PendingException {
        try {
            waitUntilElementVisible(ccResultPage.ctosImageBtnOnHeader);
        } catch (TimeoutException ignored) {

        }
        assertTrue(ccResultPage.ctosImageBtnOnHeader.isDisplayed());
    }

    @Given("CTOS image button is displayed on first CC lists")
    public void ctosImageButtonIsDisplayedOnFirstCCLists() throws PendingException {
        assertCtosJourney();
        try {
            waitUntilElementVisible(ccResultPage.ctosImageBtnOn1stItemList);
        } catch (TimeoutException ignored) {

        }
        assertTrue(ccResultPage.ctosImageBtnOn1stItemList.isDisplayed());
    }

    @Given("CTOS image button are displayed on 4th CC lists")
    public void ctosImageButtonAreDisplayedOn4thCCLists() throws PendingException {
        assertCtosJourney();
        try {
            waitUntilElementVisible(ccResultPage.ctosImageBtnOn4thItemList);
        } catch (TimeoutException ignored) {

        }
        assertTrue(ccResultPage.ctosImageBtnOn4thItemList.isDisplayed());
    }

    @Given("Open Pre-qualify CC Result Page")
    public void openPreQualifyCCResultPage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.CC);
    }

    @When("Click the CTOS image button on the CC page header for Apply CTOS")
    public void clickTheCTOSImageButtonOnTheCCPageHeaderForApplyCTOS() throws PendingException {
        assertCtosJourney();
        myHomePage.handleScammerWarningPopup();
        assertTrue(ccResultPage.ctosImageBtnOnHeader.isDisplayed());
        clickElement(ccResultPage.ctosImageBtnOnHeader);
    }

    @When("Click the CTOS image button on the first CC lists")
    public void clickTheCTOSImageButtonOnTheCCLists() throws PendingException {
        assertTrue(ccResultPage.ctosImageBtnOn1stItemList.isDisplayed());
        clickElement(ccResultPage.ctosImageBtnOn1stItemList);
    }

    @When("Click the CTOS image button on the 4th CC lists")
    public void clickTheCTOSImageButtonOnThe4thCCLists() throws PendingException {
        assertTrue(ccResultPage.ctosImageBtnOn4thItemList.isDisplayed());
        clickElement(ccResultPage.ctosImageBtnOn4thItemList);
    }

    @When("Enter Your Detail on Step 1: Full name as per MyKad {string}, Email {string}, MyKad number {string}, Mobile number {string}, and Monthly income {string}")
    public void enterTheYourDetailOnStep1(String fullName, String emailAddress, String myKadNum, String mobileNum, String monthlyIncome) throws PendingException {
        assertOnFinancialPageForm1();
        enterFullNameAsShownOnYourMyKad(fullName);
        enterEmailOnFinancialHealthCheckFormStep1(emailAddress);
        enterMyKadNumberWithData(myKadNum);
        enterMobileNumberOnFinancialHealthCheckFormStep1(mobileNum);
        enterMonthlyIncomeOnFinancialHealthCheckFormStepWith(monthlyIncome);
    }

    @When("Enter Full name as per MyKad with data {string}")
    public void enterFullNameAsShownOnYourMyKad(String fullName) throws PendingException {
        enterInputWithTextByElement(fullName, financialHealthPage.fullNameInput);
        pageData.referencedElement = financialHealthPage.fullNameInputErrorText;
    }

    @When("Enter Email on financial health check form step 1 with {string}")
    public void enterEmailOnFinancialHealthCheckFormStep1(String emailAddress) throws PendingException {
        enterInputWithTextByElement(emailAddress, financialHealthPage.emailInput);
        pageData.referencedElement = financialHealthPage.emailInputErrorText;
    }

    @When("Enter MyKad number on financial health check form step 1 with {string}")
    public void enterMyKadNumberWithData(String mykadNumber) throws PendingException {
        if (isMobile()) {
            scrollElementToBelowNavbarHeader(financialHealthPage.emailInput);
            waitUntilElementScrolledToNavbarGetSpecificYOffset(financialHealthPage.emailInput, 10);
        }
        enterInputWithTextByElement(mykadNumber, financialHealthPage.myKadNumberInput);
        pageData.referencedElement = financialHealthPage.myKadNumberInputErrorText;
    }

    @When("Enter Mobile number on financial health check form step 1 with {string}")
    public void enterMobileNumberOnFinancialHealthCheckFormStep1(String phoneNumber) throws PendingException {
        enterInputWithTextByElement(phoneNumber, financialHealthPage.mobileNumberInput);
        pageData.referencedElement = financialHealthPage.mobileNumberInputErrorText;
    }

    @When("Enter Monthly income on financial health check form step 1 with {string}")
    public void enterMonthlyIncomeOnFinancialHealthCheckFormStepWith(String monthlyIncome) throws PendingException {
        if (isMobile()) {
            scrollElementToBelowNavbarHeader(financialHealthPage.emailInput);
            waitUntilElementScrolledToNavbarGetSpecificYOffset(financialHealthPage.emailInput, 10);
        }
        enterInputWithTextByElement(monthlyIncome, financialHealthPage.incomeInput);
        pageData.referencedElement = financialHealthPage.incomeInputErrorText;
    }

    @When("Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1")
    public void selectIAgreeToTheTermsConditionsAndPrivacyPolicyOnFinancialCheckFormStep1() throws PendingException {
        assertOnFinancialPageForm1();
        seleniumUtil.checkCheckBoxElement(financialHealthPage.tncAndPrivacyCheckbox, true);
    }

    @When("Click Next Button on Financial Check Form Step 1")
    public void clickNextButtonOnFinancialCheckFormStep() throws PendingException {
        assertOnFinancialPageForm1();
        clickElement(financialHealthPage.nextBtnOfStep1);
        waitUntilElementVisible(financialHealthPage.step2FormContainer);
    }

    @When("Click Back button on Financial Check Form Step 2")
    public void clickBackButtonOnFinancialCheckFormStep2() throws PendingException {
        assertOnFinancialPageForm2();
        clickElement(financialHealthPage.getBackBtnOfStep2());
        waitUntilElementVisible(financialHealthPage.step1FormContainer);
    }

    @When("Click the first Click to upload button to Upload the front of MyKad image")
    public void clickTheFirstClickToUploadButtonToUploadTheFrontOfMyKadImage() throws PendingException {
        seleniumUtil.uploadImage(financialHealthPage.frontUploadInput, "Screenshot WendyWong FIC.png");
        verifyFrontUploadSuccess();
    }

    @When("Click Next button to move to the next upload")
    public void clickNextButtonToMoveToTheNextUpload() throws PendingException {
        By buttonLocator = By.id("btn-next-mobile-step-two");
        if (elementExist(buttonLocator)) {
            scrollElementToMiddle(getElement(buttonLocator));
            seleniumUtil.waitUntilElementAppearOnViewPort(getElement(buttonLocator));
            clickElementByLocator(buttonLocator);
        }
    }

    @When("Click the second Click to upload button to Upload the back of MyKad image")
    public void clickTheSecondClickToUploadButtonToUploadTheBackOfMyKadImage() throws PendingException {
        seleniumUtil.uploadImage(financialHealthPage.backUploadInput, "Screenshot WendyWong BIC.png");
        verifyBackUploadSuccess();
    }

    @When("Click Submit button to end the process")
    public void clickSubmitButtonToEndTheProcess() throws PendingException {
        clickElement(financialHealthPage.getSubmitBtn());
    }

    @When("Scroll into CTOS image button on MY Homepage")
    public void scrollIntoCTOSBannerInMYHomepage() throws PendingException {
        scrollElementToMiddle(myHomePage.getCtosNoticeImage());
        seleniumUtil.waitUntilElementAppearOnViewPort(myHomePage.getCtosNoticeImage());
    }

    @When("Verify the CTOS image button for pre-qualification journey displayed")
    public void verifyTheCTOSImageButtonForPreQualificationJourneyDisplayed() throws PendingException {
        assertTrue(myHomePage.getCtosNoticeImage().isDisplayed());
    }

    @When("Click the CTOS Image button on MY homepage")
    public void clickTheCTOSImageButtonOnMYHomepage() throws PendingException {
        clickElement(myHomePage.getCtosNoticeImage());
    }

    @When("Verify the Step 2 appears and the back IC Image or front IC image have not been uploaded yet")
    public void verifyImageHaveNotBeenUploadedOnStep2FinancialCheckForm() throws PendingException {
        assertOnFinancialPageForm2();
        assertTrue(financialHealthPage.frontUploadLabel.isDisplayed());
        if (isDesktop())
            assertTrue(financialHealthPage.backUploadLabel.isDisplayed());
    }

    @When("Verify label as {string} is displayed after uploading the front of the MyKad image")
    public void verifyLabelAsIsDisplayedAfterUploadingTheFrontOfTheMyKadImage(String message) throws PendingException {
        verifyFrontUploadSuccessWithMessage(message);
    }

    @When("Take any ic Image that doesn't fit the requirements")
    public void takeAnyIcImageThatDoesnTFitTheRequirements() throws PendingException {
        seleniumUtil.uploadImage(financialHealthPage.frontUploadInput, Constants.IMAGE_LARGE_NAME);
    }

    @When("Comes back to CC Result Page")
    public void comesBackToCCResultPage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.CC);
    }

    @When("Verify Financial health check page is displayed")
    public void verifyFinancialHealthCheckPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.FINANCIAL_HEALTH, SeleniumUtil.VerifyMethod.HARD);
        assertOnFinancialPage();
    }

    @Then("Verify label as {string} is displayed after uploading the back of the MyKad image")
    public void verifyLabelAsIsDisplayedAfterUploadingTheBackOfTheMyKadImage(String message) throws PendingException {
        verifyBackUploadSuccessWithMessage(message);
    }

    @When("Verify the Full name {string}, Phone Number {string}, Email {string}, Monthly Income {string} and MyKad number {string} is auto-filled")
    public void verifyTheFullNamePhoneNumberEmailAndICNumberIsAutoFilled(String fullName, String phoneNum, String email, String mthlyIncome, String icNumber) {
        verifyPageUrl(URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId(), SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        assertEquals(fullName, ccSubmitFormPage.fullNameInput.getAttribute("value"));
        assertEquals(phoneNum, ccSubmitFormPage.phoneInput.getAttribute("value"));
        assertEquals(email, ccSubmitFormPage.emailInput.getAttribute("value"));
        assertEquals(mthlyIncome, ccSubmitFormPage.incomeInput.getAttribute("value"));
        assertEquals(icNumber, ccSubmitFormPage.passportInput.getAttribute("value"));
    }

    @Then("Verify the Credit Card Score will be displayed")
    public void verifyTheCreditCardScoreWillBeDisplayedOnTheHeaderBannerOfTheCreditCardPageAndTheBestCreditCardListWillBeDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.FINANCIAL_HEALTH_RESULT, SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ccResultPage.ctosBoxContainerScore);
        assertTrue(ccResultPage.ctosBoxContainerScore.isDisplayed());
        assertTrue(ccResultPage.ctosScoreResultMain.isDisplayed());
    }

    @Then("Verify the page is redirect to financial health check page")
    public void verifyThePageIsRedirectToFinancialHealthCheckPage() throws PendingException {
        verifyPageUrl(URLSlugs.FINANCIAL_HEALTH, SeleniumUtil.VerifyMethod.HARD);
    }

    @Then("Verify Best Credit Card For Me is in the first dropdown option")
    public void verifyBestCreditCardForMeIsInTheFirstDropdownOption() throws PendingException {
        assertTrue(myHomePage.CCNavBarMenu.findElement(By.xpath("following-sibling::ul")).isDisplayed());
        assertEquals("Best Credit Cards For Me",
                myHomePage.CCNavBarMenu.findElement(
                        By.xpath("following-sibling::ul//li[@class='col-md-3 first-col-menu']/ul[@class='list-unstyled']/li[1]/a")
                ).getText().trim());
    }

    @Then("Verify the {string} matches {string} in Session Storage")
    public void verifyTheMatchesInSessionStorage(String ctosScore, String value) throws PendingException {
        assertEquals(value, seleniumUtil.getSessionStorageValue("ctos-score"));
        assertEquals(ctosScore, financialHealthPage.ctosScore.getText());
        WebElement ctosImage = ccResultPage.ctosScoreResultMain.findElement(By.xpath("//div[@id='score-result-meter']/img"));
        String imageUrl = ctosImage.getAttribute("src");
        System.out.println(imageUrl.substring(imageUrl.lastIndexOf("/") + 1));
        System.out.println(getCtosImageFileName(ctosScore));
        assertNotNull(imageUrl);
        assertEquals(getCtosImageFileName(ctosScore), imageUrl.substring(imageUrl.lastIndexOf("/") + 1));
    }

    @Then("Verify the message {string} will appear and the Next button is disabled")
    public void verifyTheMessageWillAppearAndTheNextButtonIsDisabled(String message) throws PendingException {
        assertNotNull(pageData.referencedElement);
        assertEquals(message, pageData.referencedElement.getText().trim());
        log.info("disabled? {}", ((JavascriptExecutor) getDriver()).executeScript("return arguments[0].hasAttribute(\"disabled\");", financialHealthPage.nextBtnOfStep1));
        assertTrue((Boolean) ((JavascriptExecutor) getDriver()).executeScript("return arguments[0].hasAttribute(\"disabled\");", financialHealthPage.nextBtnOfStep1));
    }

    @Then("Verify Financial Check Form will return to Step 1")
    public void verifyFinancialCheckFormWillReturnToStep1() throws PendingException {
        assertOnFinancialPageForm1();
    }

    @Then("Verify Submit button on Financial Check Form Step 2 is disable")
    public void verifySubmitButtonOnFinancialCheckFormStepIsDisable() throws PendingException {
        log.info("financialHealthPage.submitBtn isEnabled? {}", financialHealthPage.getSubmitBtn().isEnabled());
        assertFalse(financialHealthPage.getSubmitBtn().isEnabled());
    }

    @Then("Verify Submit button on Financial Check Form Step 2 is enable")
    public void verifySubmitButtonOnFinancialCheckFormStepIsEnable() throws PendingException {
        log.info("financialHealthPage.submitBtn isEnabled? {}", financialHealthPage.getSubmitBtn().isEnabled());
        assertTrue(financialHealthPage.getSubmitBtn().isEnabled());
    }

    @Then("Verify label as {string} is displayed after uploading front and back of the MyKad image")
    public void verifyLabelAsOnFinancialCheckFormStepIsDisplayed(String message) throws PendingException {
        verifyFrontUploadSuccessWithMessage(message);
        verifyBackUploadSuccessWithMessage(message);
    }

    @Then("Verify the following label at the top of Financial Check Form Step 2")
    public void verifyTheFollowingLabelAtTheTopOfFinancialCheckFormStep2(io.cucumber.datatable.DataTable dataTable) throws PendingException {
        assertOnFinancialPageForm2();
        Set<String> step2HeaderDesc = new HashSet<>();
        financialHealthPage.step2HeaderDesc.forEach(element -> {
            step2HeaderDesc.add(element.getText().trim());
        });
        dataTable.asList().forEach(verify -> {
            log.info("thing to verify: {}", verify);
            assertTrue(step2HeaderDesc.contains(verify));
        });
    }

    @Then("Verify {string} under the upload button on Financial Check Form Step 2")
    public void verifyUnderTheUploadButtonOnFinancialCheckFormStep(String message) throws PendingException {
        assertOnFinancialPageForm2();
        assertEquals(message, financialHealthPage.frontUploadTipsHeader.getText());
        if (isDesktop())
            assertEquals(message, financialHealthPage.backUploadTipsHeader.getText());
    }

    @Then("Verify following tips for each file upload on Financial Check Form Step 2:")
    public void verifyFollowingTipsForEachFileUploadOnFinancialCheckFormStep(DataTable tips) throws PendingException {
        assertOnFinancialPageForm2();
        tips.asList().forEach(eachTips -> {
            assertTrue(elementExist(By.xpath("//div[@class='upload-tips front-ic-message']//li[. = '" + eachTips + "']")));
            if (isDesktop())
                assertTrue(elementExist(By.xpath("//div[@class='upload-tips back-ic-message']//li[. = '" + eachTips + "']")));
        });
    }

    @Then("Verify redirect to prequalification CC Result Page")
    public void verifyRedirectToPrequalificationCCResultPage() throws PendingException {
//        verifyPageUrl(URLSlugs.FINANCIAL_HEALTH_RESULT, SeleniumUtil.VerifyMethod.HARD);
        verifyPageUrl(URLSlugs.CC, SeleniumUtil.VerifyMethod.HARD);
    }

    @Then("Verify the Cards filtered by CTOS Score for that category displaying following product:")
    public void verifyTheCardsFilteredByCTOSScoreForThatCategoryDisplayingFollowingProduct(DataTable dataTable) throws PendingException {
        ccResultPage.waitForProduct();
        dataTable.asList().forEach(productName -> {
            assertNotNull(ccResultPage.getProductWithThisName(productName));
        });
    }

    @Then("Verify Default CC Results Page opens with the CTOS image button is displayed on the header")
    public void verifyDefaultCCResultsPageOpensWithTheCTOSImageButtonIsDisplayedOnTheHeader() throws PendingException {
        //cautions: this step is called after creating new browser (driver) instance,
        //so need to reload the PageObject in order for it to use driver instance of the new one
        ccResultPage.reload();
        if (isDesktop())
            assertTrue(ccResultPage.ctosImageBtnOnHeader.findElement(By.xpath(".//a[@href='/financial-health-check']/img")).isDisplayed());
        else
            assertTrue(ccResultPage.ctosImageBtnOn1stItemList.isDisplayed());

        assertFalse(elementExist(By.xpath("//img[contains(@class,'score-image')]")));//ctos score image

    }

    @Then("Verify current url is not Financial health check page")
    public void verifyFormPageisNotDisplayed() throws PendingException {
        assertNotEquals(getBaseUrl() + URLSlugs.FINANCIAL_HEALTH, getDriver().getCurrentUrl());
    }

    @Then("Verify the loading process popup will be displayed")
    public void verifyTheLoadingProcessPopupWillBeDisplayed() throws PendingException {
//        waitUntilElementVisible(financialHealthPage.progressView);
//        assertTrue(financialHealthPage.progressView.isDisplayed());
        waitUntilElementVisible(financialHealthPage.progressViewNew);
        assertTrue(financialHealthPage.progressViewNew.isDisplayed());
    }

    @Then("Verify Bell icon is display")
    public void verifyBellIconIsDisplay() throws PendingException {
        if (isDesktop())
            assertTrue(myHomePage.bellIconMobile.isDisplayed());
        else
            assertTrue(myHomePage.bellIcon.isDisplayed());
    }

    @Then("Verify CTOS icon displayed in Megamenu")
    public void verifyNewIconIsDisplayNextToBestCreditCardsForMe() {
        assertTrue(myHomePage.ctosIconNavbar.isDisplayed());
//        if (isDesktop())
//            assertTrue(myHomePage.newIcon.isDisplayed());
//        else
//            assertTrue(myHomePage.newIconMobile.isDisplayed());
    }

    @And("Wait from CTOS skeleton")
    public void waitFromCTOSSkeleton() throws PendingException {
        verifyPageUrl(URLSlugs.FINANCIAL_HEALTH, SeleniumUtil.VerifyMethod.HARD);
        waitUntilAttributeElementContains(financialHealthPage.ctosSkeleton, "style", "none");
    }

    @When("User check megamenu CTOS")
    public void userCheckmegamenu() throws PendingException {
        if (globalManager.display.equals(DisplayType.MOBILE)) {
            clickElementByLocator(By.cssSelector(".navbar-toggle"));
            waitUntilAttributeElementContains(myHomePage.mobileNavBar, "aria-expanded", "true");
        }
        assertTrue(myHomePage.CTOSNavBarMenu.isDisplayed());
    }

    @When("User redirect to CC Result page")
    public void userRedirectToCCResultPage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.CC);
    }

    @Then("Verify on the header banner of the Credit Card page and the best credit card list will be displayed")
    public void verifyOnTheHeaderBannerOfTheCreditCardPageAndTheBestCreditCardListWillBeDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CC, SeleniumUtil.VerifyMethod.HARD);
        myHomePage.handleScammerWarningPopup();
        if (isDesktop()) {
            waitUntilElementVisible(ccResultPage.ctosHeaderBanner);
            assertTrue(ccResultPage.ctosHeaderBanner.isDisplayed());
            assertTrue(ccResultPage.ctosHeaderBannerText.isDisplayed());
        }
        assertEquals("active", getElement(By.xpath("//div[@class='archive-content']/div[@class='row']/div[contains(.,'Best Deals')]/a")).getAttribute("class"));
        assertNotNull(ccResultPage.getAnyProduct());
    }

    private void assertOnFinancialPage() {
        assertURL(getBaseUrl() + URLSlugs.FINANCIAL_HEALTH);
    }

    private void assertOnFinancialPageForm1() {
        assertOnFinancialPage();
        assertTrue(financialHealthPage.step1FormContainer.isDisplayed());
        assertTrue(financialHealthPage.step1FormView.isDisplayed());
    }

    private void assertOnFinancialPageForm2() {
        assertOnFinancialPage();
        assertTrue(financialHealthPage.step2FormContainer.isDisplayed());
        assertTrue(financialHealthPage.step2FormView.isDisplayed());
    }

    private void verifyFrontUploadSuccess() {
        verifyFrontUploadSuccessWithMessage("Successfully uploaded.");
    }

    private void verifyBackUploadSuccess() {
        verifyBackUploadSuccessWithMessage("Successfully uploaded.");
    }

    private void verifyFrontUploadSuccessWithMessage(String message) {
        waitUntilElementVisible(financialHealthPage.frontUploadSuccessLabel);
        assertEquals(message, financialHealthPage.frontUploadSuccessLabel.getText().trim());
    }

    private void verifyBackUploadSuccessWithMessage(String message) {
        waitUntilElementVisible(financialHealthPage.backUploadSuccessLabel);
        assertEquals(message, financialHealthPage.backUploadSuccessLabel.getText().trim());
    }

    private static CTOS_SCORE getCTOSScore(String ctosScore) {
        switch (ctosScore.toLowerCase()) {
            case "no score":
                return CTOS_SCORE.POOR;
            case "poor":
                return CTOS_SCORE.POOR;
            case "low":
                return CTOS_SCORE.LOW;
            case "fair":
                return CTOS_SCORE.FAIR;
            case "good":
                return CTOS_SCORE.GOOD;
            case "very good":
                return CTOS_SCORE.VERY_GOOD;
            case "excellent":
                return CTOS_SCORE.EXCELLENT;
            default:
                return CTOS_SCORE.INVALID;
        }
    }

    private String getCtosImageFileName(String ctosScore) {
        switch (getCTOSScore(ctosScore)) {
            case NO_SCORE:
                return Constants.CTOS_POOR;
            case POOR:
                return Constants.CTOS_POOR;
            case LOW:
                return Constants.CTOS_LOW;
            case FAIR:
                return Constants.CTOS_FAIR;
            case GOOD:
                return Constants.CTOS_GOOD;
            case VERY_GOOD:
                return Constants.CTOS_VERY_GOOD;
            case EXCELLENT:
                return Constants.CTOS_EXCELLENT;
            case INVALID:
            default:
                return "";
        }
    }

    private String getCtosImageFileNameResult(String ctosScore) {
        switch (getCTOSScore(ctosScore)) {
            case POOR:
                return Constants.CTOS_POOR_RESULT;
            case LOW:
                return Constants.CTOS_LOW_RESULT;
            case FAIR:
                return Constants.CTOS_FAIR_RESULT;
            case GOOD:
                return Constants.CTOS_GOOD_RESULT;
            case VERY_GOOD:
                return Constants.CTOS_VERY_GOOD_RESULT;
            case EXCELLENT:
                return Constants.CTOS_EXCELLENT_RESULT;
            case INVALID:
            default:
                return "";
        }
    }

    private void assertCtosJourney() {
        assertEquals("ctos", seleniumUtil.getSessionStorageValue("site-journey"));
    }

    private void setAsCTOSPage() {
        log.info("site-journey: {}", seleniumUtil.getSessionStorageValue("site-journey"));
        if (!seleniumUtil.getSessionStorageValue("site-journey").equals("ctos")) {
            seleniumUtil.setSessionStorage("site-journey", "ctos");
            getDriver().navigate().refresh();
        }

    }
}
