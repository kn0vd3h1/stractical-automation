package stepdefinitions.ph;

import enums.DisplayType;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.ph.CCResultPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

@Slf4j
public class CCSubmitSteps extends AbstractSteps {

    @Autowired
    private CCResultPage ccResultPage;

    @When("User clicks on Compare Credit Cards button on CC landing page")
    public void clickOnCompareCCbtn() throws PendingException {
        //verify page url to ensure function is done in correct page
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CC);
    }

    @When("Credit Card funnel page is displayed")
    public void verifyCCFunnelPagePresence() throws PendingException {
        assertURL(getBaseUrl() + URLSlugs.CC);
    }
    @When("User selects {string} for employment status")
    public void selectEmploymentStatusQuestion(String answer) throws PendingException {
        selectDropdownWithValueByLocator(answer,
                By.id(globalManager.display == DisplayType.DESKTOP ? "employer_status" : "employment_status2"));
        if (globalManager.display == DisplayType.MOBILE) {
        }
    }

    @When("Credit Card result page is displayed")
    public void verifyCCResultPage() throws PendingException {
        //verify the url
        verifyPageUrl(URLSlugs.CC, SeleniumUtil.VerifyMethod.SOFT);
        By locator;
        if (globalManager.display == DisplayType.DESKTOP) {
            locator = By.xpath("//div[@class='breadcrumb-content hidden-xs text-center']//h2");
        } else {
            locator = By.xpath("//div[@class='visible-xs text-left']//b");
        }
        waitUntilElementVisible(locator);
    }

    @When("User clicks Apply Now button on any credit card in the list")
    public void applyAnyCreditCard() throws PendingException {
        WebElement firstDataList = checkAndGetDataListWithIndex("//div[@id='list-data']/child::*", 0);
        seleniumUtil.scrollElementWithinScrollViewIntoView(firstDataList);

        By applyBtnLocator = By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/button[contains(.,'Apply Now')]" :
                "descendant::div[contains(@class, 'col-sm-9')]//button[contains(.,'Apply Now')]");

        clickElementByLocator(applyBtnLocator);
    }

    @When("User clicks Apply Now button on any credit card from the list at the bottom of the page")
    public void clickApplyNowButtonOnAnyCreditCardListOnTheBottomOfPage() throws PendingException {
        WebElement firstDataList = checkAndGetDataListWithIndex(
                "//div[@class='credit-card-provider right-content credit-card-list-by-provider']/child::*", 0);

        By applyBtnLocator = By.xpath(globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='col-sm-3 text-right card-box']/a[@data-text='Apply Now']" :
                "descendant::div[contains(@class, 'col-sm-9')]//a[@data-text='Apply Now']");

        WebElement applyBtn = firstDataList.findElement(applyBtnLocator);
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
        setPartnerDataId(applyBtn.getAttribute("data-id"));

        log.info("redirect URL: " + getProductRedirectUrl());
        log.info("partner data-id: " + getPartnerDataId());

        clickElementUsingScript(applyBtn);
    }

    @When("User clicks on any credit card image from the list at the bottom of page")
    public void clickOnAnyCreditCardImage() throws PendingException {
        WebElement firstDataList = checkAndGetDataListWithIndex(
                "//div[@class='credit-card-provider right-content credit-card-list-by-provider']/child::*", 0);

        String ccImageXpath;
        String hyperLinkXpath;
        if (globalManager.display == DisplayType.DESKTOP) {
            ccImageXpath = ".//div[@class='panel-body']//div[@class = 'col-sm-3 text-right card-box']//img";
            hyperLinkXpath = ccImageXpath + "/parent::a";
        } else {
            ccImageXpath = ".//div[@class='panel-heading']//img";
            hyperLinkXpath = ccImageXpath + "/ancestor::a[@title = 'product url']";
        }

        WebElement hyperLink = firstDataList.findElement(By.xpath(hyperLinkXpath));
        setProductPageUrl(hyperLink.getAttribute("href"));

        log.info("product page URL: " + getProductPageUrl());

        clickElementUsingScript(firstDataList.findElement(By.xpath(ccImageXpath)));
    }

    @When("User clicks the product name on any credit card from the list at the bottom of page")
    public void clickTheProductNameOnAnyCreditCardFromTheListAtTheBottomOfPage() throws PendingException {
        WebElement firstDataList = checkAndGetDataListWithIndex(
                "//div[@class='credit-card-provider right-content credit-card-list-by-provider']/child::*", 0);

        String ccLabelXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@class='panel-heading']//div[@class = 'hidden-xs hidden-sm']/b" :
                ".//div[@class='visible-xs visible-sm']//b";

        WebElement hyperLink = firstDataList.findElement(By.xpath(ccLabelXpath + "/ancestor::a[@title = 'product url']"));
        setProductPageUrl(hyperLink.getAttribute("href"));

        log.info("product page URL: " + getProductPageUrl());

        clickElementUsingScript(firstDataList.findElement(By.xpath(ccLabelXpath)));
    }

    @When("User clicks on Compare Now button on CC partner page")
    public void clickOnCompareNowButtonOnCCLandingPage() throws PendingException {
        clickElementByLocator(By.id("compare-button"));
    }

    private WebElement checkAndGetDataListWithIndex(String cardListXpath, int index) {
        waitUntilElementVisible(By.xpath(cardListXpath));
        List<WebElement> creditCardDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on
        assertNotEquals(0, creditCardDataList.size());
        assertTrue(creditCardDataList.size() > index);
        return creditCardDataList.get(index);
    }

    @Then("Credit Card application success page is displayed")
    public void verifySuccessPage() throws PendingException {
        verifyPageUrl(URLSlugs.CC_SUCCESS, SeleniumUtil.VerifyMethod.SOFT);
        assertEquals("Congratulations!", getElement(By.xpath("//h1[@class='text-primary']")).getText());
        assertEquals("We've received your credit card request.",getElement(By.cssSelector(".weight-00")).getText());
    }

    @When("CC product page is displayed")
    public void verifyDetailCreditCardProductPage() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        log.info("tabHandle size: " + tabHandles.size());
        getDriver().switchTo().window(tabHandles.get(1));

        log.info("productPageUrl: " + getProductPageUrl());
        assertNotNull(getProductPageUrl());

        waitUntilFinishRedirectToURL(getProductPageUrl());
        assertEquals(getDriver().getCurrentUrl(), getProductPageUrl());
    }

    @When("User clicks on Apply Now on CC product page")
    public void clickOnApplyNowOnCCDetailPage() throws PendingException {
        log.info("ppage_version cookie value: "+getCookieValue("ppage_version"));

        WebElement applyBtn = getElement(By.xpath("//div[contains(@class, 'apply-now-button')]/a"));
        String dataRedirectUrl = applyBtn.getAttribute("data-redirect-url");
        if (dataRedirectUrl != null) {
            setProductRedirectUrl(dataRedirectUrl);
            log.info("redirect URL: " + getProductRedirectUrl());
        }
        clickElement(applyBtn);
    }

    @When("User clicks {string} in product filter")
    public void clickProductFilter(String productNameToFilter) throws PendingException {
        ccResultPage.waitItemBeingLoaded();
        ccResultPage.filterItemByName(productNameToFilter);
    }

    @When("User clicks {string} Product Name from the credit card list")
    public void clickProductNameFromCreditCardList(String productName) throws PendingException {
        ccResultPage.waitItemBeingLoaded();
        WebElement productTitle = ccResultPage.getTitleOfThisItem(ccResultPage.getProductWithThisName(productName));
        WebElement productLink = productTitle.findElement(By.xpath("ancestor::a"));
        boolean isOpenNewTab = productLink.getAttribute("target").equals("_blank");
        setProductPageUrl(productLink.getAttribute("href"));
        scrollElementToBelowNavbarHeader(productTitle);
        clickElement(productTitle);
        if (isOpenNewTab) {
            seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
            swithToWindow(1);
        }
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    @When("User clicks {string} credit card image from credit card list")
    public void clickCreditCardImageFromCreditCardList(String productName) throws PendingException {
        ccResultPage.waitItemBeingLoaded();
        WebElement productImage = ccResultPage.getImageOfThisItem(ccResultPage.getProductWithThisName(productName));
        boolean isOpenNewTab = productImage.getAttribute("target").equals("_blank");
        setProductPageUrl(productImage.getAttribute("href"));
        clickElement(productImage);
        if (isOpenNewTab) {
            seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
            swithToWindow(1);
        }
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    @And("User clicks Apply Now button on CC no result page")
    public void creditCardNoResultPageIsDisplayed() {
        waitUntilElementVisible(By.xpath("//h4[contains(.,'Unfortunately, we could not find matching results for your search. Please apply')]"));
        clickElement(ccResultPage.applyNoResultBtn);
    }

    @And("User clicks Compare Again button in the success page")
    public void userClicksCompareAgainButtonInTheSuccessPage() {
        assertTrue(ccResultPage.compareAgainBtn.isEnabled());
        ccResultPage.compareAgainBtn.click();
    }

    @Then("Verify redirect to White Label Form Product")
    public void verifyRedirectToWhiteLabelFormProduct() throws PendingException {
        waitUntilFinishRedirectToURLContains("https://affiliate.moneymax.ph/");
        assertTrue(getDriver().getCurrentUrl().contains("https://affiliate.moneymax.ph/"));
    }

    @And("User Select Category {string}")
    public void userSelectCategory(String category) throws PendingException {
        clickElement(ccResultPage.getCategoryResult(category));
    }

    @And("User Select {string} in Annual Income filter")
    public void userSelectInAnnualIncomeFilter(String option) throws PendingException {
        if (isDesktop())
        selectDropdownWithValueByElement(option, ccResultPage.getFilterAnnualIncome());
        else {
            seleniumUtil.clickElement(ccResultPage.mobileFilterIcon);
            seleniumUtil.waitUntilElementVisible(ccResultPage.mobileFilterView);

            selectDropdownWithValueByElement(option, ccResultPage.getFilterAnnualIncome());

            seleniumUtil.scrollIntoElement(ccResultPage.mobileFilterViewFilterBtn);
            seleniumUtil.clickElement(ccResultPage.mobileFilterViewFilterBtn);
            seleniumUtil.waitUntilElementGone(ccResultPage.mobileFilterView);
        }
    }
}
