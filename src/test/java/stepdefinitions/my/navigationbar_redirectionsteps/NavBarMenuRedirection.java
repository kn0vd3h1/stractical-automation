package stepdefinitions.my.navigationbar_redirectionsteps;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.junit.rules.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.MYHomePage;
import pageobjects.ph.PHHomePage;
import pageobjects.ph.PrivacyPage;
import stepdefinitions.base.AbstractSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.SeleniumUtil;

import java.util.concurrent.TimeUnit;

import static org.junit.Assert.*;
import static org.junit.Assert.assertTrue;

@Slf4j
public class NavBarMenuRedirection extends AbstractSteps {

    private MYHomePage myHomePage;

    @Autowired
    public NavBarMenuRedirection(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.myHomePage = loadPageComponent(MYHomePage.class);
    }

    @When("Hover pointer over {string} menu in the navigation bar")
    public void hoverPointerOverMenuInTheNavigationBar(String navbar) throws PendingException {
        hoverOverTheNavigationBar(navbar);
    }

    @When("Click on {string} dropdown option")
    public void clickOnDropdownOption(String dropdown) throws PendingException {
        clickElement(pageData.referencedElement.findElement(By.xpath("./ancestor::label/following-sibling::div//a[.='"+ dropdown +"']")));
    }

    @When("Click on PL or CC or CI or TI {string} drop down option")
    public void clickOnPersonalLoanDropDownOption(String dropdown) throws PendingException {
        clickElementByLocator(By.linkText(dropdown));
    }

    @Then("Verify url {string} page is displayed")
    public void verifyUrlPageIsDisplayed(String urlName) throws PendingException {
        waitUntilFinishRedirectToURLContains(urlName);
        //Verify Page is displayed
        assertTrue(getDriver().getCurrentUrl().contains(urlName));
        log.info("curl: " + getDriver().getCurrentUrl());
        navigateInto(getBaseUrl());
    }

    @When("Click on {string} navigation bar menu")
    public void clickOnNavigationBarMenu(String navbar) throws PendingException {
        if (isMobile() && !navbar.equals("TALK TO US")) {
            myHomePage.openMobileNavbar();
        }
        clickElement(myHomePage.getNavbarMenu(navbar));
    }

    @When("Click on {string} article category drop down option")
    public void clickOnArticleCategoryDropDownOption(String dropdown) throws PendingException {
        clickElement(pageData.referencedElement.findElement(By.xpath("./ancestor::label/following-sibling::div//a[.='"+ dropdown +"']")));
    }

    @When("Verify newsletter subscription page is displayed")
    public void verifyNewsletterSubscriptionPageIsDisplayed() throws PendingException {
        assertEquals(getBaseUrl() + "/", getDriver().getCurrentUrl());
        log.info("curl: " + getDriver().getCurrentUrl());
        scrollElementToMiddle(getDriver().findElement(By.id("newsletter")));
        waitUntilElementVisible(getDriver().findElement(By.id("newsletter")));
    }

    @And("Submit a valid email address {string}")
    public void submitAValidEmailAddress(String email) throws PendingException {
        enterInputWithTextByLocator(email, (globalManager.display.equals(DisplayType.DESKTOP)) ? By.id("subscribe-email-input") : By.id("subscribe-email-input-mobile"));
        clickElementByLocator((globalManager.display.equals(DisplayType.DESKTOP)) ? By.id("mail-button") : By.id("mail-button-mobile"));
    }

    @Then("Newsletter subscription popup successful message is displayed")
    public void newsletterSubscriptionPopupSuccessfulMessageIsDisplayed() throws PendingException, InterruptedException {
        By textLocator = By.id((globalManager.display.equals(DisplayType.DESKTOP)) ? "validation-text" : "validation-text-mobile");
        waitUntilElementVisible(textLocator);
        WebElement validation = getDriver().findElement(textLocator);
        log.info(validation.getText());
        assertEquals("Email is valid", validation.getText());
    }

    @When("Scroll into More menu in the Comparehero footer")
    public void scrollIntoMoreMenuInTheCompareheroFooter() throws PendingException, InterruptedException {
        seleniumUtil.scrollIntoElement(myHomePage.mobileFooterContactUsorAboutUsMenu);
        if (isMobile()) {
                seleniumUtil.clickElement(myHomePage.mobileFooterContactUsorAboutUsMenu);
                seleniumUtil.waitUntilElementVisible(myHomePage.mobileFooterContactUsorAboutUsMenu.findElement(By.xpath("./following-sibling::div")));
        }
    }

    @When("Click on {string}")
    public void clickOn(String varFooter) throws PendingException {
        if (isMobile()) waitUntilElementVisible(myHomePage.getFooterSubContactUsorAboutUsMenu(varFooter));
        scrollIntoElement(myHomePage.getFooterSubContactUsorAboutUsMenu(varFooter));
        clickElement(myHomePage.getFooterSubContactUsorAboutUsMenu(varFooter));

    }

    @When("Hover over {string} on the Navigation bar")
    public void hoverOverTheNavigationBar(String navbarMenu) throws PendingException {
        pageData.referencedElement = myHomePage.getNavbarMenu(navbarMenu);
        myHomePage.hoverNavBarMenu(navbarMenu);
    }

    @When("Click on {string} in the dropdown menu that appears")
    public void clickOnCarInsuranceInTheDropdownMenuThatAppears(String subMenu) throws PendingException {
        assertNotNull(pageData.referencedElement);
        WebElement dropdownMenu = pageData.referencedElement.findElement(By.xpath("./ancestor::label/following-sibling::div//a[.='"+ subMenu +"']"));
        assertTrue(dropdownMenu.isDisplayed());
        clickElement(dropdownMenu);
    }

    @Then("Verify {string} page is displayed")
    public void verifyPageIsDisplayed(String heading) {
//        assertURLWithOptionalTrailingSlash(termConditionPageUrl);
        waitUntilElementVisible(By.xpath("//strong[contains(.,'" + heading + "')]"));
    }

    @Then("Verify popup TALK TO US page is displayed")
    public void verifyPopupTALKTOUSPageIsDisplayed() throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP) {
            assertTrue(myHomePage.talkToUsCall.isDisplayed());
            assertTrue(myHomePage.talkToUsBusiness.isDisplayed());
            assertTrue(myHomePage.talkToUsDay.isDisplayed());
            assertTrue(myHomePage.talkToUsDayTime.isDisplayed());
        } else {
            assertTrue(myHomePage.talkToUsDayMobile.isDisplayed());
            assertTrue(myHomePage.talkToUsDayTimeMobile.isDisplayed());
            assertTrue(myHomePage.talkToUsCallMobile.isDisplayed());

        }
    }

    @When("Check Banner Image")
    public void checkBannerImage() throws PendingException {
        waitUntilElementVisible(By.xpath("//div[@class='container-fluid']/a[1]"));
    }

    @Then("Verify banner Image Navigation bar")
    public void verifyBannerImageNavigationBar() throws PendingException {
        assertTrue(getDriver().findElement(By.xpath("//div[@class='container-fluid']/a[1]")).isDisplayed());
    }

    @Then("Homepage heading Image is displayed")
    public void homepageHeadingImageIsDisplayed() {
        
    }

    @Then("Homepage mission statement panel section is displayed")
    public void homepageMissionStatementPanelSectionIsDisplayed() {
    }

    @Then("Homepage partners bar is displayed")
    public void homepagePartnersBarIsDisplayed() {
//        phHomePage.homepagePartnersBar.isDisplayed();
    }

    @Then("Homepage Latest Articles is displayed")
    public void homepageTestimonialsSectionIsDisplayed() {
//        phHomePage.homePageTestimonials.isDisplayed();
    }

    @Then("Homepage testimonial section is displayed")
    public void homepageFeaturedArticlesSectionIsDisplayed() {
//        phHomePage.homePageFeaturedArticles.isDisplayed();
    }

    @Then("Homepage business model section is displayed")
    public void homepageBusinessModelSectionIsDisplayed() {

    }

    @Then("Homepage newsletter section is dis played")
    public void homepageNewsletterSectionIsDisPlayed() {
//        phHomePage.newsletterSection.isDisplayed();
    }

    @Then("Homepage footer section is displayed")
    public void homepageFooterSectionIsDisplayed() {
//        phHomePage.homePageFooterSection.isDisplayed();
    }

    @Then("Homepage social media bar section is displayed")
    public void homepageSocialMediaBarSectionIsDisplayed() {
//        phHomePage.homepageSocialMediaBar.isDisplayed();
    }
}

