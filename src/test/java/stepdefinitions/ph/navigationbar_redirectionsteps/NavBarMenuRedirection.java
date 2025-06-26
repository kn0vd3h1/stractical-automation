package stepdefinitions.ph.navigationbar_redirectionsteps;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import org.openqa.selenium.WebElement;
import pageobjects.ph.PHHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.springframework.beans.factory.annotation.Autowired;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Slf4j
public class NavBarMenuRedirection extends AbstractSteps {
    PHHomePage homePage;

    @Autowired
    public NavBarMenuRedirection(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.homePage = loadPageComponent(PHHomePage.class);
    }

    @When("User hovers pointer over {string} vertical in the navigation bar menu")
    public void hoverPointerOverInTheNavbarMenu(String category) throws PendingException {
        homePage.hoverNavBarMenu(category);
    }

    @When("User clicks on Car Insurance dropdown option")
    public void clickCIDropDownMenu() throws PendingException {
        clickElement(homePage.CINavBarMenu);
    }

    @Then("the Car Insurance page is displayed")
    public void verifyCIPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI, SeleniumUtil.VerifyMethod.HARD);
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath("//a[@type='button' and contains(.,'Get a free quote')]"));
    }

    @Then("Click File a claim CI navigation bar sub-option")
    public void clickFileAClaimCISubMenu() throws PendingException{
        waitUntilElementClickable(homePage.CIClaimsSubMenu);
        homePage.CIClaimsSubMenu.click();
    }


    @When("User clicks on Credit Card dropdown option")
    public void clickCCDropDownMenu() throws PendingException {
        clickElement(homePage.CCDropDownMenu);
    }

    @Then("the Credit Card page is displayed")
    public void verifyCCPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CC, SeleniumUtil.VerifyMethod.HARD);
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath("//div[@id='list-data']"));
    }
    

    @When("User clicks on Personal Loans dropdown option")
    public void clickPLDropDownMenu() throws PendingException {
           clickElement(homePage.PLDropDownMenu);
    }

    @Then("the Personal Loans page is displayed")
    public void verifyPLPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.PL, SeleniumUtil.VerifyMethod.HARD);
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath("//span[.='Compare Personal Loans']"));
    }

    @Then("the Gadget Protect page is displayed")
    public void verifyGDPPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.GDP, SeleniumUtil.VerifyMethod.HARD);
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                "//div[@class='ctas_hero']/a[.=\"Let's Do It\"]" :
                "//div[@class='ctas_hero mmx-margin-top-1']//a[.=\"Let's Do It\"]"));
    }

    // Contact Us Navigation bar
    @When("Click on Talk To Us navigation bar menu")
    public void clicKTalkToUsNavBarMenu() throws PendingException, InterruptedException {
        homePage.hoverNavBarMenu("talkToUs");
        waitUntilElementVisible(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                "//ul[@class='dropdown-menu']" :
                "//div[@id='contact']"));
    }

    @Then("the Talk To Us Section is displayed")
    public void         verifyTalkToUsUsIsDisplayed() throws PendingException {
        String scheduleTime = "'9:00 AM - 6:00 PM'";

        if (globalManager.display == DisplayType.DESKTOP) {
            waitUntilElementVisible(By.xpath("//div[@data-hydrated='true']//span[contains(.,'Landline:')]"));
            waitUntilElementVisible(By.xpath("//div[@data-hydrated='true']//span[contains(.,'Globe:')]"));
            waitUntilElementVisible(By.xpath("//div[@data-hydrated='true']//span[contains(.,'Smart:')]"));
            waitUntilElementVisible(By.xpath("//div[.="+ scheduleTime +"]"));
        } else {
            waitUntilElementVisible(By.xpath("//div[@class='fixed inset-0 z-50 flex h-full w-full bg-black/50']"));
            waitUntilElementVisible(By.xpath("//div[@class='relative z-50 m-auto rounded-lg bg-white p-2 shadow']//span[contains(.,'Landline:')]"));
            waitUntilElementVisible(By.xpath("//div[@class='relative z-50 m-auto rounded-lg bg-white p-2 shadow']//span[contains(.,'Globe:')]"));
            waitUntilElementVisible(By.xpath("//div[@class='relative z-50 m-auto rounded-lg bg-white p-2 shadow']//span[contains(.,'Smart:')]"));
            waitUntilElementVisible(By.xpath("//div[@class='text-green-500']/div[.="+ scheduleTime +"]"));
        }

    }

    @When("Click on Get a quote submenu")
    public void clickOnGetAQuoteSubmenu() throws PendingException {
        WebElement clickTarget;
        String redirectUrl;
        clickTarget = getDriver().findElement(By.xpath("//label[@for='Car Insurance']/following-sibling::div//a[contains(.,'Get a Quote')]"));
        redirectUrl = clickTarget.getAttribute("href");

        clickElement(clickTarget);
        waitUntilFinishRedirectToURL(redirectUrl);
    }

}
