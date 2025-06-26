package pageobjects.ph;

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
public class CCResultPage extends AbstractPageFactory {

    @FindBy(how = How.ID, using = "list-data")
    public WebElement listContainer;

    @FindBy(how = How.XPATH, using = "//div[@id='list-data']/child::*")
    public List<WebElement> listItems;

    @FindBy(how = How.XPATH, using = "//i[@class='fa fa-filter']")
    public WebElement mobileFilterIcon;

    @FindBy(how = How.XPATH, using = "//div[@id='filter']//div[@class='modal-body']")
    public WebElement mobileFilterView;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-warning btn-main btn-lg detail_filter_btn']")
    public WebElement mobileFilterViewFilterBtn;

    @FindBy(how = How.ID, using = "apply_no_result")
    public WebElement applyNoResultBtn;

    @FindBy(how = How.XPATH, using = "//span[.='COMPARE AGAIN']")
    public WebElement compareAgainBtn;

    @FindBy(how = How.XPATH, using = "//select[@class='form-control cc_change change_minimum_annual_income']")
    private WebElement selectAnnualIncomeFilterResult;

    @FindBy(how = How.XPATH, using = "//select[@class='form-control change_minimum_annual_income_mobile']")
    private WebElement selectAnnualIncomeFilterResultMobile;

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

    public void waitItemBeingLoaded() {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(listContainer, By.tagName("div")));
    }
    public void filterItemByName(String bankName) {
        WebElement firstItem = getDataFromListItem(0);
        if (isDesktop()) {
            String productFilterViewXpath = "//div[@class='form-group cc_change credit_card_filter_provider']";
            seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.xpath(productFilterViewXpath), By.tagName("div")));

            String productFilterXpath = productFilterViewXpath + "//div[contains(., '" + bankName + "')]";
            seleniumUtil.clickElementByLocatorUsingScript(By.xpath(productFilterXpath+"//span"));
            seleniumUtil.waitFor(ExpectedConditions.elementSelectionStateToBe(By.xpath(productFilterXpath + "//input"), true));
        } else {
            seleniumUtil.clickElement(mobileFilterIcon);
            seleniumUtil.waitUntilElementVisible(mobileFilterView);

            String checkboxXpath = "//div[@id='filter']//label[contains(.,'" + bankName + "')]";
            seleniumUtil.scrollIntoElement(seleniumUtil.getElement(By.xpath(checkboxXpath)));
            seleniumUtil.checkCheckBoxElement(By.xpath(checkboxXpath), true);

            seleniumUtil.scrollIntoElement(mobileFilterViewFilterBtn);
            seleniumUtil.clickElement(mobileFilterViewFilterBtn);
            seleniumUtil.waitUntilElementGone(mobileFilterView);
        }
        seleniumUtil.waitFor(ExpectedConditions.stalenessOf(firstItem));
        waitItemBeingLoaded();
    }

    public WebElement getApplyBtnOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/a[contains(.,'Apply Now')]" :
                ".//div[@class='col-sm-9 best-content']//a[contains(.,'Apply Now')]"));
    }

    public WebElement getTitleOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[contains(@class, 'panel-heading')]//div[@class = 'hidden-xs hidden-sm']//b" :
                ".//h4[@class='media-heading']"));
    }

    public WebElement getImageOfThisItem(WebElement dataItem) {
        return dataItem.findElement(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/a" :
                ".//div[@class='panel-heading']//img/parent::a"));
    }

    public void applyOnThisItem(WebElement itemToApply) {
        seleniumUtil.clickElement(getApplyBtnOfThisItem(itemToApply));
    }

    public WebElement getProductWithThisName(String productName) {
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(listContainer, By.tagName("div")));
        //verify is there any data to select
        assertNotEquals(0, listItems.size());

        String itemXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='hidden-xs hidden-sm']/b" :
                ".//div[@class='visible-xs visible-sm']//b";

        StringBuilder compactContainsString = new StringBuilder(itemXpath);
        compactContainsString
                .append("[")
                .append(StringUtil.parseTextIntoMultipleContains(productName, true))
                .append("]");
        log.info("final xpath {} ", compactContainsString.toString());

        return listContainer.findElement(By.xpath(compactContainsString.toString() + "/ancestor::div[contains(@class, 'data-box panel panel-default')]"));
    }

    public WebElement getCategoryResult(String category) {
        return seleniumUtil.getElement(By.xpath((isMobile()) ? "//div[@class='archive-content']//a[contains(.,'" + category + "')]" : "//div[@class='archive-box' and contains(.,'" + category + "')]"));
    }

    public WebElement getFilterAnnualIncome() {
        return isDesktop() ? selectAnnualIncomeFilterResult : selectAnnualIncomeFilterResultMobile;
    }
}
