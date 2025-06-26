package stepdefinitions.ph.homepagesteps;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.EnvManager;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.en.And;
import pageobjects.ph.PHHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.springframework.beans.factory.annotation.Autowired;

import static org.testng.Assert.assertEquals;

public class CommonHomePageTest extends AbstractSteps {
    private PHHomePage phHomePage;

    @Autowired
    public CommonHomePageTest(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.phHomePage = loadPageComponent(PHHomePage.class);
    }

    @When("User scrolls to More Menu in Footer")
    public void scrollDownToPrivacyPolicyInFooter() throws PendingException, InterruptedException {
        if (globalManager.display == DisplayType.MOBILE) {
            phHomePage.openMobileFooterMoreMenu(seleniumUtil);
            waitUntilElementVisible(phHomePage.privacyPolicyMenu);
        } else
            scrollIntoElement(phHomePage.privacyPolicyMenu);
    }

    @When("User clicks on Privacy Policy")
    public void clickOnPrivacyPolicy() throws PendingException {
        clickHomePageMenu(phHomePage.privacyPolicyMenu, URLSlugs.PRIVACY_POLICY);
    }

    @When("User clicks on Terms & Conditions")
    public void clickOnTermsConditions() throws PendingException {
        clickHomePageMenu(phHomePage.termConditionMenu, URLSlugs.TERM_AND_CONDITION);
    }

    @And("User clicks Footer on {string}")
    public void userClicksFooterOn(String subName) throws PendingException {
        if (globalManager.deployEnvironment == DeploymentType.STAGING) navigateInto(getBaseUrl() + URLSlugs.PROVIDER);
        else clickElement(phHomePage.getFooterLink(subName));
    }

    @Then("the Privacy Policy page is displayed")
    public void verifyPrivacyPolicyPageIsDisplayed() throws PendingException {
        waitUntilElementVisible(By.xpath("//h2[contains(.,'Moneymax Privacy Policy')]"));
        verifyUrlAndElement(URLSlugs.PRIVACY_POLICY, By.xpath("//h2[contains(.,'Moneymax Privacy Policy')]"));
    }

    @Then("the Terms & Conditions page is displayed")
    public void verifyTermsConditionsPageIsDisplayed() throws PendingException {
        verifyUrlAndElement(URLSlugs.TERM_AND_CONDITION, By.xpath("//h2[contains(.,'Moneymax Terms and Conditions')]"));
    }

    private void verifyUrlAndElement(String expectedUrlSegment, By locator) {
        assertURLWithOptionalTrailingSlash(getBaseUrl() + expectedUrlSegment);
        waitUntilElementVisible(locator);
    }

    private void clickHomePageMenu(WebElement element, String expectedUrlSegment) {
        clickElement(element);
        waitUntilFinishRedirectToURLWithOptionalTrailingSlash(getBaseUrl() + expectedUrlSegment);
    }

    @Then("Homepage headline and sub headline is displayed")
    public void homepageHeadlineAndSubHeadlineIsDisplayed() {
        waitUntilElementVisible(phHomePage.getHomepageHeadingImage());
        phHomePage.homepageBanner.isDisplayed();
        waitUntilElementVisible(phHomePage.getHomepageHeadingImage());
        phHomePage.getHomepageHeadingImage().isDisplayed();
    }

    @Then("Homepage partners bar is displayed")
    public void homepagePartnersBarIsDisplayed() {
        phHomePage.homepagePartnersBar.isDisplayed();
    }

    @Then("Homepage Latest Articles is displayed")
    public void homepageTestimonialsSectionIsDisplayed() {
        phHomePage.homePageFeaturedArticles.isDisplayed();
        assertEquals("https://www.moneymax.ph" + URLSlugs.ALL_ARTICLE, phHomePage.homePageFeaturedArticlesButton.getAttribute("href"));

    }

    @Then("Homepage Youtube video section is displayed")
    public void homepageYoutubeVideoSectionIsDisplayed() {
        phHomePage.homepageVideo.isDisplayed();
    }

    @Then("Homepage Moneymax is Accredited by Top Institutions section is displayed")
    public void homepageGetStartedStepsSectionIsDisplayed() {
        phHomePage.homepageMissionStatement.isDisplayed();
    }

    @Then("Homepage testimonial section is displayed")
    public void homepageFeaturedArticlesSectionIsDisplayed() {
        phHomePage.homePageTestimonials.isDisplayed();
    }

    @Then("Homepage newsletter section is displayed")
    public void homepageNewsletterSectionIsDisPlayed() {
        phHomePage.newsletterSection.isDisplayed();
    }

    @Then("Homepage footer section is displayed")
    public void homepageFooterSectionIsDisplayed() {
        phHomePage.homePageFooterSection.isDisplayed();
    }

    @Then("Homepage social media bar section is displayed")
    public void homepageSocialMediaBarSectionIsDisplayed() {
        phHomePage.homepageSocialMediaBar.isDisplayed();
    }

    @And("User clicks the MoneyMax logo")
    public void clickMoneyMaxLogo(){
        waitUntilElementClickable(phHomePage.getMoneyMaxLogo());
        clickElement(phHomePage.getMoneyMaxLogo());
    }

    @Then("Homepage business model section is displayed")
    public void homepageBusinessModelSectionIsDisplayed() {
        phHomePage.homePageBusinessModel.isDisplayed();
        clickElement(phHomePage.homePageBusinessModelButton);
        seleniumUtil.isElementVisibleOnViewPort(phHomePage.homepageBanner);
    }

    @Then("Verify ORCR Loan page displayed")
    public void verifyORCRLoanPageDisplayed() {
        verifyPageUrl(URLSlugs.ORCR_LOAN_PARTNER, SeleniumUtil.VerifyMethod.HARD);
    }
}
