package stepdefinitions.my;

import enums.DisplayType;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.BariatricPage;
import stepdefinitions.base.AbstractSteps;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertTrue;

@Slf4j
public class BariatricPageTest extends AbstractSteps {

    @Autowired
    private BariatricPage bariatricPage;

    @Given("Open Bariatric page")
    public void openBariatricPage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.BARIATRIC);
    }

    @When("Enter the Bariatric application form step 1: {string} on the question How much would you like to borrow and Select {string} on the question For how long")
    public void enterTheBariatricApplicationFormStepOnTheQuestionHowMuchWouldYouLikeToBorrowAndSelectOnTheQuestionForHowLong(String borrowAmount, String howLong) throws PendingException {
        if (globalManager.display == DisplayType.MOBILE) {
            clickElementByLocator(By.xpath("//a[@id='modal-form']"));
            waitUntilElementVisible(bariatricPage.getBorrowInput());
        }
        enterInputWithTextByElement(borrowAmount, bariatricPage.getBorrowInput());
        selectDropdownWithValueByElement(howLong, bariatricPage.getBorrowDurationSelection());
    }

    @When("Click on Proceed CTA")
    public void clickOnProceedCTA() throws PendingException {
        clickElement(bariatricPage.getSubmitBtnStep1());
        waitUntilElementVisible(bariatricPage.getPiFormPage2View());
    }

    @When("Enter the Bariatric application form Step 2: Full Name {string}, Phone Number {string},  Email {string}")
    public void enterTheBariatricApplicationFormStepFullNamePhoneNumberEmail(String fullName, String phoneNum, String emailAddress) throws PendingException {
        assertTrue(bariatricPage.getPiFormPage2View().isDisplayed());
        enterInputWithTextByElement(fullName, bariatricPage.getFullNameInput());
        enterInputWithTextByElement(phoneNum, bariatricPage.getPhoneInput());
        enterInputWithTextByElement(emailAddress, bariatricPage.getEmailInput());
    }

    @When("Click {string} on Nationality")
    public void clickOnNationality(String nationaity) throws PendingException {
        String locator = globalManager.display == DisplayType.DESKTOP ?
                "//div[@class='col-md-4 bg-header-left set-bg-header']//li[contains(.,'" + nationaity + "')]" :
                "//div[@class='row form-input-fixed-height']//li[contains(.,'" + nationaity + "')]";
        clickElementByLocator(By.xpath(locator));
    }

    @When("Select {string} on State of residence")
    public void selectOnStateOfResidence(String stateResidence) throws PendingException {
        selectDropdownWithValueByElement(stateResidence, bariatricPage.getResidenceOption());
    }

    @When("Click on Next CTA to be redirected to step 3")
    public void clickOnNextCTAToBeRedirectedToStep3() throws PendingException {
        clickElement(bariatricPage.getNextBtnForm2());
        waitUntilElementVisible(bariatricPage.getPiFormPage3View());
    }

    @When("Enter {string} on Monthly base salary")
    public void selectOnMonthlyBaseSalary(String salaryOption) throws PendingException {
        assertTrue(bariatricPage.getPiFormPage3View().isDisplayed());
        enterInputWithTextByElement(salaryOption, bariatricPage.getBaseSalaryOption());
    }

    @When("Click {string} on the question How long have you been working")
    public void clickOnTheQuestionHowLongHaveYouBeenWorking(String workingExperience) throws PendingException {
        String locator = globalManager.display == DisplayType.DESKTOP ?
                "//div[@class='col-md-4 bg-header-left set-bg-header']//li[contains(.,'" + workingExperience + "')]" :
                "//div[@class='boxed']//li[contains(.,'" + workingExperience + "')]";
        clickElementByLocator(By.xpath(locator));
    }

    @When("Select {string} on the question Employment type")
    public void selectOnTheQuestionEmploymentType(String employmentType) throws PendingException {
        selectDropdownWithValueByElement(employmentType, bariatricPage.getEmploymentTypeOption());
    }

    @When("Click {string} on the question Do you have an existing Credit Card or Loan")
    public void clickOnTheQuestionDoYouHaveAnExistingCreditCardOrLoan(String haveCard) throws PendingException {
        if (haveCard.equalsIgnoreCase("yes"))
            clickElement(bariatricPage.getHaveCardOrLoanYes());
        else
            clickElement(bariatricPage.getHaveCardOrLoanNo());
    }

    @When("Click {string} on the question Any overdue payment in the past 12 months")
    public void clickOnTheQuestionAnyOverduePaymentInThePastMonths(String overduePayment) throws PendingException {
        String locator = globalManager.display == DisplayType.DESKTOP ?
                "//div[@class='col-md-4 bg-header-left set-bg-header']//li[contains(.,'" + overduePayment + "')]" :
                "//div[@class='col-md-12 form-modal-outer-loan-mb']//li[contains(.,'" + overduePayment + "')]";
        clickElementByLocator(By.xpath(locator));
    }

    @When("Click Submit CTA on Bariatric form on last step")
    public void clickSubmitCTAOnBariatricFormOnLastStep() throws PendingException {
        scrollElementToMiddle(bariatricPage.getSubmitBtnStep3());
        clickElement(bariatricPage.getSubmitBtnStep3());
        waitUntilElementVisible(bariatricPage.getPiFormPage4View());
    }

    @Then("Verify the Bariatric page is displayed with title {string}")
    public void verifyTheBariatricPageIsDisplayedWithTitle(String title) throws PendingException {
        waitUntilElementVisible(bariatricPage.getSloganTitle());
        assertTrue(bariatricPage.getSloganTitle().isDisplayed());
        assertTrue(bariatricPage.getSloganTitle().getText().equalsIgnoreCase(title));
    }

    @Then("Verify the Thank you Message is displayed")
    public void verifyTheThankYouMessageIsDisplayed() throws PendingException {
        if (getDriver().getWindowHandles().size() > 1) {
            List<String> windowHandles = new ArrayList<>(getDriver().getWindowHandles());
            getDriver().switchTo().window(windowHandles.get(0));
        }
        assertTrue(bariatricPage.getPiFormPage4View().isDisplayed());
        By thankYouLabelLocator = By.xpath(".//label[@class='response-bariatric']");
        assertTrue(bariatricPage.getPiFormPage4View().findElement(thankYouLabelLocator).isDisplayed());
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {
            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver driver) {
                return bariatricPage.getPiFormPage4View().findElement(thankYouLabelLocator).getText().trim().equalsIgnoreCase("thank you");
            }
        });
        assertTrue(bariatricPage.getPiFormPage4View().findElement(thankYouLabelLocator).getText().trim().equalsIgnoreCase("thank you"));
    }

}
