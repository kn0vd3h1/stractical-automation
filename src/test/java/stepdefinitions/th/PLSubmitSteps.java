package stepdefinitions.th;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.th.THHomePage;
import pageobjects.th.THPIForm;
import stepdefinitions.base.AbstractSteps;
import stepdefinitions.base.BaseSteps;
import utils.SeleniumUtil;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;
import static stepdefinitions.base.BaseSteps.CTAType.CI_CTA;

@Slf4j
public class PLSubmitSteps extends AbstractSteps {
    THHomePage homePage;
    private static String REDIRECT_URL = "redirect-url";

    @Autowired
    public PLSubmitSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.homePage = loadPageComponent(THHomePage.class);
    }


    @And("Verify the Personal Loans funnel page appears")
    public void verifyThePersonalLoansFunnelPageAppears() throws PendingException {
        //verify page url to ensure function is done in correct page
        verifyPageUrl(URLSlugs.PL, SeleniumUtil.VerifyMethod.IGNORETRAILING);
    }

    @And("select {string} as career question with click the dropdown")
    public void selectAsCareerQuestionWithClickTheDropdown(String employerStatus) throws PendingException {
        String selectEmployee = (employerStatus.equals("Private company employee")) ? "พนักงานบริษัทเอกชน" : (employerStatus.equals("official")) ? "ข้าราชการ" : "เจ้าของกิจการ";
        selectDropdownWithValueByLocator(selectEmployee, By.xpath("//select[@id='employer_status']"));
    }

    @And("select {string} as Working age question")
    public void selectAsWorkingAgeQuestion(String workingAge) throws PendingException {
        String xpathTH = (workingAge.equals("1 year or more")) ? "1 ปีขึ้นไป" : (workingAge.equals("More than 6 months - 1 year")) ? "มากกว่า 6 เดือน - 1 ปี" : "น้อยกว่า 6 เดือน";
        selectDropdownWithValueByLocator(xpathTH, By.xpath("//select[@id='employ_duration']"));
    }

    @And("fill {string} in Loan amount needed")
    public void fillInLoanAmountNeeded(String loanAmount) throws PendingException {
        enterInputWithTextByLocator(loanAmount, By.id("loan-amount"));
    }

    @And("select {string} as Loan borrowing period with click the dropdown")
    public void selectAsLoanBorrowingPeriodWithClickTheDropdown(String loanTenure) throws PendingException {
        selectDropdownWithValueByLocator((loanTenure.equals("18 months")) ? "18 เดือน" : "data null", By.id("loan-tenure"));
    }

    @And("fill {string} in Monthly income field")
    public void fillInMonthlyIncomeField(String monthlyIncome) throws PendingException {
        enterInputWithTextByLocator(monthlyIncome, By.id("monthly-income"));
    }

    @And("Click on To Proceed button then wait for it to change to the Loan Result page")
    public void clickOnToProceedButtonThenWaitForItToChangeToTheLoanResultPage() throws PendingException {
        clickElement(getDriver().findElement(By.id("button-submit-loan")));
    }

    @And("click Register Now on any data in the given list")
    public void clickRegisterNowOnAnyDataInTheGivenList() throws PendingException {
        String cardListXpath = "//div[@id='list-data']/child::*";
        waitUntilElementVisible(By.xpath(cardListXpath));
        List<WebElement> creditCardDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on
        assertNotEquals(0, creditCardDataList.size());
        WebElement firstDataList = creditCardDataList.get(0);

        By applyBtnLocator = By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm text-center']/button[contains(@class,'btn-warning') and contains(@class,'btn-apply')]" :
                ".//div[@class='row visible-xs visible-sm']//button[contains(@class,'btn-warning') and contains(@class,'btn-apply')]");

        WebElement applyBtn = firstDataList.findElement(applyBtnLocator);
        log.info("redirect URL: " + applyBtn.getAttribute("data-url"));
        pageData.setCustomData(REDIRECT_URL , applyBtn.getAttribute("data-url"));
        clickElement(applyBtn);
    }

    @And("Check I agree with Terms and conditions and privacy policy")
    public void checkIAgreeWithTermsAndConditionsAndPrivacyPolicy() throws PendingException {
        THPIForm.checkAgreementPL(getDriver());
    }

    @Then("verify loan redirect site")
    public void verifyLoanRedirectSite() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        swithToWindow(1);
        seleniumUtil.verifyPageUrl(pageData.getCustomData(REDIRECT_URL), SeleniumUtil.VerifyMethod.SOFT);
//        seleniumUtil.verifyPageUrl("https://www.cimbthaionlinecampaign.com/", SeleniumUtil.VerifyMethod.SOFT);
        log.info("redirect URL: " + getDriver().getCurrentUrl());

        swithToWindow(0);
        verifyPageUrl(URLSlugs.PL_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.imagePLSuccessApp);
//        assertTrue(homePage.imagePLSuccessPageHeart.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCar.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageOrnament.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCash.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageMoney.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCoin.isDisplayed());
    }

    @And("Click on PL CTA Promotions section")
    public void clickOnPLCTAPromotionsSection() throws PendingException {
//        clickElementUsingScript(getDriver().findElement(By.xpath("//a[.='โปรโมชั่นสินเชื่อ']")));
        navigateInto(getBaseUrl() + "/promotion/personal-loan/");
        verifyPageUrl(URLSlugs.PL_Promotions, SeleniumUtil.VerifyMethod.SOFT);
    }

    @Then("verify loan redirect site promotions")
    public void verifyLoanRedirectSitePromotions() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        swithToWindow(1);
//        seleniumUtil.verifyPageUrl(pageData.getCustomData(REDIRECT_URL), SeleniumUtil.VerifyMethod.HARD);
        seleniumUtil.verifyPageUrl(getProductRedirectUrl(), SeleniumUtil.VerifyMethod.SOFT); //https://www.kbjcapital.co.th
        log.info("redirect URL: " + getDriver().getCurrentUrl());

        swithToWindow(0);
        verifyPageUrl(URLSlugs.PL_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.imagePLSuccessApp);
//        assertTrue(homePage.imagePLSuccessPageHeart.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCar.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageOrnament.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCash.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageMoney.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCoin.isDisplayed());
    }

    @And("Click on Car registration loan")
    public void clickOnCarRegistrationLoan() throws PendingException {
        clickElement(homePage.selectCar4Cash);
    }

    @And("Verify CarforCash product detail")
    public void verifyPageCarForCash() throws PendingException {
        assertTrue(homePage.detailCar4Cash.isDisplayed());
    }

    @And("Click Submit Car Loan")
    public void clickSubmitCarLoan() throws PendingException {
        if (globalManager.display == DisplayType.MOBILE) {
            scrollElementToBelowNavbarHeader(homePage.submitCar4CashMobile);
            setProductRedirectUrl(homePage.submitCar4CashMobile.getAttribute("data-provider-link"));
            clickElement(homePage.submitCar4CashMobile);
        } else {
            setProductRedirectUrl(homePage.submitCar4Cash.getAttribute("data-provider-link"));
            clickElement(homePage.submitCar4Cash);
        }
    }

    @Then("verify Car Loan redirect site")
    public void verifyCarLoanRedirectSite() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        swithToWindow(1);
        seleniumUtil.verifyPageUrl(getProductRedirectUrl(), SeleniumUtil.VerifyMethod.SOFT);
        log.info("redirect URL: " + getDriver().getCurrentUrl());

        swithToWindow(0);
        verifyPageUrl(URLSlugs.PL_CAR4CASH_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
//        waitUntilElementVisible(homePage.imagePLSuccessApp);
//        assertTrue(homePage.imagePLSuccessPageHeart.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCar.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageOrnament.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCash.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageMoney.isDisplayed());
//        assertTrue(homePage.imagePLSuccessPageCoin.isDisplayed());
    }

    @And("Click product list to see product details")
    public void clickProductListToSeeProductDetails() throws PendingException {
        verifyPageUrl(URLSlugs.PL_CAR4CASH, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.listProductCar4Cash);
        clickElement((isDesktop()) ? homePage.clickListProductCar4Cash : homePage.clickListProductCar4CashMobile);
    }

    @And("Click on the filter PL {string}")
    public void clickOnTheFilterPL(String productID) throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP) {
            String productFilterViewXpath = "//div[@class='form-group loan_filter_provider']";
            seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.xpath(productFilterViewXpath), By.tagName("div")));

            String productFilterXpath = productFilterViewXpath + "//input[@value='"+ productID +"']";
            seleniumUtil.clickElementByLocatorUsingScript(By.xpath(productFilterXpath+"/following-sibling::span"));
            seleniumUtil.waitFor(ExpectedConditions.elementSelectionStateToBe(By.xpath(productFilterXpath), true));
        } else {
            clickElement(homePage.mobileFilterIcon);
            waitUntilElementVisible(homePage.mobileFilterView);

            String checkboxXpath = "//div[@id='filter']//input[@value='"+ productID +"']/following-sibling::span";
            scrollIntoElement(seleniumUtil.getElement(By.xpath(checkboxXpath)));
            clickElementUsingScript(seleniumUtil.getElement(By.xpath(checkboxXpath)));
//            checkCheckBoxElement(By.xpath(checkboxXpath), true);

            clickElement(homePage.mobileFilterViewFilterBtn);
            waitUntilElementGone(homePage.mobileFilterView);
        }
        waitUntilElementVisible(By.xpath("//div[@id='list-data']/child::*"));
    }
}
