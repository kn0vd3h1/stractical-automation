package pageobjects.my;

import globalmanagers.GlobalManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Slf4j
@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class FinancialHealthPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//div[@class='step-control-one']")
    public WebElement step1FormContainer;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'ctos-first-step')]")
    public WebElement step1FormView;

    @FindBy(how = How.XPATH, using = "//div[@class='step-control-two']")
    public WebElement step2FormContainer;

    @FindBy(how = How.XPATH, using = "//div[@class='ctos-second-step']/div")
    public WebElement step2FormView;

    @FindBy(how = How.XPATH, using = "//input[@id='full-name-input']")
    public WebElement fullNameInput;
    @FindBy(how = How.XPATH, using = "//div[@id='status-full-name-input']")
    public WebElement fullNameInputErrorText;

    @FindBy(how = How.XPATH, using = "//input[@id='email-input']")
    public WebElement emailInput;
    @FindBy(how = How.XPATH, using = "//div[@id='status-email-input']")
    public WebElement emailInputErrorText;

    @FindBy(how = How.XPATH, using = "//input[@id='passport-input']")
    public WebElement myKadNumberInput;
    @FindBy(how = How.XPATH, using = "//div[@id='status-passport']")
    public WebElement myKadNumberInputErrorText;

    @FindBy(how = How.XPATH, using = "//input[@id='phone-input']")
    public WebElement mobileNumberInput;
    @FindBy(how = How.XPATH, using = "//div[@id='status-phone-input']")
    public WebElement mobileNumberInputErrorText;

    @FindBy(how = How.XPATH, using = "//input[@id='range-income']")
    public WebElement incomeInput;
    @FindBy(how = How.XPATH, using = "//div[@id='status-range-income']")
    public WebElement incomeInputErrorText;

    @FindBy(how = How.XPATH, using = "//input[@name='agree-term-cond']")
    public WebElement tncAndPrivacyCheckbox;

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'form-btn-next')]")
    public WebElement nextBtnOfStep1;

    @FindBy(how = How.XPATH, using = "//button[@id='btn-go-back']")
    private WebElement backBtnOfStep2;
    @FindBy(how = How.XPATH, using = "//button[@id='btn-go-back-mobile-step-two']")
    private WebElement backBtnOfStep2Mobile;

    @FindBy(how = How.XPATH, using = "//input[@id='front-file-input']")
    public WebElement frontUploadInput;

    @FindBy(how = How.XPATH, using = "//label[@id='front-file-label']")
    public WebElement frontUploadLabel;

    @FindBy(how = How.XPATH, using = "//div[@class='upload-tips front-ic-message success-ic-upload']")
    public WebElement frontUploadSuccessLabel;

    @FindBy(how = How.XPATH, using = "//div[@class='upload-tips front-ic-message']/span")
    public WebElement frontUploadTipsHeader;

    @FindBy(how = How.XPATH, using = "//input[@id='back-file-input']")
    public WebElement backUploadInput;

    @FindBy(how = How.XPATH, using = "//label[@id='back-file-label']")
    public WebElement backUploadLabel;

    @FindBy(how = How.XPATH, using = "//div[@class='upload-tips back-ic-message success-ic-upload']")
    public WebElement backUploadSuccessLabel;

    @FindBy(how = How.XPATH, using = "//div[@class='upload-tips back-ic-message']/span")
    public WebElement backUploadTipsHeader;

    @FindBy(how = How.XPATH, using = "//button[@id='btn-submit']")
    private WebElement submitBtn;
    @FindBy(how = How.XPATH, using = "//button[@id='btn-next-mobile-step-three']")
    private WebElement submitBtnMobile;

    @FindBy(how = How.XPATH, using = "//ul[@class='step-header-desc']/li")
    public List<WebElement> step2HeaderDesc;

    @FindBy(how = How.XPATH, using = "//div[@class='progress-modal-content']")
    public WebElement progressView;

    @FindBy(how = How.ID, using = "ctos-loader-step-three")
    public WebElement progressViewNew;

    @FindBy(how = How.XPATH, using = "//div[@class='ctos-skeleton']")
    public WebElement ctosSkeleton;

    @FindBy(how = How.XPATH, using = "//div[@id='score-result-main']//div[@class='font-sz-20']")
    public WebElement ctosScore;

    public FinancialHealthPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getSubmitBtn() {
        return isDesktop() ? submitBtn : submitBtnMobile;
    }

    public WebElement getBackBtnOfStep2() {
        return isDesktop() ?  backBtnOfStep2 : backBtnOfStep2Mobile;
    }
}
