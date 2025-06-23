package pageobjects.my;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class BariatricPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//h1[@class='text-center title-first']")
    private WebElement sloganTitle;
    @FindBy(how = How.XPATH, using = "//h1[@class='text-center title-first-mobile']")
    private WebElement sloganTitleMobile;

    @FindBy(how = How.XPATH, using = "//input[@class='loan-amount-bariatric form-bg-bariatric form-control arrow-box-input arrow-box-input-z']")
    private WebElement borrowInput;
    @FindBy(how = How.XPATH, using = "//input[@class='loan-amount-bariatric-mobile form-bg-bariatric form-control arrow-box-input-mb arrow-box-input-z']")
    private WebElement borrowInputMobile;

    @FindBy(how = How.XPATH, using = "//select[@class='loan-tenure-bariatric form-bg-bariatric form-control']")
    private WebElement borrowDurationSelection;
    @FindBy(how = How.XPATH, using = "//select[@class='loan-tenure-bariatric-mb form-bg-bariatric form-control']")
    private WebElement borrowDurationSelectionMobile;

    @FindBy(how = How.XPATH, using = "//button[@class='form-step-1 btn btn-warning btn-main btn-lg set-border-radius5']")
    private WebElement submitBtnStep1;
    @FindBy(how = How.XPATH, using = "//button[@class='form-step-1 btn btn-warning btn-main btn-lg']")
    private WebElement submitBtnStep1Mobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']/div[@class='form-2']")
    private WebElement piFormPage2;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-mb']//div[@class='form-2']")
    private WebElement piFormPage2Mobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']/div[@class='form-3']")
    private WebElement piFormPage3;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-mb']//div[@class='form-3']")
    private WebElement piFormPage3Mobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']/div[@class='form-4']")
    private WebElement piFormPage4;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-mb']//div[@class='form-4']")
    private WebElement piFormPage4Mobile;

    @FindBy(how = How.XPATH, using = "//input[@class='full-name-bariatric form-bg-bariatric form-control']")
    private WebElement fullNameInput;
    @FindBy(how = How.XPATH, using = "//input[@class='full-name-bariatric-mobile form-bg-bariatric form-control']")
    private WebElement fullNameInputMobile;

    @FindBy(how = How.XPATH, using = "//input[@class='phone-bariatric form-bg-bariatric form-control']")
    private WebElement phoneInput;
    @FindBy(how = How.XPATH, using = "//input[@class='phone-bariatric-mobile form-bg-bariatric form-control']")
    private WebElement phoneInputMobile;

    @FindBy(how = How.XPATH, using = "//input[@class='email-bariatric form-bg-bariatric form-control']")
    private WebElement emailInput;
    @FindBy(how = How.XPATH, using = "//input[@class='email-bariatric-mobile form-bg-bariatric form-control']")
    private WebElement emailInputMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']//select[@class='state_of_staying form-bg-bariatric form-control']")
    private WebElement residenceOption;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-bio-mb']//select[@class='state_of_staying form-bg-bariatric form-control']")
    private WebElement residenceOptionMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']//button[@class='form-step-2 btn btn-warning btn-main btn-lg']")
    private WebElement nextBtnForm2;
    @FindBy(how = How.XPATH, using = "//div[@class='form-group-custom form-group flex half-button-container']//button[@class='form-step-2 btn btn-warning btn-main btn-lg']")
    private WebElement nextBtnForm2Mobile;

    @FindBy(how = How.XPATH, using = "//div[@class='hidden-xs header-desktop']//input[@id='range-income']")
    private WebElement baseSalaryOption;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-loan-mb']//input[@id='range-income']")
    private WebElement baseSalaryOptionMobile;

    @FindBy(how = How.XPATH, using = "//select[@class='employment-type form-bg-bariatric form-control']")
    private WebElement employmentTypeOption;
    @FindBy(how = How.XPATH, using = "//select[@class='employment-type-mobile form-bg-bariatric form-control']")
    private WebElement employmentTypeOptionMobile;

    @FindBy(how = How.XPATH, using = "//input[@id='rdExisCardY']/parent::li")
    private WebElement haveCardOrLoanYes;
    @FindBy(how = How.XPATH, using = "//input[@id='rdExisCardY_mob']/parent::li")
    private WebElement haveCardOrLoanYesMobile;

    @FindBy(how = How.XPATH, using = "//input[@id='rdExisCardN']/parent::li")
    private WebElement haveCardOrLoanNo;
    @FindBy(how = How.XPATH, using = "//input[@id='rdExisCardN_mob']/parent::li")
    private WebElement haveCardOrLoanNoMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='col-md-4 bg-header-left set-bg-header']//button[@class='form-step-3 btn btn-warning btn-main btn-lg']")
    private WebElement submitBtnStep3;
    @FindBy(how = How.XPATH, using = "//div[@class='col-md-12 form-modal-outer-loan-mb']//button[@class='form-step-3 btn btn-warning btn-main btn-lg']")
    private WebElement submitBtnStep3Mobile;

    public BariatricPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getSloganTitle() {
        return globalManager.display == DisplayType.DESKTOP ?
                sloganTitle : sloganTitleMobile;
    }

    public WebElement getBorrowInput() {
        return globalManager.display == DisplayType.DESKTOP ?
                borrowInput : borrowInputMobile;
    }

    public WebElement getBorrowDurationSelection() {
        return globalManager.display == DisplayType.DESKTOP ?
                borrowDurationSelection : borrowDurationSelectionMobile;
    }

    public WebElement getSubmitBtnStep1() {
        return globalManager.display == DisplayType.DESKTOP ?
                submitBtnStep1 : submitBtnStep1Mobile;
    }

    public WebElement getPiFormPage2View() {
        return globalManager.display == DisplayType.DESKTOP ?
                piFormPage2 : piFormPage2Mobile;
    }

    public WebElement getPiFormPage3View() {
        return globalManager.display == DisplayType.DESKTOP ?
                piFormPage3 : piFormPage3Mobile;
    }

    public WebElement getPiFormPage4View() {
        return globalManager.display == DisplayType.DESKTOP ?
                piFormPage4 : piFormPage4Mobile;
    }

    public WebElement getFullNameInput() {
        return globalManager.display == DisplayType.DESKTOP ?
                fullNameInput : fullNameInputMobile;
    }

    public WebElement getPhoneInput() {
        return globalManager.display == DisplayType.DESKTOP ?
                phoneInput : phoneInputMobile;
    }

    public WebElement getEmailInput() {
        return globalManager.display == DisplayType.DESKTOP ?
                emailInput : emailInputMobile;
    }

    public WebElement getResidenceOption() {
        return globalManager.display == DisplayType.DESKTOP ?
                residenceOption : residenceOptionMobile;
    }

    public WebElement getNextBtnForm2() {
        return globalManager.display == DisplayType.DESKTOP ?
                nextBtnForm2 : nextBtnForm2Mobile;
    }

    public WebElement getBaseSalaryOption() {
        return globalManager.display == DisplayType.DESKTOP ?
                baseSalaryOption : baseSalaryOptionMobile;
    }

    public WebElement getEmploymentTypeOption() {
        return globalManager.display == DisplayType.DESKTOP ?
                employmentTypeOption : employmentTypeOptionMobile;
    }

    public WebElement getHaveCardOrLoanYes() {
        return globalManager.display == DisplayType.DESKTOP ?
                haveCardOrLoanYes : haveCardOrLoanYesMobile;
    }

    public WebElement getHaveCardOrLoanNo() {
        return globalManager.display == DisplayType.DESKTOP ?
                haveCardOrLoanNo : haveCardOrLoanNoMobile;
    }

    public WebElement getSubmitBtnStep3() {
        return globalManager.display == DisplayType.DESKTOP ?
                submitBtnStep3 : submitBtnStep3Mobile;
    }
}
