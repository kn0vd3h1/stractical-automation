package pageobjects.my;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;
import utils.SeleniumUtil;
import utils.StringUtil;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;
import static org.testng.Assert.assertNotEquals;

@Slf4j
@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class PartnerPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//div[@id='pills-all']//h1[contains(.,'Personal Loan Providers')]")
    public WebElement plProviderLabel;

    @FindBy(how = How.XPATH, using = "//div[@id='personal-loan-provider-all']")
    public WebElement plProviderList;

    @FindBy(how = How.XPATH, using = "//div[@class='credit-card-provider right-content credit-card-list-by-provider']")
    public WebElement ccProductList;

    @FindBy(how = How.XPATH, using = "//div[@id='personal-loan-provider-all']/div")
    public List<WebElement> plProviderListItems;

    @FindBy(how = How.XPATH, using = "//div[@class='credit-card-provider right-content credit-card-list-by-provider']/div")
    public List<WebElement> ccProductListItems;

    @FindBy(how = How.XPATH, using = "//div[@class='list-data-loan']")
    public WebElement plProductList;

    @FindBy(how = How.XPATH, using = "//div[@class='list-data-loan']/div")
    public List<WebElement> plProductListItems;

    @FindBy(how = How.XPATH, using = "//div[@class='col-sm-2 col-xs-2 nav-no-padd provider-nav-right']//a[.='BM']")
    public WebElement plProductBmTabDesktop;

    @FindBy(how = How.XPATH, using = "//div[@class='col-sm-4 col-xs-4 nav-no-padd nav-margin-bm']//a[.='BM']")
    public WebElement plProductBmTabMobile;

    @FindBy(how = How.XPATH, using = "//a[.='EN']")
    public WebElement plProductEnTabDesktop;

    @FindBy(how = How.XPATH, using = "//a[.='EN']")
    public WebElement plProductEnTabMobile;

    @Autowired
    private SeleniumUtil seleniumUtil;

    public PartnerPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getAnyPLProvider() {
        seleniumUtil.waitUntilChildElementVisible(plProviderList, By.tagName("div"));
        assertNotEquals(0, plProviderListItems.size());
        return plProviderListItems.get(0);
    }

    public WebElement plProductBmTab() {
        return (isDesktop()) ? plProductBmTabDesktop : plProductBmTabMobile;
    }

    public WebElement plProductEnTab() {
        return (isDesktop()) ? plProductEnTabDesktop : plProductEnTabMobile;
    }

    public WebElement getCCProductWithThisName(String productName) {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(ccProductList, By.tagName("div")));
        //verify is there any data to select
        assertNotEquals(0, ccProductListItems.size());

        String itemXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm']/a" :
                ".//div[@class='visible-xs visible-sm']//a";

        StringBuilder compactContainsString = new StringBuilder(itemXpath);
        compactContainsString
                .append("[")
                .append(StringUtil.parseTextIntoMultipleContains(productName, true))
                .append("]");
        log.info("final xpath {} ", compactContainsString.toString());

        return ccProductList.findElement(By.xpath(compactContainsString.toString() + "/ancestor::div[contains(@class, 'data-box panel panel-default')]"));
    }

    public WebElement getCCApplyBtnOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/a[contains(.,'Apply Now')]" :
                ".//div[@class='col-sm-9 best-content']//a[contains(.,'Apply Now')]"));
    }

    public WebElement getCCTitleOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[contains(@class, 'panel-heading')]//div[@class = 'hidden-xs hidden-sm']//b/parent::a" :
                ".//h4[@class='media-heading']//a"));
    }

    public WebElement getCCImageOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='panel-body']//a/img/parent::a" :
                ".//div[contains(@class,'panel-heading theBox')]//a/img/parent::a"));
    }

    public WebElement getPLProductWithThisName(String productName) {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(plProductList, By.tagName("div")));
        //verify is there any data to select
        assertNotEquals(0, plProductListItems.size());

        String itemXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm']/b" :
                ".//h2[@class='media-heading']//b";

        StringBuilder compactContainsString = new StringBuilder(itemXpath);
        compactContainsString
                .append("[")
                .append(StringUtil.parseTextIntoMultipleContains(productName, true))
                .append("]");
        log.info("final xpath {} ", compactContainsString.toString());

        return plProductList.findElement(By.xpath(compactContainsString.toString() + "/ancestor::div[contains(@class, 'data-box panel panel-default')]"));
    }

    public WebElement getPLApplyBtnOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//button[contains(@class, 'btn-apply-loan')]" :
                ".//button[contains(@class, 'btn-apply-loan') and contains(@class, 'btn-apply btn-lg')]"));
    }

    public WebElement getPLTitleOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class = 'hidden-xs hidden-sm']//b/a" :
                ".//h2[@class='media-heading']//a"));
    }

    public WebElement getPLImageOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm text-center']/a[@class = 'product_pl_link']/img/parent::a" :
                ".//div[@class='col-xs-4 sponsored-logo-gap']//a[@class = 'product_pl_link']/img/parent::a"));
    }
}
