package stepdefinitions.th;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.th.THHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.List;

import static org.testng.Assert.*;

@Slf4j
public class CCSubmitSteps extends AbstractSteps {
    private String bankSiteRedirectUrl;
    THHomePage homePage;

    @Autowired
    public CCSubmitSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.homePage = loadPageComponent(THHomePage.class);
    }

    @And("Verify the Credit Card Page appears")
    public void verifyTheCreditCardPageAppears() throws PendingException {
        verifyPageUrl(URLSlugs.CC, SeleniumUtil.VerifyMethod.IGNORETRAILING);
    }

    @And("click Apply Now on any data in the given list")
    public void clickApplyNowOnAnyDataInTheGivenList() throws PendingException {
        WebElement firstDataList = checkAndGetDataListWithIndex(
                "//div[@id='list-data']/child::*", 0);
        By applyBtnLocator = By.xpath(globalManager.display == DisplayType.DESKTOP ?
                "child::div[@class='panel-body']/descendant::a[contains(@class,'btn-apply')]" :
                "child::div[@class='panel-body']/descendant::a[contains(@class,'apply-now')]");

        WebElement applyBtn = firstDataList.findElement(applyBtnLocator);
        setProductRedirectUrl(applyBtn.getAttribute("data-url"));
        log.info("redirect URL: " + getProductRedirectUrl());
        clickElementUsingScript(applyBtn);
    }

    @Then("verify redirect site")
    public void verifyRedirectSite() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        swithToWindow(1);
        log.info("redirect URL: " + getProductRedirectUrl());
        log.info("redirect URL actual: " + getDriver().getCurrentUrl());

        swithToWindow(0);
        verifyPageUrl(URLSlugs.CC_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.imagePLSuccessApp);
        assertTrue(homePage.imageCCSuccessPageCard.isDisplayed());
    }

    private WebElement checkAndGetDataListWithIndex(String cardListXpath, int index) {
        waitUntilElementVisible(By.xpath(cardListXpath));
        List<WebElement> creditCardDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on
        assertNotEquals(0, creditCardDataList.size());
        assertTrue(creditCardDataList.size() > index);
        return creditCardDataList.get(index);
    }

    @And("Click on CC CTA Promotions section")
    public void clickOnCCCTAPromotionsSection() throws PendingException {
//        clickElementUsingScript(getDriver().findElement(By.xpath("//a[.='โปรโมชั่นบัตรเครดิต']")));
        navigateInto(getBaseUrl() + "/promotion/credit-card/");
        verifyPageUrl(URLSlugs.CC_PROMOTIONS, SeleniumUtil.VerifyMethod.SOFT);
    }

    @And("Click on Details Product {string} Promotions")
    public void clickOnDetailsProductPromotions(String productId) throws PendingException {
        By locatorCardListXpath = By.xpath("//div[contains(@class,'promotion-content')]//div[@class='panel-heading']");
        waitUntilElementVisible(locatorCardListXpath);
        List<WebElement> creditCardDataList = getDriver().findElements(locatorCardListXpath);
        //verify there is any cc data to select apply button on
        assertNotEquals(0, creditCardDataList.size());
        if (creditCardDataList.size() > 1) {
            clickElement(getDriver().findElement(By.xpath("//div[contains(@class,'promotion-content')]//div[@class='panel-heading']/a[@data-productid='"+ productId +"']")));
        }
        waitUntilAttributeElementContains(By.xpath("//div[contains(@class,'promotion-content')]//div[@class='panel-heading']/a[@data-productid='"+ productId +"']"), "aria-expanded", "true");
    }

    @And("Click on CC Get Promotion button and PI Form popup appears")
    public void clickOnCCGetPromotionButtonAndPIFormPopupAppears() throws PendingException {
        By locator = By.xpath("//div[@class='panel-collapse collapse in']//button[contains(@class,'btn-promo btn-lg btn-apply')]");
        waitUntilElementVisible(locator);
        scrollElementToBelowNavbarHeader(getDriver().findElement(locator));
        setProductRedirectUrl(getDriver().findElement(locator).getAttribute("data-providerurl"));
        clickElementByLocator(locator);
    }

    @Then("verify redirect site Promotions")
    public void verifyRedirectSitePromotions() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        swithToWindow(1);
        seleniumUtil.verifyPageUrl(getProductRedirectUrl(), SeleniumUtil.VerifyMethod.SOFT);
        log.info("redirect URL: " + getDriver().getCurrentUrl());

        swithToWindow(0);
        verifyPageUrl(URLSlugs.CC_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.imagePLSuccessApp);
        assertTrue(homePage.imageCCSuccessPageCard.isDisplayed());
    }

    @And("Click on the Show Only {string}")
    public void clickOnTheShowOnly(String bank) throws PendingException {
        String bankTH = (bank.equals("Citibank")) ? "ซิตี้แบงก์" : "ยูโอบี";
        if (globalManager.display == DisplayType.DESKTOP) {
            String productFilterViewXpath = "//div[@class='form-group credit_card_filter_provider']";
            seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.xpath(productFilterViewXpath), By.tagName("div")));

            String productFilterXpath = productFilterViewXpath + "//div[contains(., '" + bankTH + "')]";
            seleniumUtil.clickElementByLocatorUsingScript(By.xpath(productFilterXpath+"//span"));
            seleniumUtil.waitFor(ExpectedConditions.elementSelectionStateToBe(By.xpath(productFilterXpath + "//input"), true));
        } else {
            clickElement(homePage.mobileFilterIcon);
            waitUntilElementVisible(homePage.mobileFilterView);

            String checkboxXpath = "//div[@id='filter']//label[contains(.,'" + bankTH + "')]/span";
            scrollIntoElement(seleniumUtil.getElement(By.xpath(checkboxXpath)));
            clickElementUsingScript(seleniumUtil.getElement(By.xpath(checkboxXpath)));
//            checkCheckBoxElement(By.xpath(checkboxXpath), true);

            clickElement(homePage.mobileFilterViewFilterBtn);
            waitUntilElementGone(homePage.mobileFilterView);
        }
        waitUntilElementVisible(By.xpath("//div[@id='list-data']/child::*"));
        String xpathIndex0 = (isMobile()) ? "//div[@id='list-data']/div[1]//div[@class='col-sm-9 best-content']//a[contains(@data-providername,'"+ bankTH +"') and contains(.,'สมัครเลย')]" :
                "//div[@id='list-data']/div[1]//div[@class='col-sm-3 text-center card-box']//a[contains(@data-providername,'"+ bankTH +"') and contains(.,'สมัครเลย')]";
        waitUntilElementVisible(By.xpath(xpathIndex0));

    }

    @And("User Select Category CC Result {string}")
    public void userSelectCategoryCCResult(String category) throws PendingException {
        if (isDesktop()) clickElement(homePage.getCategoryResult(category));
        else{
            selectDropdownWithValueByElement(category, homePage.categoryCCResultMobile);
        }

    }

    @Then("User verifies that the selected category matches {string}")
    public void userVerifiesThatTheSelectedCategoryMatches(String url) throws PendingException {
        waitUntilFinishRedirectToURLContains(url);
        assertTrue(getDriver().getCurrentUrl().contains(url));
    }
}
