package stepdefinitions.my;

import enums.DeploymentType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.CIEntryPage;
import pageobjects.my.CIPartnerPage;
import pageobjects.my.MYHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.testng.Assert.*;

@Slf4j
public class CIPageTest extends AbstractSteps {

    private MYHomePage myHomePage;

    @Autowired
    private CIEntryPage ciEntryPage;

    @Autowired
    private CIPartnerPage ciPartnerPage;

    @Autowired
    public CIPageTest(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.myHomePage = loadPageComponent(MYHomePage.class);
    }

    @Given("Open Car Insurance page")
    public void openCarInsurancePage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.CI);
//        if(globalManager.deployEnvironment == DeploymentType.PROD) {
//            seleniumUtil.waitUntilElementVisible(By.xpath("//div[contains(@class,'surveyContainer')]//button[contains(@class,'openStateToggle')]"));
//            myHomePage.closeSurveyOnly();
//        }
    }

    @When("Visits CI page url {string}")
    public void visitsCIPageUrl(String url) throws PendingException {
        navigateInto(getBaseUrl() + url);
        waitUntilElementVisible(ciEntryPage.bannerTitle);
    }

    @When("Click top Allianz icon and scroll into Car Insurance provider results section")
    public void scrollIntoCarInsuranceProviderResultsSection() throws PendingException {
        scrollElementToBelowNavbarHeader(getDriver().findElement(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]")));
//        clickElement(ciEntryPage.ciProviderResultSectionAllianz);
        seleniumUtil.waitUntilElementAppearOnViewPort(getDriver().findElement(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]")));
        waitUntilElementVisible(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]"));
        myHomePage.closeSurveyOnly();
    }

    @When("Click Apply Now CTA on Allianz Comprehensive Motor Insurance")
    public void clickApplyNowCTAOnAllianzComprehensiveMotorInsurance() throws PendingException {
        clickElement(getElement(By.xpath(
                (isDesktop()) ?
                "//div[@id='allianz-apply-now']" :
                "//div[@id='allianz-apply-now-mobile']")));
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CI_APPLICATION + "?providerId=MY.CH.ALLZ.Allianz");
    }

    @When("Scroll into Any questions section")
    public void scrollIntoAnyQuestionsSection() throws PendingException {
        scrollElementToBelowNavbarHeader(ciEntryPage.contactUsView);
//        waitUntilElementScrolledToNavbarGetSpecificYOffset(ciEntryPage.contactUsView, 10);
        myHomePage.closeSurveyOnly();
    }

    @When("Click on Call center button")
    public void clickOnCallCenterButton() throws PendingException {
        clickElement(ciEntryPage.callUsBtn);
    }

    @When("Scroll into FAQ section")
    public void scrollIntoFAQSection() throws PendingException {
        scrollElementToMiddle(ciEntryPage.getFaqLabel());
    }

    @When("Click on any question")
    public void clickOnAnyQuestion() throws PendingException {
        if(globalManager.deployEnvironment == DeploymentType.PROD) {
            clickElement(ciEntryPage.getFaqLabel());
            waitUntilAttributeElementContains(ciEntryPage.getFaqLabel(), "aria-expanded", "true");
        } else {
            assertTrue(ciEntryPage.productFaqs.size() > 0);

            clickElement(ciEntryPage.getFirstFaq());
            waitUntilAttributeElementContains(ciEntryPage.getFirstFaqContent(), "class", "in");
        }
    }

    @Then("Verify the Car Insurance page is displayed with title {string}")
    public void verifyTheCarInsurancePageIsDisplayedWithTitle(String title) throws PendingException {
        verifyPageUrl(URLSlugs.CI, SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ciEntryPage.bannerTitle);
        assertEquals(title, ciEntryPage.bannerTitle.getText());
    }

    @Then("Verify the Car Insurance Application page is displayed")
    public void verifyTheCarInsuranceApplicationPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI_APPLICATION + "?providerId=", SeleniumUtil.VerifyMethod.SOFT);
        waitUntilElementVisible(ciPartnerPage.piFormContainer);
        assertTrue(ciPartnerPage.piFormContainer.isDisplayed());
    }

    @Then("Verify the Allianz logo are shown")
    public void verifyTheAllianzLogoAreShown() throws PendingException {
        assertTrue(ciPartnerPage.getLogoImg().isDisplayed());
        assertTrue(ciPartnerPage.getLogoImg().getAttribute("src").toLowerCase().contains("allianz"));
    }

    @Then("Verify the Logo, Title, and Apply Now CTA are shown")
    public void verifyTheLogoTitleAndApplyNowCTAAreShown() throws PendingException {
        assertTrue(ciEntryPage.allianceInsuranceLogo.isDisplayed());
        assertTrue(ciEntryPage.getAllianceInsuranceApplyBtn().isDisplayed());
        assertTrue(ciEntryPage.allianceInsuranceTitle.isDisplayed());
    }

    @Then("Verify the car insurance provider information is correct:")
    public void verifyTheCarInsuranceProviderInformationIsCorrect(DataTable infoList) throws PendingException {
        Map<String, WebElement> elementInfoMap = Map.ofEntries(
                Map.entry("Additional Free Driver", ciEntryPage.getCiCriteriaDriverAllianz()),
                Map.entry("Unlimited Towing", ciEntryPage.getCiCriteriaTowingAllianz()),
                Map.entry("Why Allianz", ciEntryPage.getCiCriteriaPayoutAllianz())
        );
        infoList.asList().forEach(info -> {
            log.info("verifying {}...", info);
            if (elementInfoMap.get(info) != null) {
                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
                assertTrue(elementInfoMap.get(info).isDisplayed());
                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
            }
        });
    }

    @Then("Ensure and verify Policy details button are clickable")
    public void ensureAndVerifyPolicyDetailsButtonAreClickable() throws PendingException {
        ensureAndVerifyElementClickable(ciEntryPage.policyDetailsLabelAllianz);
    }

    @Then("Ensure and verify Product disclosure button are clickable")
    public void ensureAndVerifyProductDisclosureButtonAreClickable() throws PendingException {
        ensureAndVerifyElementClickable(ciEntryPage.productDisclosureLabelAllianz);
    }

    private void ensureAndVerifyElementClickable(WebElement element) throws PendingException {
        assertTrue(element.isDisplayed());
        assertTrue(element.isEnabled());
        waitUntilElementClickable(element);
    }

    @Then("Ensure Call center button behaves as telephone link")
    public void ensureAndVerifyTheCallCenterButtonAreClickableAndMessageToOpenPickAnAppAreShown() throws PendingException {
        assertTrue(ciEntryPage.callUsBtn.getAttribute("href").startsWith("tel:"));
    }

    @Then("Verify the Answers to the Questions will appear")
    public void verifyTheAnswersToTheQuestionsWillAppear() throws PendingException {
        assertTrue(ciEntryPage.getFirstFaqContent().isDisplayed());
    }

    @When("Navigate to CI CTA button, verify NEW icon is display")
    public void navigateToCICTAButtonVerifyNEWIconIsDisplay() throws PendingException {
        waitUntilElementVisible(ciEntryPage.iconNewCTAButtonCI);
        assertTrue(ciEntryPage.iconNewCTAButtonCI.isDisplayed());
    }

    @And("click view more to expand and verify details")
    public void clickViewMoreToExpandAndVerifyDetails(DataTable infoList) throws PendingException {
        clickElement(ciEntryPage.getViewMoreAllianz());
        assertTrue(ciEntryPage.detailViewMoreAllianzCI.isDisplayed());
//        Map<String, WebElement> elementInfoMap = Map.ofEntries(
//                Map.entry("Additional Free Driver", ciEntryPage.getCiCriteriaDriver()),
//                Map.entry("Free Towing", ciEntryPage.getCiCriteriaTowing()),
//                Map.entry("Special USP title", ciEntryPage.getCiCriteriaPayout())
//        );
//        infoList.asList().forEach(info -> {
//            log.info("verifying {}...", info);
//            if (elementInfoMap.get(info) != null) {
//                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
//                assertTrue(elementInfoMap.get(info).isDisplayed());
//                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
//            }
//        });

    }

    @Then("Verify the redirection to provider page URL")
    public void verifyTheRedirectionToProviderPageURL() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        getDriver().switchTo().window(tabHandles.get(1));
        assertNotEquals(0, tabHandles.size());
//        waitUntilFinishRedirectToURLContains(URLSlugs.PARTNER_PRODUCT_REDIRECT);
//        verifyPageUrl(URLSlugs.PARTNER_PRODUCT_REDIRECT, SeleniumUtil.VerifyMethod.SOFT);
    }

    @And("verify Add ons")
    public void verifyAddOns(DataTable infoList) throws PendingException {
        Map<String, WebElement> elementInfoMap = Map.ofEntries(
                Map.entry("Add Ons", ciEntryPage.txtAdsOnAllianz),
                Map.entry("E-Hailing cover (1 year coverage for e-hailing activities such as Grab).", ciEntryPage.txtHailingCoverAllianz),
                Map.entry("Flood.", ciEntryPage.txtFloodAllianz),
                Map.entry("Windscreen damage.", ciEntryPage.txtWindscreenAllianz),
                Map.entry("Enhanced Road Warrior (covers extra PA, unlimited towing, compassionate cover).", ciEntryPage.txtEnhancedRoadAllianz),
                Map.entry("Compensation for Assessed Repair Time (covers loss of use of the vehicle).", ciEntryPage.txtCompensationAllianz),
                Map.entry("Legal liabilities to passengers (covers against legal liabilities sought by passenger against you in the event of an accident due to your negligence).", ciEntryPage.txtLegalCoversAllianz),
                Map.entry("Legal liabilities of passengers (protects against third party claims against you for the action of passengers).", ciEntryPage.txtLegalProtectsAllianz)
        );
        infoList.asList().forEach(info -> {
            log.info("verifying {}...", info);
            if (elementInfoMap.get(info) != null) {
                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
                assertTrue(elementInfoMap.get(info).isDisplayed());
                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
            }
        });
    }

    @When("Click top Zurich icon and scroll into Car Insurance provider results section")
    public void clickTopZurichIconAndScrollIntoCarInsuranceProviderResultsSection() throws PendingException {
        scrollElementToBelowNavbarHeader(getDriver().findElement(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]")));
//        clickElement(ciEntryPage.ciProviderResultSectionZurich);
        seleniumUtil.waitUntilElementAppearOnViewPort(getDriver().findElement(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]")));
        waitUntilElementVisible(By.xpath("//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]"));
        myHomePage.closeSurveyOnly();
    }

    @And("Click Apply Now CTA on Zurich Comprehensive Motor Takaful")
    public void clickApplyNowCTAOnZurichComprehensiveMotorTakaful() throws PendingException {
        clickElement(getElement(By.xpath(
                (isDesktop()) ?
                        "//div[@id='zurich-apply-now']" :
                        "//div[@id='zurich-apply-now-mobile']")));
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CI_APPLICATION + "?providerId=MY.CH.ZURT.ZurichGeneralTakaful");
    }

    @And("Verify the Zurich car insurance provider information is correct:")
    public void verifyTheZurichCarInsuranceProviderInformationIsCorrect(DataTable infoList) throws PendingException {
        Map<String, WebElement> elementInfoMap = Map.ofEntries(
                Map.entry("Unlimited", ciEntryPage.getCiCriteriaDriverZurich()),
                Map.entry("Up to 150km", ciEntryPage.getCiCriteriaTowingZurich()),
                Map.entry("Free 24 hour Claim Assistance", ciEntryPage.getCiCriteriaPayoutZurich())
        );
        infoList.asList().forEach(info -> {
            log.info("verifying {}...", info);
            if (elementInfoMap.get(info) != null) {
                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
                assertTrue(elementInfoMap.get(info).isDisplayed());
                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
            }
        });
    }

    @And("click view more Zurich to expand and verify details")
    public void clickViewMoreZurichToExpandAndVerifyDetails(DataTable infoList) throws PendingException {
        clickElement(ciEntryPage.getViewMoreZurich());
        assertTrue(ciEntryPage.detailViewMoreZurichCI.isDisplayed());
//        Map<String, WebElement> elementInfoMap = Map.ofEntries(
//                Map.entry("Additional Free Driver", ciEntryPage.getCiCriteriaDriver()),
//                Map.entry("Free Towing", ciEntryPage.getCiCriteriaTowing()),
//                Map.entry("Special USP title", ciEntryPage.getCiCriteriaPayout())
//        );
//        infoList.asList().forEach(info -> {
//            log.info("verifying {}...", info);
//            if (elementInfoMap.get(info) != null) {
//                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
//                assertTrue(elementInfoMap.get(info).isDisplayed());
//                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
//            }
//        });
    }

    @And("verify Add ons Zurich")
    public void verifyAddOnsZurich(DataTable infoList) throws PendingException {
        Map<String, WebElement> elementInfoMap = Map.ofEntries(
                Map.entry("Add Ons", ciEntryPage.txtAdsOnZurich),
                Map.entry("Windscreen damage.", ciEntryPage.txtWindscreenZurich),
                Map.entry("Passenger Liability Cover.", ciEntryPage.txtPassengerZurich),
                Map.entry("Damage arising from flood and landslide.", ciEntryPage.txtDamageFloodZurich),
                Map.entry("Damage arising from strike, riot and civil commotion.", ciEntryPage.txtDamageStrikeZurich),
                Map.entry("Key replacement.", ciEntryPage.txtKeyReplacementZurich),
                Map.entry("Temporary courtesy car cover.", ciEntryPage.txtTemporaryZurich),
                Map.entry("Waiver of betterment.", ciEntryPage.txtWaiverZurich),
                Map.entry("This list is non-exhaustive. Please refer to the certificate contract for full list of coverage and optional benefits available under this certificate.", ciEntryPage.txtThisListZurich)
        );
        infoList.asList().forEach(info -> {
            log.info("verifying {}...", info);
            if (elementInfoMap.get(info) != null) {
                log.info("element text: {}", elementInfoMap.get(info).getText().trim());
                assertTrue(elementInfoMap.get(info).isDisplayed());
                assertTrue(elementInfoMap.get(info).getText().trim().equalsIgnoreCase(info));
            }
        });
    }

    @And("Ensure and verify Private car certification button are clickable")
    public void ensureAndVerifyPrivateCarCertificationButtonAreClickable() throws PendingException {
        ensureAndVerifyElementClickable(ciEntryPage.policyDetailsLabelZurich);
    }

    @And("Ensure and verify Zurich Product disclosure button are clickable")
    public void ensureAndVerifyZurichProductDisclosureButtonAreClickable() throws PendingException {
        ensureAndVerifyElementClickable(ciEntryPage.productDisclosureLabelZurich);
    }
}
