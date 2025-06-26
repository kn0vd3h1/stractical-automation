package pageobjects.my;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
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
import static org.testng.Assert.assertNotNull;

@Slf4j
@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CCResultPage extends AbstractPageFactory {

    @FindBy(how = How.ID, using = "list-data")
    public WebElement listContainer;

    @FindBy(how = How.XPATH, using = "//div[@id='list-data']/child::*")
    public List<WebElement> listItems;

    @FindBy(how = How.XPATH, using = "//i[@class='fa fa-filter']")
    public WebElement mobileFilterIcon;

    @FindBy(how = How.XPATH, using = "//div[@id='filter']//div[@class='modal-body']")
    public WebElement mobileFilterView;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-warning btn-main btn-lg']")
    public WebElement mobileFilterViewFilterBtn;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'header-cc-results-promo-banner')]")
    public WebElement ctosImageBtnOnHeader;
    @FindBy(how = How.XPATH, using = "//div[@id='list-data']/div[1]/a/img")
    public WebElement ctosImageBtnOn1stItemList;

    @FindBy(how = How.XPATH, using = "//div[@id='list-data']/div[5]/a/img")
    public WebElement ctosImageBtnOn4thItemList;

    @FindBy(how = How.XPATH, using = "//div[@id='score-result-main']")
    public WebElement ctosScoreResultMain;

    @FindBy(how = How.XPATH, using = "//div[@class='results-inner-container flex align-center justify-center']")
    public WebElement ctosBoxContainerScore;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'header-cc-results-promo-banner')]")
    public WebElement ctosHeaderBanner;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'cc-results-promo-banner-text-container')]")
    public WebElement ctosHeaderBannerText;

    @FindBy(how = How.XPATH, using = "//img[contains(@class,'score-image')]")
    public WebElement ctosScoreImage;

    @FindBy(how = How.XPATH, using = "//div[@class='skeleton-loader']")
    public WebElement ccSkeletonLoader;

    @FindBy(how = How.XPATH, using = "//div[@class='affiliate-banner hidden-xs']/img[1]")
    public WebElement ccAffiliateLogo;
    @FindBy(how = How.XPATH, using = "//div[@class='breadcrumb-header hidden-md hidden-lg hidden-xl visible-xs']//div[@class='row visible-xs']/img[1]")
    public WebElement ccAffiliateLogoMobile;

    @Autowired
    private SeleniumUtil seleniumUtil;

    public CCResultPage(GlobalManager globalManager) {
        super(globalManager);
    }

    private WebElement getDataFromListItem(int index) {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(listContainer, By.tagName("div")));
        //verify is there any data to select
        assertNotEquals(0, listItems.size());
        return listItems.get(index);
    }

    public void waitForProduct() {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(listContainer, By.tagName("div")));
    }

    public WebElement getApplyBtnOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/a[contains(.,'Apply Now')]" :
                ".//div[@class='col-sm-9 best-content']//a[contains(.,'Apply Now')]"));
    }

    public WebElement getTitleOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[contains(@class, 'panel-heading')]//div[@class = 'hidden-xs hidden-sm']/a" :
                ".//h4[@class='media-heading']//a"));
    }

    public WebElement getImageOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='panel-body']//a/img/parent::a" :
                ".//div[contains(@class,'panel-heading theBox')]//a/img/parent::a"));
    }

    public void applyOnThisItem(WebElement itemToApply) {
        seleniumUtil.clickElement(getApplyBtnOfThisItem(itemToApply));
    }

    public WebElement getAnyProduct() {
        return getDataFromListItem(0);
    }

    public WebElement getAnyProductName() {
        return getTitleOfThisItem(getAnyProduct());
    }

    public WebElement getProductWithThisName(String productName) {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(listContainer, By.tagName("div")));
        //verify is there any data to select
        assertNotEquals(0, listItems.size());

        String itemXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm']/a" :
                ".//div[@class='visible-xs visible-sm']//a";

        StringBuilder compactContainsString = new StringBuilder(itemXpath);
        compactContainsString
                .append("[")
                .append(StringUtil.parseTextIntoMultipleContains(productName, true))
                .append("]");
        log.info("final xpath {} ", compactContainsString.toString());

        return listContainer.findElement(By.xpath(compactContainsString.toString() + "/ancestor::div[contains(@class, 'data-box panel panel-default')]"));
    }

    public String applyOnAnyProduct() {
        String dataProductId = getApplyBtnOfThisItem(getAnyProduct()).getAttribute("data-productid");
        assertNotNull(dataProductId);
        applyOnThisItem(getAnyProduct());

        seleniumUtil.waitUntilFinishRedirectToURL(globalManager.baseUrl+ URLSlugs.CC_FUNNEL_PARTNER+dataProductId);

        return dataProductId;
    }

    public WebElement getCcAffilateLogo() {
        return isDesktop() ? ccAffiliateLogo : ccAffiliateLogoMobile;
    }
}
