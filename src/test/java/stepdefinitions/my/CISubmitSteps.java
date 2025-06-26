package stepdefinitions.my;

import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.CIEntryPage;
import pageobjects.my.CIPartnerPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Slf4j
public class CISubmitSteps extends AbstractSteps {

    @Autowired
    private CIEntryPage ciEntryPage;

    @Autowired
    private CIPartnerPage ciPartnerPage;

    @When("Click on Apply Now button")
    public void clickOnApplyNowButton() throws PendingException {
        clickElement(ciEntryPage.getAllianceInsuranceApplyBtn());
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CI_APPLICATION + "?providerId=MY.CH.ALLZ.Allianz");
    }

    @When("Enter the CI application form: Full Name {string}, Phone Number {string}, Email {string}")
    public void enterTheCIApplicationFormFullNamePhoneNumberEmail(String fullName, String phoneNumber, String emailAddress) throws PendingException {
        waitUntilElementVisible(ciPartnerPage.piFormContainer);
        assertTrue(ciPartnerPage.piFormContainer.isDisplayed());

        enterInputWithTextByElement(fullName, ciPartnerPage.fullNameInput);
        enterInputWithTextByElement(phoneNumber, ciPartnerPage.phoneNumberInput);
        enterInputWithTextByElement(emailAddress, ciPartnerPage.emailInput);
    }

    @When("Click {string} on the question Do you want to include road tax")
    public void clickOnTheQuestionDoYouWantToIncludeRoadTax(String yesNo) throws PendingException {
        clickElement(yesNo.equalsIgnoreCase("yes") ? ciPartnerPage.roadTaxYesInput : ciPartnerPage.roadTaxNoInput);
    }

    @When("Select Subscribe to our weekly newsletter")
    public void selectSubscribeToOurWeeklyNewsletter() throws PendingException {
        seleniumUtil.checkCheckBoxElement(ciPartnerPage.subscribeCb, true);
    }

    @When("Click on Submit CTA")
    public void clickOnSubmitCTA() throws PendingException {
        clickElement(ciPartnerPage.submitBtn);
        waitUntilFinishRedirectToURLContains(getBaseUrl() + URLSlugs.CI_SUCCESS);
    }

    @Then("Verify the Thank you for applying page is displayed")
    public void verifyTheThankYouForApplyingPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI_SUCCESS, SeleniumUtil.VerifyMethod.SOFT);
    }


    @And("User enters application form with Postcode {string}")
    public void userEntersApplicationFormWithPostcode(String zipCode) throws PendingException {
        enterInputWithTextByElement(zipCode, ciPartnerPage.zipcodeInput);
    }
}
