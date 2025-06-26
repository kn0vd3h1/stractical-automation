package stepdefinitions.my;

import enums.DisplayType;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.apache.velocity.util.introspection.UberspectImpl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.PartnerPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import utils.StringUtil;

import java.net.MalformedURLException;
import java.util.List;

import static org.testng.Assert.assertNotEquals;

@Slf4j
public class PartnerSubmitSteps extends AbstractSteps {

    @Autowired
    private PartnerPage partnerPage;

    @Given("Open CC Partner page {string}")
    public void openCCPartnerPage(String url) {
        navigateInto(url);
    }

    @And("Verify Partner Page")
    public void verifyPartnerPage() throws PendingException {
        assertURL(getBaseUrl() + URLSlugs.PARTNER);
    }

    @And("Click Tab {string} Partner in Partner Page")
    public void clickTabPartnerInPartnerPage(String tabPartners) throws PendingException {
        clickElementByLocator(By.id("pills-" + tabPartners + "-tab"));
    }

    @And("click {string} {string} Logo button")
    public void clickLogoButton(String CTA, String logoBank) throws PendingException {
        By logoBankXpath = By.xpath("//div[@id='" + CTA + "-provider']//a[contains(.,'" + logoBank + "')]");
        waitUntilElementVisible(logoBankXpath);
        scrollElementToBelowNavbarHeader(getDriver().findElement(logoBankXpath));
        clickElement(getDriver().findElement(logoBankXpath));
    }

    @And("Verify {string} {string} Partner Page")
    public void verifyPartnerPage(String CTA, String bankName) throws PendingException {
        assertURL(getBaseUrl() + "/" + CTA + URLSlugs.PARTNER + "/" + bankName);
    }

    @And("Click Apply Now button on Partner {string} with name {string}")
    public void clickApplyNowButtonOnPartnerWithName(String CTA, String productName) throws PendingException, MalformedURLException {
        if (CTA.equals("CC"))
            clickApplyNowCTAOnCCProductPage(productName);
        else
            clickApplyNowCTAOnPLProductPage(productName);

    }

    @When("Click Apply Now button on credit card with name {string} on partner page")
    public void clickApplyNowCTAOnCCProductPage(String productName) throws PendingException {
        WebElement applyBtn = partnerPage.getCCApplyBtnOfThisItem(partnerPage.getCCProductWithThisName(productName));
        setPartnerDataId(applyBtn.getAttribute("data-productid"));
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
        clickElement(applyBtn);
//        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId());
    }

    @When("Click Title Product on credit card with name {string} on partner page")
    public void clickTitleProductOnCreditCardWithNameOnProductPage(String productName) throws PendingException {
        WebElement productTitle = partnerPage.getCCTitleOfThisItem(partnerPage.getCCProductWithThisName(productName));
        WebElement applyBtn = partnerPage.getCCApplyBtnOfThisItem(partnerPage.getCCProductWithThisName(productName));
        setProductPageUrl(productTitle.getAttribute("href"));
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
        clickElement(productTitle);
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    @When("Click Image Product on credit card with name {string} on partner page")
    public void clickImageProductOnCreditCardWithNameOnProductPage(String productName) throws PendingException {
        WebElement productImage = partnerPage.getCCImageOfThisItem(partnerPage.getCCProductWithThisName(productName));
        setProductPageUrl(productImage.getAttribute("href"));
        WebElement applyBtn = partnerPage.getCCApplyBtnOfThisItem(partnerPage.getCCProductWithThisName(productName));
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
        clickElement(productImage);
        waitUntilFinishRedirectToURL(getProductPageUrl());
    }

    public void clickApplyNowCTAOnPLProductPage(String productName) throws PendingException, MalformedURLException {
        waitUntilElementVisible(By.xpath("//div[@class='list-data-loan']"));
        WebElement applyBtn = partnerPage.getPLApplyBtnOfThisItem(partnerPage.getPLProductWithThisName(productName));
        String normalizedUrl = getBaseUrl() + "/personal-loan/loan-information?productId="+ applyBtn.getAttribute("data-productid") + "&providerId=" + applyBtn.getAttribute("data-providerid");
        pageData.setCustomData(PLProductPageTest.PRODUCT_PAGE_URL, normalizedUrl);
        setProductRedirectUrl(applyBtn.getAttribute("data-redirect-url"));
//        setProductRedirectUrl(applyBtn.findElement(By.xpath((isDesktop()) ? ".//button[contains(@class, 'btn-apply-loan')]" : ".//button[contains(@class, 'btn-apply-loan btn')]")).getAttribute("data-redirect-url"));
        clickElement(applyBtn);
//        waitUntilFinishRedirectToURL(normalizedUrl);
    }

    @And("Click Here To Apply on Partner TI")
    public void clickHereToApplyOnPartnerTI() throws PendingException {
        scrollElementToMiddle(getDriver().findElement(By.cssSelector(".btn")));
        seleniumUtil.waitUntilElementAppearOnViewPort(getDriver().findElement(By.cssSelector(".btn")));
        clickElementByLocator(By.cssSelector(".btn"));
    }

    @And("Click {string} Partner Product name {string}")
    public void clickPartnerProductName(String textOrLogo, String productName) throws PendingException, InterruptedException {
        if (textOrLogo.equalsIgnoreCase("text"))
            clickTitleProductOnCreditCardWithNameOnProductPage(productName);
        else
            clickImageProductOnCreditCardWithNameOnProductPage(productName);
    }

    @When("Click {string} on Credit Card Providers")
    public void clickOnCreditCardProviders(String ccName) throws PendingException {
        verifyPageUrl(URLSlugs.PARTNER, SeleniumUtil.VerifyMethod.HARD);
        String elemXpath = "//div[@id='credit-card-provider-all']/div[contains(.,'" + ccName + "')]";
        waitUntilElementVisible(By.xpath(elemXpath));
        String redirectUrl = getDriver().findElement(By.xpath(elemXpath + "/a")).getAttribute("href");
        if (isMobile()) {
            scrollElementToBelowNavbarHeader(getDriver().findElement(By.xpath(elemXpath)));
            waitUntilElementScrolledToNavbarGetSpecificYOffset(getDriver().findElement(By.xpath(elemXpath)), 10);
        }
        clickElementByLocator(By.xpath(elemXpath));
        waitUntilFinishRedirectToURL(redirectUrl);
    }

    @And("Click Product language tab {string}")
    public void clickProductLanguageTab(String language) throws PendingException {
        pageData.setCustomData("language", language);
        waitUntilElementVisible(partnerPage.plProductList);
        if (language.equalsIgnoreCase("BM"))
            clickElement(partnerPage.plProductBmTab());
        else
            clickElement(partnerPage.plProductEnTab());
    }


    @And("Select {string} for Loan Tenure Partner Page")
    public void selectForLoanTenurePartnerPage(String loanPriod) throws PendingException {
        selectDropdownWithValueByLocator(loanPriod, By.id("sel1"));
    }
}
