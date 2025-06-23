package pageobjects.my;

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
public class PLInfoFormPage extends AbstractPageFactory {
    @FindBy(how = How.XPATH, using = "//div[@class='overflow-hidden form-container']")
    public WebElement formContainer;

    @FindBy(how = How.XPATH, using = "//form[@class='flex section-form-content']")
    public WebElement formContent;

    @FindBy(how = How.XPATH, using = "//span[@class='form-application-step']")
    public WebElement formStepLabel;

    @FindBy(how = How.XPATH, using = "//input[@id='full-name-input']")
    public WebElement fullNameInput;

    @FindBy(how = How.XPATH, using = "//input[@id='phone-input']")
    public WebElement phoneInput;

    @FindBy(how = How.XPATH, using = "//input[@id='email-input']")
    public WebElement emailInput;

    @FindBy(how = How.XPATH, using = "//input[@id='cc_nationality_my']/parent::li")
    public WebElement nationalityMalayRadio;

    @FindBy(how = How.XPATH, using = "//input[@id='cc_nationality_ex']/parent::li")
    public WebElement nationalityExpatRadio;

    @FindBy(how = How.XPATH, using = "//select[@id='state_of_staying']")
    public WebElement residenceOption;

    @FindBy(how = How.XPATH, using = "//input[@id='stractical-date-validate']")
    public WebElement dateOfBirthInput;

    @FindBy(how = How.XPATH, using = "//input[@id='passport-input']")
    public WebElement icNumberInput;

    // PL Pop-Up Income Validation
    @FindBy(how = How.XPATH, using = "//div[@class='PopupMonthlyCheckingOverlayPL']")
    public WebElement popupMonthlyChecking;

    @FindBy(how = How.XPATH, using = "//a[.='Return to personal loan selection screen']")
    public WebElement recommendMeCreditCards;

    @FindBy(how = How.XPATH, using = "//a[.='Update my monthly income']")
    public WebElement updateMyMonthlyIncome;

    @FindBy(how = How.XPATH, using = "//input[@id='range-income']")
    public WebElement rangeIncomeInput;




    public PLInfoFormPage(GlobalManager globalManager) {
        super(globalManager);
    }
}
