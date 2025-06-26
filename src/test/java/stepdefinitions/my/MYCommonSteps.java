package stepdefinitions.my;

import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.MYHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import static org.testng.Assert.assertEquals;

@Slf4j
public class MYCommonSteps extends AbstractSteps {

    private MYHomePage myHomePage;

    @Autowired
    public MYCommonSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.myHomePage = loadPageComponent(MYHomePage.class);
    }

    @Given("Open the Personal Loan page")
    public void openThePersonalLoanResultPage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.PL);
        waitUntilElementVisible(By.xpath("//div[@class='header-page']/h1"));
    }

    @Given("Open Credit Card Result page")
    public void openCreditCardResultPage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CC_ALL);
    }

    @Given("Open Credit Card page")
    public void openCreditCardPage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CC);
    }

    @Given("Open CC lead form directly")
    public void openCreditCardLeadFormDirectly() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CC_FUNNEL_PARTNER + "MY.CH.CC.CITI0009.CitiPremierMilesMastercard");
    }

    @Given("Open PL lead form directly")
    public void openPersonalLeadFormDirectly() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.PL_LEAD_FORM + "MY.CH.PL.CITI0001.PersonalLoan&providerId=MY.CH.CITI.Citibank");
    }

    @Given("Visit the url {string}")
    public void visitTheUrl(String url) throws PendingException {
        navigateInto(url);
    }

    @When("Select {string} for actived Nationality")
    public void selectForActivedNationality(String nationality) throws PendingException {
        clickElementByLocator(By.xpath("//ul[@class='work-period-wrap flex no-pad']/li[contains(.,'" + nationality + "')]"));
    }

    @When("Select {string} for State of Residence")
    public void selectForStateOfResidence(String stateOfResidence) throws PendingException {
        selectDropdownWithValueByLocator(stateOfResidence, By.id("state_of_staying"));
    }

    @When("Select I agree to the Terms & Conditions and Privacy Policy")
    public void selectIAgreeToTheTermsConditionsAndPrivacyPolicy() throws PendingException {
        String mobileTNCXpath = "//*[contains(@class, 'tnc-checkbox-mobile')]";
        if (elementExist(By.xpath(mobileTNCXpath)) && getDriver().findElement(By.xpath(mobileTNCXpath)).isDisplayed())
            checkCheckBoxElement(By.xpath("//*[contains(@class, 'tnc-checkbox-mobile')]"), true);
        else
            checkCheckBoxElement(By.xpath("//*[contains(@class, 'tnc-checkbox')]"), true);
    }

    @When("Untick Subscribe to our weekly newsletter")
    public void untickSubscribeToOurWeeklyNewsletter() throws PendingException {
        String subscribeNewsletter = "//input[@class='checkmark-checkbox subscription-checkbox']";
        clickElementByLocator(By.xpath(subscribeNewsletter));
    }

    @When("Select {string} for Date of Birth")
    public void selectForDateOfBirth(String dateOfBrith) throws PendingException {
        By inputLocator = By.id("stractical-date-validate");
        clickElementByLocator(inputLocator);
        if (elementExist(By.id("ui-datepicker-div"))) handlePopupDate(dateOfBrith);
        else enterInputWithTextByLocator(dateOfBrith, inputLocator);
    }

    @When("Click the Comparehero.my logo to navigate to the homepage")
    public void clickTheCompareheroMyLogoToNavigateToTheHomepage() throws PendingException {
        clickElementByLocator(By.xpath(isDesktop() ? "//div[@class ='hidden-xs']/a[@class = 'navbar-brand']" : "//div[@class ='visible-xs']/a[@class = 'navbar-brand']"));
        waitUntilFinishRedirectToURLWithOptionalTrailingSlash(getBaseUrl());
    }

    @When("Visits CC Result Page in new browser")
    public void visitsCCResultPageInNewBrowser() throws PendingException {
        WebDriver oldDriver = getDriver();
        initDriver();
        if (oldDriver != null)
            oldDriver.quit();
        openCreditCardPage();
    }

    private void handlePopupDate(String date) throws PendingException {
        String[] dateComponents = date.split("/");//day[0]. month[1]. year[2]
        log.info(dateComponents[2]);
        Select selectYear = new Select(getDriver().findElement(By.cssSelector(".ui-datepicker-year")));
        selectYear.selectByValue(dateComponents[2]);

        int month = (Integer.parseInt(dateComponents[1])) - 1;
        Select selectMonth = new Select(getDriver().findElement(By.cssSelector(".ui-datepicker-month")));
        selectMonth.selectByValue(String.valueOf(month));
        clickElementByLocator(By.xpath("//a[.='" + dateComponents[0] + "']"));
    }

    @Given("Open CC Affiliate Journey")
    public void openCCAffiliateJourney() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.CC_AFFILIATE_JOURNEY);
        myHomePage.handleScammerWarningPopup();
    }
    
    @Given("Open the Credit Card journeyID {string}")
    public void openTheCreditCardJourneyID(String journey_id) throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.CC_JOURNEY_ID + journey_id);
    }

    @Given("Open the Personal Loan journeyID {string}")
    public void openThePersonalLoanJourneyID(String journey_id) throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.PL_JOURNEY_ID + journey_id);
    }
}
