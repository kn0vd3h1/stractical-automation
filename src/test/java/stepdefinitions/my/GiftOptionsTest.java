package stepdefinitions.my;

import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.my.CCSubmitFormPage;
import pageobjects.my.CCResultPage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Slf4j
public class GiftOptionsTest extends AbstractSteps {

    @Autowired
    private CCResultPage ccResultPage;

    @Autowired
    private CCSubmitFormPage ccSubmitFormPage;

    @When("Select {string} radio button on Preferred Gift")
    public void selectRadioButtonOnPreferredGift(String giftOption) throws PendingException {
        assertTrue(ccSubmitFormPage.giftOptionView.isDisplayed());
        String escaper = giftOption.contains("\"")? "'" : "\"";
        clickElement(ccSubmitFormPage.giftOptionView.findElement(By.xpath("//li[contains(.,"+escaper+""+giftOption+""+escaper+")]")));
    }

    @When("Select any radio button on Preferred Gift")
    public void selectAnyRadioButtonOnPreferredGift() throws PendingException {
        assertTrue(ccSubmitFormPage.giftOptionView.isDisplayed());
        clickElement(ccSubmitFormPage.prefferedGiftOptions.get(0));
    }

    @When("Select {string} on the Credit History \\(> 12 months) form the CC Application form Step 2")
    public void selectOnTheCreditHistoryMonthsFormTheCCApplicationFormStep(String creditMoreThan12Month) throws PendingException {
        if (creditMoreThan12Month.equalsIgnoreCase("yes"))
            clickElement(ccSubmitFormPage.creditMoreThan12MonthYesBtn);
        else
            clickElement(ccSubmitFormPage.creditMoreThan12MonthNoBtn);
    }

    @When("Enter {string} on the question What is your monthly gross income in RM")
    public void enterOnTheQuestionWhatIsYourMonthlyGrossIncomeInRM(String income) throws PendingException {
        enterInputWithTextByElement(income, ccSubmitFormPage.incomeInput);
    }

    @Then("Verify the Preferred Gift radio button is displayed on the application form")
    public void verifyThePreferredGiftRadioButtonIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId(), SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        assertTrue(ccSubmitFormPage.giftOptionView.isDisplayed());
        assertTrue(ccSubmitFormPage.prefferedGiftLabel.isDisplayed());
        assertTrue(ccSubmitFormPage.prefferedGiftOptions.size() > 0);
        assertTrue(ccSubmitFormPage.prefferedGiftOptions.get(0).isDisplayed());
    }

    @Then("Verify the Preferred Gift radio button is not displayed on the the application form")
    public void verifyThePreferredGiftRadioButtonIsNotDisplayedOnTheTheApplicationForm() throws PendingException {
        verifyPageUrl(URLSlugs.CC_FUNNEL_PARTNER + getPartnerDataId(), SeleniumUtil.VerifyMethod.HARD);
        waitUntilElementVisible(ccSubmitFormPage.personalInfofFormView);
        assertFalse(ccSubmitFormPage.giftOptionView.isDisplayed());
    }

    @Then("Verify the Application success page is displayed")
    public void verifyTheApplicationSuccessPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CC_SUCCESS, SeleniumUtil.VerifyMethod.SOFT);
    }


}
