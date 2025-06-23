package pageobjects.ph;

import globalmanagers.GlobalManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;
import utils.SeleniumUtil;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CIPartnerPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//div/a[contains(@class, 'btn-apply-ci')]")
    public WebElement getQuoteBtn;

    @FindBy(how = How.XPATH, using = "//div[@id='product-apply']//div[@class='modal-content']")
    public WebElement applyPopup;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'collapsible-nav')]")
    public WebElement stickyNavBar;

    @FindBy(how = How.XPATH, using = "//section[@id='product_summary']//span[@class='accord-title']")
    public WebElement accordTitle;

    @FindBy(how = How.XPATH, using = "//li[@id='pl-apply-btn-collapsed']/a")
    public WebElement stickyNavBarGetQuoteBtn;

    @FindBy(how = How.XPATH, using = "//section[@class='margin-top-4 feature_text']/div")
    public WebElement featureTextView;

    @FindBy(how = How.XPATH, using = "//a[@id='ppage-compare-btn']")
    public WebElement featureCompareNowBtn;

    @FindBy(how = How.XPATH, using = "//section[contains(@class,'user_mail')]")
    public WebElement stayWithUsView;

    @FindBy(how = How.XPATH, using = "//input[@id='email-input']")
    public WebElement emailInputView;

    @FindBy(how = How.XPATH, using = "//button[@id='product-page-subscribe']")
    public WebElement subscribeOkBtn;

    @FindBy(how = How.XPATH, using = "//span[@id='marketing-client-form-desc']")
    public WebElement subscriptionTextview;

    @FindBy(how = How.XPATH, using = "//section[contains(@class,'related_products')]")
    public WebElement relatedProductView;

    @FindBy(how = How.XPATH, using = "//div[@class='owl-wrapper']")
    private WebElement relatedProductContainer;

    @Autowired
    private SeleniumUtil seleniumUtil;

    public CIPartnerPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getAnyRelatedProduct() {
        seleniumUtil.waitUntilChildElementVisible(relatedProductContainer, By.tagName("div"));
        return seleniumUtil.getDriver().findElements(By.xpath("//div[@class = 'owl-item']")).get(0);
    }
}
