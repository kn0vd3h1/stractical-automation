package stepdefinitions.ph;

import enums.DisplayType;
import globalmanagers.URLSlugs;
// import io.cucumber.java.PendingException; // SISA DARI JUNIT, DIHAPUS
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.PLResultPage;
import pageobjects.ph.CCResultPage;
import pageobjects.ph.PLFunnelPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.testng.Assert.*;

@Slf4j
public class PLSubmitSteps extends AbstractSteps {
    @Autowired
    private PLFunnelPage plFunnelPage;
    @Autowired
    private PHCommonSteps phCommonSteps;

    private final Map<String, String> loanNameToIDMap = Map.ofEntries(
            Map.entry("BPI", "PH.MMX.PL.BPIX0001.BPIPersonalLoan"),
            Map.entry("EastWest", "PH.MMX.PL.EWBX0001.EastWestBankPersonalLoan"),
            Map.entry("SB Finance", "PH.MMX.PL.SBFN0001.SBFinancePersonalLoan"),
            Map.entry("TALA", "PH.MMX.PL.TALA0001.TALAPersonalLoan"),
            Map.entry("EasyRFC Multi-Purpose Loan", "PH.MMX.PL.RFCX0001.EasyRFCMultiPurposeLoan")

    );

    @When("Click on Compare Personal Loan button on PL landing page")
    public void clickOnComparePLbtn() {
        assertURL(getBaseUrl() + URLSlugs.PL);
        clickElementByLocator(By.xpath("//a[@class='btn btn-success btn-lg' and contains(.,'Compare Personal Loans')]"));
    }

    @When("Verify PL Funnel Page")
    public void verifyPLFunnelPagePresence() {
        verifyPageUrl(URLSlugs.PL_DETAILS, SeleniumUtil.VerifyMethod.HARD);
    }

    @When("Select {string} for employment status")
    public void selectEmploymentStatus(String answer) {
        selectDropdownWithValueByLocator(answer, By.id("employer_status"));
    }

    @When("Select {string} for how long have been in current job")
    public void timeInCurrentJob(String answer) {
        clickElementByLocator(By.xpath(("//*[@id='current_job']//label[@class='btn btn-default btn-job' and text() = '" + answer + "']")));
    }

    @When("Enter {string} for how much to borrow")
    public void enterLoanAmount(String answer) {
        enterInputWithTextByLocator(answer, By.id("loan-amount"));
    }

    @When("Select {string} for how long to return")
    public void selectLoanTenure(String answer) {
        selectDropdownWithValueByLocator(answer, By.id("loan-tenure"));
    }

    @When("Enter {string} for monthly income")
    public void enterMonthlyIncome(String answer) {
        enterInputWithTextByLocator(answer, By.id("monthly-income"));
    }

    @When("Select {string} for having an active card")
    public void selectActiveCardTime(String answer) {
        if (globalManager.display == DisplayType.MOBILE) {
            clickElementByLocatorUsingScript(By.xpath("//div[@id='step4_mb']//label[contains(.,'" + answer + "')]"));
        } else
            clickElementByLocator(By.xpath("//*[@id='step4']//label[contains(@data-selector-input,'active_cc_status') and contains(.,'" + answer + "')]"));
    }

    @When("Click on Get Results button in PL Funnel Page")
    public void clickGetResultsBtn() {
        clickElementByLocatorUsingScript(By.id("button-submit-loan"));
    }

    @When("Verify PL Result Page")
    public void verifyPLResultPage() {
        verifyPageUrl(URLSlugs.PL_RESULT, SeleniumUtil.VerifyMethod.HARD);
    }

    @When("Click Apply Now button on any pl data list")
    public void applyAnyPersonalLoan() {
        WebElement firstDataList = checkAndGetAnyDataList("//div[@id='list-data']/child::*");

        String applyBtnXpath = globalManager.display == DisplayType.DESKTOP
                ? ".//div[@class='hidden-xs hidden-sm text-center']/button[contains(@class, 'btn-apply')]"
                : ".//div[@class='row visible-xs visible-sm']//button[contains(@class, 'btn-apply')]";
        setProductRedirectUrl(seleniumUtil.getElement(By.xpath(applyBtnXpath)).getAttribute("data-redirect-url"));
        clickElementByLocator(By.xpath(applyBtnXpath));
    }

    @When("Click {string} Product Image from loan list")
    public void clickSpecificProductImageFromLoanList(String loanName) {
        if (globalManager.display == DisplayType.DESKTOP) {
            checkAndGetAnyDataList("//div[@id='list-data']/child::*");
            String anchorXpath = globalManager.display == DisplayType.DESKTOP ?
                    ".//div[@id='list-data']//div[@class='panel-body card-product-body']//a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']" :
                    ".//div[@id='list-data']//div[@class='panel-heading']//a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']/img";

            waitUntilElementVisible(By.xpath(anchorXpath));
            setProductPageUrl(getDriver().findElement(By.xpath(anchorXpath)).getAttribute("href"));

            clickElementByLocator(By.xpath(anchorXpath + "/img"));
        } else {
            checkAndGetAnyDataList("//div[@id='list-data']/child::*");
            String anchorXpath = globalManager.display == DisplayType.MOBILE ?
                    ".//div[@id='list-data']//div[@class='visible-xs visible-sm']//a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']" :
                    ".//div[@id='list-data']//div[@class='panel-heading']//a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']/img";
            waitUntilElementVisible(By.xpath(anchorXpath));
            System.out.println("YES");
            setProductPageUrl(getDriver().findElement(By.xpath(anchorXpath)).getAttribute("href"));
            clickElementByLocator(By.xpath(anchorXpath + "/img"));
        }
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(getDriver().getWindowHandles().size()));
    }

    @When("Click {string} Product Name from loan list")
    public void clickProductNameFromLoanList(String loanName) {
        checkAndGetAnyDataList("//div[@id='list-data']/child::*");

        String anchorXpath = globalManager.display == DisplayType.DESKTOP ?
                ".//div[@id='list-data']//div[@class='panel-heading']/a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']" :
                ".//div[@id='list-data']//div[@class='panel-heading']//a[@data-ppageproductid = '" + loanNameToIDMap.get(loanName) + "']/img";

        waitUntilElementVisible(By.xpath(anchorXpath));
        setProductPageUrl(getDriver().findElement(By.xpath(anchorXpath)).getAttribute("href"));

        clickElementByLocator(By.xpath(anchorXpath + "//b"));
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(getDriver().getWindowHandles().size()));
    }

    private WebElement checkAndGetAnyDataList(String cardListXpath) {
        waitUntilElementVisible(By.xpath(cardListXpath));
        seleniumUtil.waitFor(ExpectedConditions.presenceOfNestedElementLocatedBy(By.id("list-data"), By.xpath(cardListXpath)));
        List<WebElement> personalLoanDataList = getDriver().findElements(By.xpath(cardListXpath));
        //verify there is any cc data to select apply button on
        assertNotEquals(0, personalLoanDataList.size());
        return personalLoanDataList.get(0);
    }

    @When("Click Apply Now button on PL partner page")
    public void clickApplyNowButtonOnPartnerPage() {
        By applyBtnLocator = By.xpath("//div[contains(@class, 'apply-now-button')]/a[1]");
        waitUntilElementVisible(applyBtnLocator);
        WebElement linkBtn = getDriver().findElement(applyBtnLocator);
        setPartnerDataId(linkBtn.getAttribute("data-id"));
        setProductRedirectUrl(linkBtn.getAttribute("data-redirect-url"));
        log.info("partner data ID: " + getPartnerDataId());
        clickElementUsingScript(linkBtn);
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.PL_DETAILS_PRODUCT + getPartnerDataId());
    }

    @When("Verify PL Funnel Page of applied partner")
    public void verifyPLFunnelPageOfAppliedPartner() {
        assertNotNull(getPartnerDataId());
        assertURL(getBaseUrl() + URLSlugs.PL_DETAILS_PRODUCT + getPartnerDataId());
    }

    @Then("Verify PL application success page")
    public void verifyPLApplicationSuccessPage() {
        verifyPageUrl(URLSlugs.PL_SUCCESS, SeleniumUtil.VerifyMethod.HARD);
    }

    @When("Click Compare Other Product on success page")
    public void clickCompareOtherProductOnSuccessPage() {
        clickElementByLocator(By.xpath("//span[.='Compare Other Products']"));
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.PL_RESULT);
    }

    @When("Verify {string} detail product page appearance")
    public void verifyDetailProductPage(String loanName) {
        assertNotNull(getProductPageUrl());

        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        getDriver().switchTo().window(tabHandles.get(getDriver().getWindowHandles().size() - 1));//switch to last tab

        assertURL(getProductPageUrl());
        By applyBtnLocator = By.xpath("//div[contains(@class, 'apply-now-button')]/a[1]");
        waitUntilElementVisible(applyBtnLocator);
        // PERUBAHAN: Urutan parameter assertEquals diganti menjadi (actual, expected)
        assertEquals(getDriver().findElement(applyBtnLocator).getAttribute("data-id"), loanNameToIDMap.get(loanName));
    }

    @When("Click Apply Now on detail product page")
    public void clickApplyNowOnPartnerPage() {
        clickElementByLocator(By.xpath("//div[contains(@class, 'apply-now-button')]/a[1]"));
    }

    @When("Click Edit Your Details link in PL results page")
    public void clickEditDetailLink() {
        if (isMobile()) {
            plFunnelPage.plFilterIconMobile.click();
            waitUntilElementClickable(plFunnelPage.plEditDetailsLinkMobile);
            plFunnelPage.plEditDetailsLinkMobile.click();
        } else {
            plFunnelPage.plEditYourDetailLink.click();
        }
    }
    @Then("Get Results button in PL Funnel Page is disabled")
    public void getResultsButtonInPLFunnelPageIsDisabled() {
        assertFalse(plFunnelPage.plFunnelSubmitButton.isEnabled());
    }

    @Then("Below minimum amount input is autocorrected with {string} as the minimum loan amount")
    public void belowMinimumAmountIsAutocorrected(String minAmount) {
        String loanAmountInput = plFunnelPage.plFunnelLoanAmountField.getAttribute("value");
        // PERUBAHAN: Urutan parameter assertEquals diganti menjadi (actual, expected)
        assertEquals(loanAmountInput, minAmount);
    }

    @Then("Above maximum amount input is autocorrected with {string} as the maximum loan amount")
    public void aboveMaximumAmountIsAutocorrected(String maxAmount) {
        String loanAmountInput = plFunnelPage.plFunnelLoanAmountField.getAttribute("value");
        // PERUBAHAN: Urutan parameter assertEquals diganti menjadi (actual, expected)
        assertEquals(loanAmountInput, maxAmount);
    }

    @Then("Loan tenure {string} is selected")
    public void loanTenureIsSelected(String loanTenure) {
        phCommonSteps.verifySelectedDropDownOption("loan-tenure", loanTenure);
    }

    @And("Employment tenure {string} is selected")
    public void employmentTenureIsSelected(String employmentTenure) {
        WebElement selectedOption = getDriver().findElement(By.xpath(("//*[@id='current_job']//label[@class='btn btn-default btn-job' and text() = '" + employmentTenure + "']/preceding-sibling::input")));
        // PERUBAHAN: Urutan parameter assertTrue diganti menjadi (kondisi, pesan)
        assertTrue(selectedOption.isSelected(), "Option should be selected but it was not");
    }

    @And("Employment status {string} is selected")
    public void employmentStatusIsSelected(String employmentStatus) {
        phCommonSteps.verifySelectedDropDownOption("employer_status", employmentStatus);
    }

    @And("Loan amount {string} is entered")
    public void loanAmountEnteredIsDisplayed(String loanAmount) {
        phCommonSteps.verifyTextFieldInputIsDisplayed("loan-amount", loanAmount);
    }

    @And("Monthly income amount {string} is entered")
    public void monthlyIncomeAmountIsEntered(String monthlyIncome) {
        phCommonSteps.verifyTextFieldInputIsDisplayed("monthly-income", monthlyIncome);
    }

    @And("Active card status {string} is selected")
    public void activeCardStatusIsSelected(String activeCardStatus) {
        if (globalManager.display == DisplayType.MOBILE) {
            WebElement answerMobile = getDriver().findElement(By.xpath("//div[@id='step4_mb']//label[contains(.,'" + activeCardStatus + "')]/preceding-sibling::input"));
            // PERUBAHAN: Urutan parameter assertTrue diganti menjadi (kondisi, pesan)
            assertTrue(answerMobile.isSelected(), "Option should be selected but it was not");
        } else {
            WebElement answerDesktop = getDriver().findElement(By.xpath("//*[@id='step4']//label[contains(@data-selector-input,'active_cc_status') and contains(.,'" + activeCardStatus + "')]/preceding-sibling::input"));
            // PERUBAHAN: Urutan parameter assertTrue diganti menjadi (kondisi, pesan)
            assertTrue(answerDesktop.isSelected(), "Option should be selected but it was not");
        }
    }
}
