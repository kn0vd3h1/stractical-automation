package stepdefinitions.my;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.CCProductPage;
import pageobjects.my.CCResultPage;
import pageobjects.my.CCSubmitFormPage;
import pageobjects.my.MYHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import utils.StringUtil;

import javax.mail.MessagingException;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

@Slf4j
public class CCSubmitSteps extends AbstractSteps {
    private final MYHomePage myHomePage;
    private static String JOURNEY_ID;
    @Autowired
    private CCResultPage ccResultPage;
    @Autowired
    private CCSubmitFormPage ccSubmitFormPage;
    @Autowired
    private CCProductPage ccProductPage;

    @Autowired
    public CCSubmitSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        myHomePage = loadPageComponent(MYHomePage.class);
    }

    @When("Verify CC Result Page")
    public void verifyCCResultPage() throws PendingException {
        assertURL(getBaseUrl() + URLSlugs.CC);
        myHomePage.handleScammerWarningPopup();
    }

    @When("Select Category {string}")
    public void clickCategory(String category) throws PendingException {
        clickElementByLocator(By.xpath((globalManager.display.equals(DisplayType.MOBILE)) ? "//div[@class='archive-content']//a[contains(.,'" + category + "')]" : "//div[@class='archive-box' and contains(.,'" + category + "')]"));

    }

    @When("Select Filter By Checkbox {string}")
    public void clickOnFilterByCheckbox(String checkboxLabel) throws PendingException {
        waitUntilElementVisible(By.xpath("//div[@id='list-data']/child::*"));
        myHomePage.closeSurveyOnly();
        myHomePage.handleScammerWarningPopup();
        if (globalManager.display.equals(DisplayType.DESKTOP)) {
            checkCheckBoxElement(By.xpath("//div[@id='collapse1']/form//div[@class = 'radio check' and contains(.,'" + checkboxLabel + "')]"), true);
        } else {
            clickElement(ccResultPage.mobileFilterIcon);
            waitUntilElementVisible(ccResultPage.mobileFilterView);

            String checkboxXpath = "//div[@id='filter']//label[contains(.,'" + checkboxLabel + "')]";
            scrollIntoElement(getDriver().findElement(By.xpath(checkboxXpath)));
            checkCheckBoxElement(By.xpath(checkboxXpath), true);

            scrollIntoElement(ccResultPage.mobileFilterViewFilterBtn);
            clickElement(ccResultPage.mobileFilterViewFilterBtn);
            waitUntilElementGone(ccResultPage.mobileFilterView);
        }

    }

    @When("Select {string} as Filter on Credit Card result")
    public void selectAsFilterOnCreditCardResult(String filterName) throws PendingException {
        verifyPageUrl(URLSlugs.CC_ALL, SeleniumUtil.VerifyMethod.HARD);
        myHomePage.closeSurveyOnly();
        myHomePage.handleScammerWarningPopup();
        WebElement firstDataByDefault = ccResultPage.getAnyProduct();
        if (globalManager.display == DisplayType.DESKTOP) {
            waitUntilElementVisible(By.xpath("//div[@id='collapse1']//label[.='Show only cards from']"));
            String checkboxXpath = "//div[@id='collapse1']//div[@class='radio check' and contains(.,'" + filterName + "')]";
            waitUntilElementVisible(By.xpath(checkboxXpath));
            if (!getDriver().findElement(By.xpath(checkboxXpath + "//input")).isSelected())
                clickElementByLocator(By.xpath(checkboxXpath));
        } else {
            clickElement(ccResultPage.mobileFilterIcon);
            waitUntilElementVisible(ccResultPage.mobileFilterView);

            String checkboxXpath = "//div[@id='filter']//label[contains(.,'" + filterName + "')]";
            scrollIntoElement(getDriver().findElement(By.xpath(checkboxXpath)));
            checkCheckBoxElement(By.xpath(checkboxXpath), true);

            scrollIntoElement(ccResultPage.mobileFilterViewFilterBtn);
            clickElement(ccResultPage.mobileFilterViewFilterBtn);
            waitUntilElementGone(ccResultPage.mobileFilterView);
        }
        seleniumUtil.waitFor(ExpectedConditions.stalenessOf(firstDataByDefault));
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(ccResultPage.listContainer, By.tagName("div")));
    }

    @When("Verify CC Application Form Step {int}")
    public void verifyCCApplicationFormStep(int step) throws PendingException {
        switch (step) {
            case 1:
                verifyPersonalDetailsPage();
                break;
            case 2:
                verifyIncomeInformation();
                myHomePage.closeSurveyOnly();
                break;
        }
    }

    @When("Enter CC Personal Information with Full Name {string} and Phone Number {string} and Email {string}")
    public void enterPersonalInformationWithFullNameAndPhoneNumberAndEmail(String fullName, String phoneNumber, String emailAddress) throws PendingException {
//      verifyPageUrl(URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId(), SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        enterInputWithTextByElement(fullName, ccSubmitFormPage.fullNameInput);
        enterInputWithTextByElement(phoneNumber, ccSubmitFormPage.phoneInput);
        if (isMobile()) scrollElementToBelowNavbarHeader(ccSubmitFormPage.emailInput);
        enterInputWithTextByElement(emailAddress, ccSubmitFormPage.emailInput);
    }

    @When("Select {string} as Nationality on Card Information form")
    public void selectAsNationalityOnCCForm(String nationality) throws PendingException {
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        if (nationality.equalsIgnoreCase("malaysian"))
            clickElement(ccSubmitFormPage.nationalityMalayRadio);
        else
            clickElement(ccSubmitFormPage.nationalityExpatRadio);
    }

    @When("Select {string} as State of Residence on Card Information form")
    public void selectAsStateOfResidenceOnCCForm(String residence) throws PendingException {
        selectDropdownWithValueByElement(residence, ccSubmitFormPage.residenceOption);
    }

    @When("Enter with IC Number {string}")
    public void enterWithICNumber(String icNumber) throws PendingException {
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        if (ccSubmitFormPage.passportInputEx.isDisplayed())
            enterInputWithTextByElement(icNumber, ccSubmitFormPage.passportInputEx);
        else enterInputWithTextByElement(icNumber, ccSubmitFormPage.passportInput);
    }

    @When("Select {string} for Employment Type as CC Info")
    public void selectForEmploymentType(String employmentType) throws PendingException {
        selectDropdownWithValueByLocator(employmentType, By.id("employment_status_info"));
    }

    @When("Select {string} as Employment Type on Card Information form")
    public void selectAsEmploymentTypeOnCCPartnerForm(String employmentType) throws PendingException {
        selectDropdownWithValueByElement(employmentType, ccSubmitFormPage.employmentOption);
    }

    @When("Click Button Next on CC Application Form")
    public void clickButtonNext() throws PendingException {
        //make sure the button is not disabled
        assertFalse((Boolean)((JavascriptExecutor)getDriver())
                .executeScript("return arguments[0].hasAttribute('disabled');",
                        getElement(By.cssSelector(".btn-next-cc"))));
        clickElementByLocator(By.cssSelector(".btn-next-cc"));
    }

    @When("Click Personal Info Next Button on Card Information form")
    public void clickPersonalInfoNextButtonOnCCPartnerForm() throws PendingException {
        clickElement(ccSubmitFormPage.personalInfoNextBtn);
        waitUntilElementVisible(ccSubmitFormPage.otherInfoFormView);
    }

    @When("Select {string} for Credit History \\(> 12 months)")
    public void selectForCreditHistoryMonths(String creditHistoryAnswer) throws PendingException {
        clickElementByLocator(By.xpath("//li[contains(.,'" + creditHistoryAnswer + "')]/label"));
    }

    @When("Enter with Range Income {string}")
    public void enterWithRangeIncome(String incomeAmount) throws PendingException {
        enterInputWithTextByLocator(incomeAmount, By.id("range-income"));
    }

    @When("Click on CC Submit button")
    public void clickOnCCSubmitButton() throws PendingException {
        if (isMobile())
            scrollElementToBelowNavbarHeader(ccSubmitFormPage.submitBtn);
        setLatestEmailTimestamp(System.currentTimeMillis()/ 1000L);
        clickElement(ccSubmitFormPage.submitBtn);
    }

    @When("Click Apply Now button on any credit card list")
    public void applyAnyCreditCard() throws PendingException {
        ccResultPage.waitForProduct();
        WebElement _product = ccResultPage.getAnyProduct();
        String partnerDataID = ccResultPage.getApplyBtnOfThisItem(_product).getAttribute("data-productid");
        assertNotNull(partnerDataID);
        setPartnerDataId(partnerDataID);
        ccResultPage.applyOnThisItem(_product);
        seleniumUtil.waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId());
    }

    @Then("Verify success page")
    public void verifySuccessPage() throws PendingException {
        waitUntilFinishRedirectToURLContains(getBaseUrl() + URLSlugs.CC_SUCCESS);
        verifyPageUrl(URLSlugs.CC_SUCCESS, SeleniumUtil.VerifyMethod.SOFT);
    }

    private void verifyPersonalDetailsPage() throws PendingException {
        verifyPageUrl(URLSlugs.CC_BEST_DEAL, SeleniumUtil.VerifyMethod.SOFT);
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
    }

    private void verifyIncomeInformation() throws PendingException {
        waitUntilElementVisible(By.cssSelector(".step-detail-container"));
        assertTrue(getDriver().findElement(By.xpath("//div[@class='step-detail-container slight-right']")).isDisplayed());
    }

    @When("Click {string} Product name {string}")
    public void clickTextProductName(String textOrLogo, String productName) throws PendingException, InterruptedException {
        String cardListXpath = "//div[@id='list-data']/child::*";
        waitUntilElementVisible(By.xpath(cardListXpath));

        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.id("list-data"), By.xpath(cardListXpath)));
        List<WebElement> creditCardDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on //div[@id='list-data']//div[@class='hidden-xs hidden-sm']/a[contains(.,'Standard Chartered Liverpool FC Cashback')]
        assertNotEquals(0, creditCardDataList.size());

        String productByNameXpath = globalManager.display.equals(DisplayType.DESKTOP) ?
                "//div[@id='list-data']//div[@class='hidden-xs hidden-sm']/a[contains(.,'"+ productName +"')]" :
                "//div[@id='list-data']//div[@class='visible-xs visible-sm']//a[contains(.,'"+ productName +"')]";

        if (textOrLogo.equalsIgnoreCase("logo")) {
            StringBuilder productByLogoXpath = new StringBuilder(productByNameXpath);
            productByLogoXpath.append("/ancestor::div[contains(@class,'data-box panel')]");
            String logoXpath = globalManager.display.equals(DisplayType.DESKTOP) ?
                    "//div[@class='col-sm-3 text-right card-box']//img[@class = 'hidden-xs hidden-sm']" :
                    "//div[@class='col-xs-4 sponsored-logo-gap']//img[@class = 'visible-xs']";
            productByLogoXpath.append(logoXpath);
            productByNameXpath = productByLogoXpath.toString();
        }
        By locator = By.xpath(productByNameXpath);
        WebElement setURL = getDriver().findElement(locator);
        setProductPageUrl(textOrLogo.equalsIgnoreCase("logo") ? setURL.findElement(By.xpath("./ancestor::a")).getAttribute("href") : setURL.getAttribute("href"));
        System.out.println(getProductPageUrl());
        if (globalManager.display.equals(DisplayType.MOBILE)) {
            WebElement clickTarget = getDriver().findElement(locator);
            scrollElementToMiddle(clickTarget);
            seleniumUtil.waitUntilElementAppearOnViewPort(clickTarget);
            clickElementByLocatorUsingScript(locator);
        } else
            clickElementByLocator(locator);
    }

    @When("Click Apply Now button on credit card Product Page with name {string}")
    public void clickApplyNowButtonOnCreditCardProductPageWithName(String linkProduct) throws PendingException {
        System.out.println(getProductPageUrl());
        assertURL(getProductPageUrl());
        By applyBtnLocator = By.xpath((globalManager.display.equals(DisplayType.DESKTOP)) ?
                "//div[@id='btn-apply-desktop']/a[contains(.,'Apply Now')]" :
                "//div[@id='btn-apply-mobile']/a[contains(.,'Apply Now')]");
        waitUntilElementVisible(applyBtnLocator);
        String redirectUrl = getDriver().findElement(applyBtnLocator).getAttribute("href");
        setPartnerDataId(StringUtil.getQueryParamValueFromUrl(redirectUrl, "productId"));
        clickElement(getDriver().findElement(applyBtnLocator));
//        waitUntilFinishRedirectToURLContains(redirectUrl);
    }

    @When("Click Apply Now button on credit card with name {string}")
    public void clickApplyNowButtonOnSpecificCC(String ccName) throws PendingException {
        WebElement applyBtn = ccResultPage.getApplyBtnOfThisItem(ccResultPage.getProductWithThisName(ccName));
        setPartnerDataId(applyBtn.getAttribute("data-productid"));
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
        System.out.println("data-redirect-url: " + getProductRedirectUrl());
        clickElement(applyBtn);
//        if(!ccSubmitFormPage.popupNotesChecking.isDisplayed())
//            waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId());
    }

    @When("Click Title Product on credit card with name {string}")
    public void clickTitleProductOnCreditCardWithName(String ccName) throws PendingException {
        WebElement productTitle = ccResultPage.getTitleOfThisItem(ccResultPage.getProductWithThisName(ccName));
        setProductPageUrl(productTitle.getAttribute("href"));
        clickElement(productTitle);
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    @When("Click Image Product on credit card with name {string}")
    public void clickImageProductOnCreditCardWithName(String ccName) throws PendingException {
        assertTrue(ccResultPage.listItems.size() > 0);
        WebElement productImage = ccResultPage.getImageOfThisItem(ccResultPage.getProductWithThisName(ccName));
        setProductPageUrl(productImage.getAttribute("href"));
        clickElement(productImage);
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    @When("Click Apply Now button on CC Product page")
    public void andClickApplyNowButtonOnCCProductPage() throws PendingException {
        assertNotNull(getProductPageUrl());
        assertURL(getProductPageUrl());
        String redirectUrl = ccProductPage.getApplyNowBtnLink().getAttribute("href");
        setPartnerDataId(StringUtil.getQueryParamValueFromUrl(redirectUrl, "productId"));
        clickElement(ccProductPage.getApplyNowBtn());
//        waitUntilFinishRedirectToURL(redirectUrl);
    }

    @When("Scroll down cc product page until sticky bar appears")
    public void scrollDownCcProductPageUntilStickyBarAppears() throws PendingException {
        verifyPageUrl(URLSlugs.CC_PRODUCT, SeleniumUtil.VerifyMethod.SOFT);
        By locator = By.tagName("footer");
        waitUntilElementVisible(locator);
        seleniumUtil.scrollIntoElement(getDriver().findElement(locator), false);
        waitUntilElementVisible(ccProductPage.stickyApplyBtn);
    }

    @When("Click Sticky Apply Now button on CC Product page")
    public void clickStickyApplyNowButtonOnCCProductPage() throws PendingException {
        String redirectUrl = ccProductPage.stickyApplyBtn.getAttribute("href");
        setPartnerDataId(StringUtil.getQueryParamValueFromUrl(redirectUrl, "productId"));
        clickElement(ccProductPage.stickyApplyBtn);
//        waitUntilFinishRedirectToURL(redirectUrl);
    }

    @When("Check skeleton loader")
    public void checkSkeletonLoader() throws PendingException {
        seleniumUtil.waitUntilAttributeElementContains(ccResultPage.ccSkeletonLoader, "style", "none");
    }

    @And("Verify Affiliate Logo and label")
    public void verifyAffiliateLogoAndLabel() throws PendingException {
        assertTrue(ccResultPage.getCcAffilateLogo().isEnabled());
    }

    @And("Add Newtab and close tab")
    public void addNewtabAndCloseTab() throws PendingException {
        seleniumUtil.closesTheTab();
        getDriver().get(getBaseUrl() + URLSlugs.CC_ALL);
        seleniumUtil.clearSessionStorage();
        getDriver().navigate().refresh();
    }

    @And("Verify NOT Affiliate Logo and label")
    public void verifyNOTAffiliateLogoAndLabel() throws PendingException {
        assertFalse(seleniumUtil.elementExist(By.xpath("//div[@class='affiliate-banner hidden-xs']/img[1]")));
    }

    @When("Verify Affiliate journey id is display")
    public void verifyAffiliateJourneyIdIsDisplay() throws PendingException {
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {

            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return (Boolean) !seleniumUtil.getSessionStorageValue("journey_id").equals("");
            }
        });
        JOURNEY_ID = seleniumUtil.getSessionStorageValue("journey_id");
        log.info("journey_id: {}", JOURNEY_ID);
        assertNotEquals("", JOURNEY_ID);
    }

    @And("Verify same Affiliate journey id is display")
    public void verifySameAffiliateJourneyIdIsDisplay() throws PendingException {
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {

            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return (Boolean) !seleniumUtil.getSessionStorageValue("journey_id").equals("");
            }
        });
        String journey_id = seleniumUtil.getSessionStorageValue("journey_id");
        assertNotEquals("", journey_id);
        log.info("journey_id same: {}", journey_id);
        assertEquals(JOURNEY_ID, journey_id);

    }

    @And("Verify Affiliate journey id \\(A) is display")
    public void verifyAffiliateJourneyIdAIsDisplay() throws PendingException {
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {

            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return (Boolean) !seleniumUtil.getSessionStorageValue("journey_id").equals("");
            }
        });
        JOURNEY_ID = seleniumUtil.getSessionStorageValue("journey_id");
        log.info("journey_id A: {}", JOURNEY_ID);
//        assertNotEquals("", JOURNEY_ID);
    }

    @And("Verify new Affiliate journey id \\(B) is display")
    public void verifyNewAffiliateJourneyIdBIsDisplay()  throws PendingException {
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {

            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return (Boolean) !seleniumUtil.getSessionStorageValue("journey_id").equals("");
            }
        });
        String journey_id = seleniumUtil.getSessionStorageValue("journey_id");
        assertNotEquals("", journey_id);
        log.info("journey_id B: {}", journey_id);
        assertNotEquals(JOURNEY_ID, journey_id);
    }

    @Then("Verify Affiliate journey id is not display")
    public void verifyAffiliateJourneyIdIsNotDisplay() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        getDriver().switchTo().window(tabHandles.get(0));
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {

            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return (Boolean) seleniumUtil.getSessionStorageValue("journey_id").equals("");
            }
        });
        assertEquals("", seleniumUtil.getSessionStorageValue("journey_id"));
    }

    @And("Verify the PlaceHolder {string}")
    public void verifyThePlaceHolder(String placeholder) throws PendingException {
        String actualPlaceholder = getElement(By.id("range-income")).getAttribute("placeholder");
        assertEquals(placeholder, actualPlaceholder.replaceAll(",", ""));
    }

    @And("Verify Pop-Up Income Validation Form")
    public void verifyPopUpIncomeValidationForm() throws PendingException {
        waitUntilAttributeElementContains(ccSubmitFormPage.popupMonthlyChecking, "style", "block");
        assertTrue(ccSubmitFormPage.popupMonthlyChecking.isDisplayed());
    }

    @And("Verify Click Button {string}")
    public void verifyClickButton(String recommendMeCreditCards) throws PendingException {
        assertTrue(ccSubmitFormPage.recommendMeCreditCards.isDisplayed());
    }

    @And("Verify URL Button {string}  is going to CC Result Page")
    public void verifyURLButtonIsGoingToCCResultPage(String recommendMeCreditCards) throws PendingException {
        assertTrue(ccSubmitFormPage.recommendMeCreditCards.getAttribute("href").contains(URLSlugs.CC));
    }

    @And("Click Button {string}")
    public void clickButton(String updateMyMonthlyIncome) throws PendingException {
        clickElement(ccSubmitFormPage.updateMyMonthlyIncome);
        waitUntilElementGone(ccSubmitFormPage.popupMonthlyChecking);
    }

    @When("Verify Pop-Up Application Notes Validation Form")
    public void verifyPopUpApplicationNotesValidationForm() throws PendingException {
        waitUntilElementVisible(ccSubmitFormPage.popupNotesChecking);
        assertTrue(ccSubmitFormPage.popupNotesChecking.isDisplayed());
        assertTrue(ccSubmitFormPage.popupNotesOverlay.isDisplayed());
    }

    @When("Click Back Button")
    public void clickBackButton() throws PendingException {
        clickElement(ccSubmitFormPage.popupNotesBtnBack);
        waitUntilElementGone(ccSubmitFormPage.popupNotesChecking);
        waitUntilElementGone(ccSubmitFormPage.popupNotesOverlay);
    }

    @When("Click Continue Button")
    public void clickContinueButton() throws PendingException {
        waitUntilElementVisible(ccSubmitFormPage.popupNotesChecking);
        clickElement(ccSubmitFormPage.popupNotesBtnContinue);
    }
}
