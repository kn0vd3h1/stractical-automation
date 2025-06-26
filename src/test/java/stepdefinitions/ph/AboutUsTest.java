package stepdefinitions.ph;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.ph.AboutUsPage;
import pageobjects.ph.PHHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Slf4j
public class AboutUsTest extends AbstractSteps {
    private PHHomePage homePage;
    private AboutUsPage aboutUsPage;

    @Autowired
    public AboutUsTest(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        homePage = loadPageComponent(PHHomePage.class);
        aboutUsPage = loadPageComponent(AboutUsPage.class);
    }

    // About Us nav bar redirection
    @When("User clicks on About Us navigation bar menu")
    public void clickAboutUsNavBarMenu() throws PendingException, InterruptedException {
        if (globalManager.display == DisplayType.MOBILE) 
            homePage.openMobileNavbar();
        
        clickElement(homePage.aboutUsNavBarMenu);
    }

    @Then("the About Us page is displayed")
    public void verifyAboutUsIsDisplayed() throws PendingException {
        waitUntilFinishRedirectToURLContains(URLSlugs.ABOUTUS);
        //Verify About Us Page is displayed
        assertTrue(getDriver().getCurrentUrl().contains(URLSlugs.ABOUTUS));
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath("//li[.='ABOUT US']"));
    }

    @When("User clicks on Our Team tab")
    public void clickOnOurTeam() throws PendingException {
        clickOnFooterTab(aboutUsPage.ourTeamTab, aboutUsPage.ourTeamTabContent);
    }

    @When("User clicks on How we earn tab")
    public void clickOnHowWeEarn() throws PendingException {
        clickOnFooterTab(aboutUsPage.howWeEarnTab, aboutUsPage.howWeEarnTabContent);
    }

    @When("User clicks on Press tab")
    public void clickOnPress() throws PendingException {
        clickOnFooterTab(aboutUsPage.pressTab, aboutUsPage.pressTabContent);
    }

    @When("User clicks on Careers tab")
    public void clickOnCareers() throws PendingException {
        clickOnFooterTab(aboutUsPage.careerTab, aboutUsPage.careerTabContent);
    }

    @Then("the Our Team section in About Us page is displayed")
    public void verifyOurTeamNavigationPageIsDisplayed() throws PendingException {
        String expectedText = "";
        switch (globalManager.deployEnvironment) {
            case DEV:
                expectedText = "Moneymax is part of CompareAsiaGroup, an organization that operates online comparison platforms across Southeast Asia.";
                break;
            case STAGING:
                expectedText = "Moneymax is part of Hyphen Group, an organization that operates online comparison platforms across Greater Southeast Asia.";
                break;
            case PROD:
                expectedText = "Moneymax is part of Hyphen Group, a leading fintech company in Greater Southeast Asia.";
                break;
        }
        verifyAboutUsFooterNavigation(aboutUsPage.ourTeamTab, aboutUsPage.ourTeamTabContent, expectedText);
    }

    @Then("the How we earn section in About Us page is displayed")
    public void verifyHowWeEarnNavigationPageIsDisplayed() throws PendingException {
        verifyAboutUsFooterNavigation(aboutUsPage.howWeEarnTab, aboutUsPage.howWeEarnTabContent,
                "Our service is and will always be free for our users.");
    }

    @Then("the Press section in About Us page is displayed")
    public void verifyPressNavigationPageIsDisplayed() throws PendingException {
        verifyAboutUsFooterNavigation(aboutUsPage.pressTab, aboutUsPage.pressTabContent,
                null);
    }

    @Then("the Careers section in About Us page is displayed")
    public void verifyCareersNavigationPageIsDisplayed() throws PendingException {
        String expectedText = "Be part of the Moneymax Team!";;
        verifyAboutUsFooterNavigation(aboutUsPage.careerTab, aboutUsPage.careerTabContent,
                expectedText);
    }

    private void clickOnFooterTab(WebElement tab, WebElement tabContent) {
        assertTrue(getDriver().getCurrentUrl().contains(URLSlugs.ABOUTUS));
        clickElementUsingScript(tab);
        waitUntilElementVisible(tabContent);
        log.info("footer tab parent tag: "+tab.findElement(By.xpath("./..")).getTagName());
        log.info("parent content: "+tab.findElement(By.xpath("./..")).getText());
        log.info("parent class: "+tab.findElement(By.xpath("./..")).getAttribute("class"));
        waitUntilAttributeElementTobe(tab.findElement(By.xpath("./..")), "class", "active");
        waitUntilAttributeElementContains(tabContent, "class", "active");
    }

    private void verifyAboutUsFooterNavigation(WebElement tab, WebElement tabContent, String expectedHeaderText) {
        verifyPageUrl( URLSlugs.ABOUTUS, SeleniumUtil.VerifyMethod.SOFT);
        if (globalManager.display == DisplayType.MOBILE)
            scrollElementToBelowNavbarHeader(tab);
        else
            scrollElementToMiddle(tab);

        assertEquals(tab.findElement(By.xpath("./..")).getAttribute("class"), "active");
        assertTrue(tabContent.getAttribute("class").contains("active"));

        if (expectedHeaderText != null) {
            WebElement tabHeader = tabContent.findElement(By.tagName("h4"));
            seleniumUtil.waitFor(ExpectedConditions.textToBePresentInElement(tabHeader, expectedHeaderText));
            assertEquals(expectedHeaderText, tabHeader.getText());
        }

    }

}
