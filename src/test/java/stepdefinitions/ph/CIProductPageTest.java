package stepdefinitions.ph;

import enums.DisplayType;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.ph.CIEntryPage;
import pageobjects.ph.CIPartnerPage;
import pageobjects.ph.CIPartnerPageApplyPopup;
import pageobjects.ph.PHPIForm;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.Map;
import java.util.Random;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Slf4j
public class CIProductPageTest extends CICommonStep {

    @Autowired
    private CIEntryPage ciEntryPage;

    @Autowired
    private CIPartnerPage ciPartnerPage;

    @Autowired
    private CIPartnerPageApplyPopup ciPartnerPageApplyPopup;

    private static final String PRODUCT_PAGE_URL = "product-page-url";
    private static final String FORM_STATE = "form-state";
    private static final String FORM_KIND = "form-kind";

    private enum FORM_TYPE {
        CAR_DETAILS,
        PERSONAL_INFO,
        APPLY_POPUP
    }

    @Given("Open the CI Product page")
    public void openTheCIProductPage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CI_PARTNER + "/malayan-insurance");
    }

    @When("Verify CI page displayed")
    public void verifyCIPageDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI, SeleniumUtil.VerifyMethod.HARD);
    }

    @When("Click on any logo on Top Insurance Companies in Philippines: bar")
    public void clickOnAnyLogoOnTopInsuranceCompaniesInPhilippinesBar() throws PendingException {
        WebElement anyInsuranceCompany = ciEntryPage.getAnyTopInsuranceCompanies();
        pageData.setCustomData(PRODUCT_PAGE_URL, anyInsuranceCompany.getAttribute("href"));
        clickElementUsingScript(anyInsuranceCompany);
        waitUntilFinishRedirectToURL(pageData.getCustomData(PRODUCT_PAGE_URL));
    }

    @When("Click on Get Quote CTA")
    public void clickOnGetQuoteCTA() throws PendingException {
        clickElement(ciPartnerPage.getQuoteBtn);
        waitUntilElementVisible(ciPartnerPage.applyPopup);
    }

    @Then("Verify CI Product page displayed")
    public void verifyCIProductPageDisplayed() throws PendingException {
        assertURL(pageData.getCustomData(PRODUCT_PAGE_URL));
        waitUntilElementVisible(By.xpath("//div[@id='productpage-main']"));
        By heroSectionLocator = By.xpath("//section[@id='hero-section']");
        assertTrue(elementExist(heroSectionLocator));
        assertTrue(getDriver().findElement(heroSectionLocator).isDisplayed());
    }

    @When("Verify pop up form appearance")
    public void verifyPopUpFormAppearance() throws PendingException {
        waitUntilElementVisible(ciPartnerPage.applyPopup);
        pageData.setCustomData(FORM_KIND, FORM_TYPE.APPLY_POPUP.name());
        assertTrue(ciPartnerPage.applyPopup.isDisplayed());
    }

    @When("Through dropdown, Enter your car details: {string}, {string}, {string}, {string}, and {string}")
    public void throughDropdownEnterYourCarDetailsAnd(String carBrand, String carModel, String carYear, String carVariant, String primaryUse) throws PendingException {
        pageData.setCustomData(FORM_STATE, FORM_TYPE.CAR_DETAILS.name());
        selectDropdownWithValueByElement(carBrand, ciPartnerPageApplyPopup.carBrandDropdown, globalManager.display == DisplayType.DESKTOP ? 1 : 0);
        selectDropdownWithValueByElement(carModel, ciPartnerPageApplyPopup.carModelDropdown, globalManager.display == DisplayType.DESKTOP ? 1 : 0);
        selectDropdownWithValueByElement(carYear, ciPartnerPageApplyPopup.carYearDropdown);
        selectDropdownWithValueByElement(carVariant, ciPartnerPageApplyPopup.carVariantDropdown);
        selectDropdownWithValueByElement(primaryUse, ciPartnerPageApplyPopup.carUsageDropdown, 0);
    }

    @When("Click on Next CTA")
    public void clickOnNextCTA() throws PendingException {
        setLatestEmailTimestamp(System.currentTimeMillis()/ 1000L);
        if (pageData.getCustomData(FORM_STATE) == null)
            return;

        switch (FORM_TYPE.valueOf(pageData.getCustomData(FORM_STATE))) {
            case CAR_DETAILS:
                clickElement(ciPartnerPageApplyPopup.carDetailsNextBtn);
                waitUntilElementVisible(ciPartnerPageApplyPopup.piForm);
                break;
            case PERSONAL_INFO:
                clickElement(ciPartnerPageApplyPopup.personalInfoNextBtn);
                waitUntilElementVisible(ciPartnerPageApplyPopup.summaryForm);
                break;
        }
    }

    @When("Click Next button on Car details form")
    public void clickNextButtonOnCarDetailsForm() throws PendingException{
        pageData.setCustomData(FORM_STATE, FORM_TYPE.CAR_DETAILS.name());
        clickOnNextCTA();
    }

    @When("Click Next button on PI Form")
    public void clickNextButtonOnPIForm() throws PendingException {
        pageData.setCustomData(FORM_STATE, FORM_TYPE.PERSONAL_INFO.name());
        setLatestEmailTimestamp(System.currentTimeMillis()/ 1000L);
        clickOnNextCTA();
    }

    @When("Click Apply button on Car Details information")
    public void clickApplyButtonOnCarDetailsInformation() throws PendingException {
        clickElement(ciPartnerPageApplyPopup.applyBtn);
        waitUntilElementVisible(ciPartnerPageApplyPopup.thankyouForm);
    }

    @When("Enter Personal Information: First Name {string}, Last Name {string}, Email {string}, and Phone Number {string}")
    public void enterPersonalInformation(String firstName, String lastName, String emailAddress, String phoneNumber) throws PendingException {
        pageData.setCustomData(FORM_STATE, FORM_TYPE.PERSONAL_INFO.name());
        waitUntilAttributeElementContains(ciPartnerPageApplyPopup.piForm, "class", "active");
        enterInputWithTextByElement(firstName, ciPartnerPageApplyPopup.firstNameInput);
        enterInputWithTextByElement(lastName, ciPartnerPageApplyPopup.lastNameInput);
        enterInputWithTextByElement(emailAddress, ciPartnerPageApplyPopup.emailInput);
        enterInputWithTextByElement(phoneNumber, ciPartnerPageApplyPopup.phoneInput);
    }

    @When("Select I Agree to the Terms and Conditions and Privacy Policy")
    public void selectIAgreeToTheTermsAndConditionsAndPrivacyPolicy() throws PendingException {
        if (pageData.getCustomData(FORM_KIND) != null && FORM_TYPE.valueOf(pageData.getCustomData(FORM_KIND)).equals(FORM_TYPE.APPLY_POPUP))
            seleniumUtil.checkCheckBoxElement(ciPartnerPageApplyPopup.tncCheckbox, true);
        else {
            PHPIForm PIForm = loadPageComponent(PHPIForm.class);
            PIForm.checkTNCAgreement(seleniumUtil);
        }
    }

    @When("Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.")
    public void selectIWouldLikeToReceiveUpdates() throws PendingException {
        if (pageData.getCustomData(FORM_KIND) != null && FORM_TYPE.valueOf(pageData.getCustomData(FORM_KIND)).equals(FORM_TYPE.APPLY_POPUP))
            seleniumUtil.checkCheckBoxElement(ciPartnerPageApplyPopup.offerCheckbox, true);
        else {
            PHPIForm PIForm = loadPageComponent(PHPIForm.class);
            PIForm.checkOffers(seleniumUtil);
        }
    }

    @When("Verify the Car Information Details Verification")
    public void verifyTheCarInformationDetailsVerification() throws PendingException {
        assertTrue(ciPartnerPageApplyPopup.summaryForm.isDisplayed());
        String formSummaryTextXpath = "//div[@class='carousel-inner inner-product-apply']/div[contains(@class, 'item')][3]//div[@class='row text-center product-apply-summary-text']";
        verifyElementContent(Map.ofEntries(
                Map.entry(By.xpath(formSummaryTextXpath + "//span[1]/h4"), "Car Details"),
                Map.entry(By.xpath(formSummaryTextXpath + "//span[2]/h4"), "Primary use of your car"),
                Map.entry(By.xpath(formSummaryTextXpath + "//span[3]/h4"), "Total Premium")
        ));
    }

    @When("Scroll down until sticky bar appears")
    public void scrollDownUntilStickyBarAppears() throws PendingException {
        By scrollTargetLocator = By.tagName("footer");
        waitUntilElementVisible(scrollTargetLocator);
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView({behavior: \"smooth\", block: \"start\"});", getDriver().findElement(scrollTargetLocator));
        waitUntilElementVisible(ciPartnerPage.stickyNavBar);
    }

    @When("Click on Get Quote CTA on Sticky bar")
    public void clickOnGetQuoteCTAOnStickyBar() throws PendingException {
        clickElement(ciPartnerPage.stickyNavBarGetQuoteBtn);
        waitUntilElementVisible(ciPartnerPage.applyPopup);
    }

    @Then("Verify for the Thank you for applying displayed")
    public void verifyForTheThankYouForApplyingDisplayed() throws PendingException {
        assertTrue(ciPartnerPageApplyPopup.thankyouForm.isDisplayed());
    }

    @Then("Click on Close CTA")
    public void clickOnCloseCTA() throws PendingException {
        clickElement(ciPartnerPageApplyPopup.thankyouForm.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//a[@class='product-apply-close']" :
                ".//a[@class='product-apply-close-m']")));
    }

    @When("Scroll down into Is this the right product for you?")
    public void scrollDownIntoIsThisTheRightProductForYou() throws PendingException {
        scrollElementToMiddle(ciPartnerPage.featureTextView);
    }

    @When("Click on Compare Now CTA")
    public void clickOnCompareNowCTA() throws PendingException {
        clickElement(ciPartnerPage.featureCompareNowBtn);
        waitForNewQuotePage();
    }

    @When("Enter your car usage information by selecting {string} as What is the primary use of your car?")
    public void enterYourCarUsageInformationBySelectingAsWhatIsThePrimaryUseOfYourCar(String carUsage) throws PendingException {
        setNewQuotePrimaryUse(carUsage);
    }

    @When("Click on Get Results CTA")
    public void clickOnGetResultsCTA() throws PendingException {
        newQuoteClickOnGetResultBtn();
    }

    @When("Scroll down into Stay with us section")
    public void scrollDownIntoStayWithUsSection() throws PendingException {
        scrollElementToMiddle(ciPartnerPage.stayWithUsView);
    }

    @When("Input the email {string}")
    public void inputTheEmail(String emailAddress) throws PendingException {
        seleniumUtil.waitUntilElementAppearOnViewPort(ciPartnerPage.emailInputView);
        String randomEmail = emailGenerate(emailAddress);
        if (pageData.getCustomData("randomEmail") == null)
            pageData.setCustomData("randomEmail", randomEmail);
        enterInputWithTextByElement(pageData.getCustomData("randomEmail"), ciPartnerPage.emailInputView);
    }

    private String emailGenerate(String emailAddress){
        String[] randomEmailAddress = emailAddress.split("@");
        Random rand = new Random(); //instance of random class
        return randomEmailAddress[0] + rand.nextInt(100) + "@" + randomEmailAddress[1];
    }

    @When("Click on OK CTA")
    public void clickOnOKCTA() throws PendingException {
        clickElement(ciPartnerPage.subscribeOkBtn);
        waitUntilElementVisible(ciPartnerPage.subscriptionTextview);
    }

    @When("Scroll into Related Products")
    public void scrollIntoRelatedProducts() throws PendingException {
        scrollElementToMiddle(ciPartnerPage.relatedProductView);
        seleniumUtil.waitUntilElementAppearOnViewPort(ciPartnerPage.relatedProductView, false);
    }

    @When("Clicks image on any related product")
    public void clicksImageOnAnyRelatedProduct() throws PendingException {
        navigateIntoRelatedProduct(ciPartnerPage.getAnyRelatedProduct().findElement(By.xpath(".//img")),
                ciPartnerPage.getAnyRelatedProduct().findElement(By.xpath(".//div[@class='related-prod-image']/a")));
    }

    @When("Clicks name on any related product")
    public void clicksNameOnAnyRelatedProduct() throws PendingException {
        navigateIntoRelatedProduct(ciPartnerPage.getAnyRelatedProduct().findElement(By.xpath(".//p[@class = 'text-primary']")),
                ciPartnerPage.getAnyRelatedProduct().findElement(By.xpath(".//p[@class = 'text-primary']/a")));
    }

    private void navigateIntoRelatedProduct(WebElement clickTarget, WebElement anchor) {
        pageData.setCustomData(PRODUCT_PAGE_URL, anchor.getAttribute("href"));
        clickElement(clickTarget);
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        String secondTabHandle = new ArrayList<>(getDriver().getWindowHandles()).get(1);
        getDriver().switchTo().window(secondTabHandle);
        waitUntilFinishRedirectToURL(pageData.getCustomData(PRODUCT_PAGE_URL));
    }

    @Then("Verify {string} message displayed after submit")
    public void verifyMessageDisplayedAfterSubmit(String subsciptionMessage) throws PendingException {
        log.info(ciPartnerPage.subscriptionTextview.getText());
        assertEquals(subsciptionMessage, ciPartnerPage.subscriptionTextview.getText());
    }

    @Then("Verify it can navigate properly to the related product")
    public void verifyItCanNavigateProperlyToTheRelatedProduct() throws PendingException {
        assertURL(pageData.getCustomData(PRODUCT_PAGE_URL));
    }

}
