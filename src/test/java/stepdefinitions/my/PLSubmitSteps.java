package stepdefinitions.my;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.MYHomePage;
import pageobjects.my.PLInfoFormPage;
import pageobjects.my.PLProductPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import utils.StringUtil;

import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.*;

@Slf4j
public class PLSubmitSteps extends AbstractSteps {
    private final MYHomePage myHomePage;

    @Autowired
    private PLInfoFormPage plInfoFormPage;

    @Autowired
    public PLSubmitSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        myHomePage = loadPageComponent(MYHomePage.class);
    }

    @When("Verify PL Funnel Page")
    public void verifyPLFunnelPage() throws PendingException {
        assertURL(getBaseUrl() + URLSlugs.PL);
        myHomePage.handleScammerWarningPopup();
    }

    @When("Enter with Loan Amount {string}")
    public void enterWithLoanAmount(String loanAmount) throws PendingException {
        By inputLocator = By.id("loan-amount");
        waitUntilElementClickable(inputLocator);


        String cleanValue = getElement(inputLocator).getAttribute("value").replace(",", "");
        for (int i = 0; i < cleanValue.length(); i++) {
            getElement(inputLocator).sendKeys(Keys.BACK_SPACE);
        }
        enterInputWithTextByLocator(loanAmount, inputLocator);
    }

    @When("Click Button Next on PL Application Form")
    public void clickButtonNext() throws PendingException {
        clickElementByLocator(By.cssSelector(".btn-personal-info-next"));
    }

    @When("Select {string} for Loan Tenure")
    public void selectForLoanTenure(String loanTenure) throws PendingException {
        selectDropdownWithValueByLocator(loanTenure, By.id("ddl-loan-tenure"));
    }

    @When("Click Get Result Button")
    public void clickGetResultButton() throws PendingException {
        By locator = By.id("button-submit-loan");
        if (globalManager.display.equals(DisplayType.MOBILE)) scrollElementToMiddle(getDriver().findElement(locator));
        clickElementByLocator(locator);
    }

    @When("Verify PL Result Page")
    public void verifyPLResultPage() throws PendingException {
        verifyPageUrl(URLSlugs.PL_RESULT, SeleniumUtil.VerifyMethod.SOFT);
    }

    @When("Click Filter {string} checkbox")
    public void clickFilterCheckbox(String checkboxName) throws PendingException {
        if (globalManager.display.equals(DisplayType.DESKTOP)) {
            checkCheckBoxElement(By.xpath("//div[@class='col-sm-4 col-md-3 hidden-xs left-content']//label[contains(.,'" + checkboxName + "')]"), true);
        } else {
            clickElementByLocator(By.xpath("//i[@class='fa fa-filter']"));
            waitUntilElementVisible(By.xpath("//div[@id='filter']//div[@class='modal-body']"));

            String checkboxXpath = "//div[@id='filter']//label[contains(.,'" + checkboxName + "')]";
            scrollIntoElement(getDriver().findElement(By.xpath(checkboxXpath)));
            checkCheckBoxElement(By.xpath(checkboxXpath), true);

            clickElementByLocator(By.xpath("//div[@id='filter']//button[@class='close']"));
            waitUntilElementGone(By.xpath("//div[@id='filter']//div[@class='modal-body']"));
        }

    }

    @When("Click Apply Now button on loan with name {string}")
    public void clickApplyNowButtonOnLoanList(String loanName) throws PendingException, MalformedURLException {
        String cardListXpath = "//div[@id='list-data']/child::*";
        waitUntilElementVisible(By.xpath(cardListXpath));

        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.id("list-data"), By.xpath(cardListXpath)));
        List<WebElement> personalLoanDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on
        assertNotEquals(0, personalLoanDataList.size());
        By applyBtnLocator = By.xpath((globalManager.display.equals(DisplayType.DESKTOP)) ?
                "//div[@id='list-data']/descendant::div[@class='hidden-xs hidden-sm text-center']/a[contains(@data-productname, '" + loanName + "') and contains(.,'Apply Now')]" :
                "//div[@id='list-data']/descendant::div[@class='col-xs-6 col-sm-12 visible-xs']/a[contains(@data-productname, '" + loanName + "') and contains(.,'Apply Now')]");
        String normalizedUrl = getBaseUrl() + "/personal-loan/loan-information?productId="+ getElement(applyBtnLocator).getAttribute("data-productid") + "&providerId=" + getElement(applyBtnLocator).getAttribute("data-providerid");
        pageData.setCustomData(PLProductPageTest.PRODUCT_PAGE_URL, normalizedUrl);
        scrollElementToBelowNavbarHeader(getElement(applyBtnLocator));
        if (isMobile()) {
            waitUntilElementScrolledToNavbarGetSpecificYOffset(getElement(applyBtnLocator), 10);
        }
        clickElementByLocator(applyBtnLocator);
//        waitUntilFinishRedirectToURL(normalizedUrl);
    }

    @When("Enter PL Personal Information with Full Name {string} and Phone Number {string} and Email {string}")
    public void enterPLPersonalInformationWithFullNameAndPhoneNumberAndEmail(String fullName, String phoneNumber, String emailAddress) throws PendingException {
        enterInputWithTextByElement(fullName, plInfoFormPage.fullNameInput);
        enterInputWithTextByElement(phoneNumber, plInfoFormPage.phoneInput);
        if (isMobile()) scrollElementToBelowNavbarHeader(plInfoFormPage.emailInput);
        enterInputWithTextByElement(emailAddress, plInfoFormPage.emailInput);
    }

    @When("Select {string} as Nationality on Loan Information form")
    public void selectAsNationalityOnLoanInformationForm(String nationality) throws PendingException {
        if (nationality.equalsIgnoreCase("malaysian"))
            clickElement(plInfoFormPage.nationalityMalayRadio);
        else
            clickElement(plInfoFormPage.nationalityExpatRadio);
    }

    @When("Select {string} as State of Residence on Loan Information form")
    public void selectAsStateOfResidenceOnLoanInformationForm(String residence) throws PendingException {
        selectDropdownWithValueByElement(residence, plInfoFormPage.residenceOption);
    }

    @When("Select {string} for Monthly Base Salary")
    public void selectForMonthlyBaseSalary(String salaryOption) throws PendingException {
        enterInputWithTextByElement(salaryOption, plInfoFormPage.rangeIncomeInput);
    }

    @When("Select {string} for long have you been working")
    public void selectForLongHaveYouBeenWorking(String workingOption) {
        // <<append>> /preceding-sibling::input to get input
        clickElementByLocator(By.xpath("//label[contains(.,'How long have you been working?')]/following-sibling::*/descendant::label[.='" + workingOption + "']"));
    }

    @When("Select BM {string} for long have you been working")
    public void selectBmForLongHaveYouBeenWorking(String workingOption) {
        // <<append>> /preceding-sibling::input to get input
        clickElementByLocator(By.xpath("//label[contains(.,'Pengalaman bekerja?')]/following-sibling::*/descendant::label[.='" + workingOption + "']"));
    }

    @When("Select {string} for Employment Type as PL Info")
    public void selectForEmploymentType(String employmentType) throws PendingException {
        selectDropdownWithValueByLocator(employmentType, By.xpath("//select[@name='employment_type']"));
    }

    @When("Select {string} for do you have an existing Credit Card or Loan")
    public void selectForDoYouHaveAnExistingCreditCardOrLoan(String answer) throws PendingException {
        clickElementByLocator(By.xpath("//label[contains(.,'Do you have an existing Credit Card or Loan?')]/following-sibling::*/descendant::label[.='" + answer + "']"));
    }

    @When("Select BM {string} for do you have an existing Credit Card or Loan")
    public void selectBmForDoYouHaveAnExistingCreditCardOrLoan(String answer) throws PendingException {
        clickElementByLocator(By.xpath("//label[contains(.,'Adakah anda mempunyai Kad Kredit atau Pinjaman?')]/following-sibling::*/descendant::label[.='" + answer + "']"));
    }

    @When("Select {string} for Any overdue payment in the past 12 months")
    public void selectForAnyOverduePaymentInThePastMonths(String answer) throws PendingException {
        clickElementByLocator(By.xpath("//label[contains(.,'Any overdue payment in the past 12 months?')]/following-sibling::*/descendant::label[.='" + answer + "']"));
    }

    @When("Select BM {string} for Any overdue payment in the past 12 months")
    public void selectBmForAnyOverduePaymentInThePastMonths(String answer) throws PendingException {
        clickElementByLocator(By.xpath("//label[contains(.,'Apa-apa bayaran tertunggak dalam tempoh 12 bulan yang lalu?')]/following-sibling::*/descendant::label[.='" + answer + "']"));
    }

    @When("Click on PL Submit button")
    public void clickOnPLSubmitButton() {
        clickElementByLocator(By.cssSelector(".submit-text"));
    }

    @Then("Verify Thank you Page PL")
    public void verifyThankYouPage() {
        verifyPageUrl(URLSlugs.PL_SUCCESS, SeleniumUtil.VerifyMethod.SOFT);
    }

    @Then("Verify Thank you Page Redirect")
    public void verifyThankYouPagePLRedirect() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        getDriver().switchTo().window(tabHandles.get(1));
        System.out.println(getProductRedirectUrl());
        waitUntilFinishRedirectToURLContains(getProductRedirectUrl());
        assertTrue(getDriver().getCurrentUrl().contains(getProductRedirectUrl()));
//        verifyPageUrl(URLSlugs.PARTNER_PRODUCT_REDIRECT, SeleniumUtil.VerifyMethod.SOFT);
        getDriver().close();
        getDriver().switchTo().window(tabHandles.get(0));
    }

    @And("Verify PL Pop-Up Income Validation Form")
    public void verifyPLPopUpIncomeValidationForm() throws PendingException {
        waitUntilAttributeElementContains(plInfoFormPage.popupMonthlyChecking, "style", "block");
        assertTrue(plInfoFormPage.popupMonthlyChecking.isDisplayed());
    }

    @And("Verify PL Click Button {string}")
    public void verifyPLClickButton(String arg0) throws PendingException {
        assertTrue(plInfoFormPage.recommendMeCreditCards.isDisplayed());
    }

    @And("Verify URL Button {string}  is going to PL Result Page")
    public void verifyURLButtonIsGoingToPLResultPage(String arg0) throws PendingException {
        assertTrue(plInfoFormPage.recommendMeCreditCards.getAttribute("href").contains(URLSlugs.PL_RESULT));
    }

    @And("Click PL Button {string}")
    public void clickPLButton(String arg0) throws PendingException {
        clickElement(plInfoFormPage.updateMyMonthlyIncome);
        waitUntilElementGone(plInfoFormPage.popupMonthlyChecking);
    }
}
