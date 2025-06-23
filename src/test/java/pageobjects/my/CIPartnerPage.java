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
public class CIPartnerPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//section[contains(@class,'credit-card')]/div[@id='personal-info']")
    public WebElement piFormContainer;

    @FindBy(how = How.XPATH, using = "//div[@class='carddiv']/img")
    private WebElement logoImg;
    @FindBy(how = How.XPATH, using = "//div[contains(@class,'mobile-product-img')]/img")
    private WebElement logoImgMobile;

    @FindBy(how = How.XPATH, using = "//input[@id='full-name-input']")
    public WebElement fullNameInput;

    @FindBy(how = How.XPATH, using = "//input[@id='phone-input']")
    public WebElement phoneNumberInput;

    @FindBy(how = How.XPATH, using = "//input[@id='email-input']")
    public WebElement emailInput;

    @FindBy(how = How.XPATH, using = "//input[@id='zipcode-input']")
    public WebElement zipcodeInput;

    @FindBy(how = How.XPATH, using = "//input[@id='ci_roadtax_yes']/parent::li")
    public WebElement roadTaxYesInput;

    @FindBy(how = How.XPATH, using = "//input[@id='ci_roadtax_no']/parent::li")
    public WebElement roadTaxNoInput;

    @FindBy(how = How.XPATH, using = "//input[@class='checkmark-checkbox subscription-checkbox']")
    public WebElement subscribeCb;

    @FindBy(how = How.XPATH, using = "//button[@class='btn form-btn-lg btn-redirect form-item-center btn-show-result']")
    public WebElement submitBtn;

    public CIPartnerPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getLogoImg() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                logoImg : logoImgMobile;
    }
}
