package pageobjects.my;

import globalmanagers.GlobalManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CCSubmitFormPage extends AbstractPageFactory {
    @FindBy(how = How.XPATH, using = "//section[@class='credit-card form-page-background']/div[@id='personal-info']")
    public WebElement personalInfofFormView;

    @FindBy(how = How.XPATH, using = "//div[@id='other-info']")
    public WebElement otherInfoFormView;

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

    @FindBy(how = How.XPATH, using = "//input[@id='passport-input']")
    public WebElement passportInput;

    @FindBy(how = How.XPATH, using = "//input[@id='passport-input-ex']")
    public WebElement passportInputEx;

    @FindBy(how = How.XPATH, using = "//select[@id='employment_status_info']")
    public WebElement employmentOption;

    @FindBy(how = How.XPATH, using = "//label[.='Preferred Gift']")
    public WebElement prefferedGiftLabel;

    @FindBy(how = How.XPATH, using = "//ul[@class='col-xs-12 no-pad-left select-gift flex-col']//input[@name = 'selected_gift']/parent::li")
    public List<WebElement> prefferedGiftOptions;

    @FindBy(how = How.XPATH, using = "//div[@id='gift-option-container']")
    public WebElement giftOptionView;

    @FindBy(how = How.XPATH, using = "//div[@class='personal-info-cc general-info-wrap']/a[contains(.,'Next')]")
    public WebElement personalInfoNextBtn;

    @FindBy(how = How.XPATH, using = "//input[@id='product_name']/following-sibling::li[contains(.,'Yes')]")
    public WebElement creditMoreThan12MonthYesBtn;

    @FindBy(how = How.XPATH, using = "//input[@id='product_name']/following-sibling::li[contains(.,'No')]")
    public WebElement creditMoreThan12MonthNoBtn;

    @FindBy(how = How.XPATH, using = "//input[@id='range-income']")
    public WebElement incomeInput;

    @FindBy(how = How.XPATH, using = "//button[@class='btn form-btn-lg btn-redirect form-item-center btn-show-result']")
    public WebElement submitBtn;

    @FindBy(how = How.XPATH, using = "//div[@id='PopupMonthlyChecking']")
    public WebElement popupMonthlyChecking;

    @FindBy(how = How.XPATH, using = "//a[.='Update my monthly income']")
    public WebElement updateMyMonthlyIncome;

    @FindBy(how = How.XPATH, using = "//a[.='Return to credit card selection screen']")
    public WebElement recommendMeCreditCards;

    //popup notes after click apply now button
    @FindBy(how = How.XPATH, using = "//div[@id='PopupNotesCCChecking']")
    public WebElement popupNotesChecking;

    @FindBy(how = How.XPATH, using = "//div[@class='PopupNotesCCOverlay']")
    public WebElement popupNotesOverlay;

    @FindBy(how = How.XPATH, using = "//div[@id='PopupNotesCCChecking']//a[.='Back']")
    public WebElement popupNotesBtnBack;

    @FindBy(how = How.XPATH, using = "//div[@id='PopupNotesCCChecking']//a[.='Continue']")
    public WebElement popupNotesBtnContinue;

    public CCSubmitFormPage(GlobalManager globalManager) {
        super(globalManager);
    }
}
