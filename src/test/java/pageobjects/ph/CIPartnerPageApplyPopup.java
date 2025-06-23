package pageobjects.ph;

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
public class CIPartnerPageApplyPopup extends AbstractPageFactory {
    @FindBy(how = How.XPATH, using = "//select[@id='car-select']")
    public WebElement carBrandDropdown;

    @FindBy(how = How.XPATH, using = "//select[@id='car_type']")
    public WebElement carModelDropdown;

    @FindBy(how = How.XPATH, using = "//select[@id='car_year']")
    public WebElement carYearDropdown;

    @FindBy(how = How.XPATH, using = "//select[@id='trim_car']")
    public WebElement carVariantDropdown;

    @FindBy(how = How.XPATH, using = "//select[@id='private-type']")
    public WebElement carUsageDropdown;

    @FindBy(how = How.XPATH, using = "//button[@id='button-submit-page-ci']")
    public WebElement carDetailsNextBtn;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-product-apply-ci btn-main btn-lg' and @id = 'button-form-2']")
    public WebElement personalInfoNextBtn;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-product-apply-ci btn-main btn-lg btn-product-submit-ci']")
    public WebElement applyBtn;

    private final static String formCarouselXpath = "//div[@class='carousel-inner inner-product-apply']";

    @FindBy(how = How.XPATH, using = formCarouselXpath + "/div[contains(@class, 'item')][1]")
    public WebElement carDetailsForm;

    @FindBy(how = How.XPATH, using = formCarouselXpath + "/div[contains(@class, 'item')][2]")
    public WebElement piForm;

    @FindBy(how = How.XPATH, using = formCarouselXpath + "/div[contains(@class, 'item')][3]")
    public WebElement summaryForm;

    @FindBy(how = How.XPATH, using = formCarouselXpath + "/div[contains(@class, 'item')][4]")
    public WebElement thankyouForm;

    @FindBy(how = How.XPATH, using = "//input[@id='first-name-ci']")
    public WebElement firstNameInput;

    @FindBy(how = How.XPATH, using = "//input[@id='last-name-ci']")
    public WebElement lastNameInput;

    @FindBy(how = How.XPATH, using = "//input[@id='email-ci']")
    public WebElement emailInput;

    @FindBy(how = How.XPATH, using = "//input[@id='phone-ci']")
    public WebElement phoneInput;

    @FindBy(how = How.XPATH, using = "//input[@id='ci-checkbox-agree']/following-sibling::span")
    public WebElement tncCheckbox;

    @FindBy(how = How.XPATH, using = formCarouselXpath + "/div[contains(@class, 'item')][2]//input[@id='ci-checkbox-offers-ppage']/following-sibling::span")
    public WebElement offerCheckbox;

    public CIPartnerPageApplyPopup(GlobalManager globalManager) {
        super(globalManager);
    }

}
