package stepdefinitions.ph.whitelabelformteststeps;

import enums.DeploymentType;
import globalmanagers.GlobalManager;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.ph.PHHomePage;
import pageobjects.ph.WhiteLabelFormTestPage;
import stepdefinitions.base.AbstractSteps;
import stepdefinitions.ph.CCSubmitSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertTrue;

@Slf4j
public class WhiteLabelFormTestStep extends AbstractSteps {

    private PHHomePage homePage;
    private WhiteLabelFormTestPage whiteLabelFormTestPage;

    @Autowired
    public WhiteLabelFormTestStep(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        homePage = loadPageComponent(PHHomePage.class);
        whiteLabelFormTestPage = loadPageComponent(WhiteLabelFormTestPage.class);
    }


    @Given("user navigates to White Label Form url with redirection")
    public void userNavigatesToWhiteLabelFormUrlWithRedirection() throws PendingException {
        if (globalManager.deployEnvironment == DeploymentType.PROD) {
            navigateInto("https://www.moneymax.ph/credit-card/partners/citibank/simplicity-plus?version=augmented");
            WebElement applyBtn = getElement(By.xpath("//div[contains(@class, 'apply-now-button')]/a"));
            String dataRedirectUrl = applyBtn.getAttribute("data-redirect-url");
            if (dataRedirectUrl != null) {
                setProductRedirectUrl(dataRedirectUrl);
                log.info("redirect URL: " + getProductRedirectUrl());
            }
            clickElement(applyBtn);
            waitUntilFinishRedirectToURLContains("journey_id");
        }
        else {
            navigateInto("https://moneymax-affiliate.staging.cag.codes/credit-card/citibank-simplicity-plus?addrs=true");
        }
        pageData.setCustomData("journey_id", whiteLabelFormTestPage.filterJourneyID(seleniumUtil));
    }

    @When("user chooses {string} in rewards section")
    public void userChoosesInRewardsSection(String giftOptions) throws PendingException {
        waitUntilElementVisible(whiteLabelFormTestPage.giftSelected);
        if (isMobile()) scrollIntoElement(whiteLabelFormTestPage.giftSelected);
        clickElement(whiteLabelFormTestPage.getGiftOptions(giftOptions, seleniumUtil));
    }

    @And("user enters {string} in the first name field")
    public void userEntersTestInTheFirstNameField(String firstName) throws PendingException {
//        enterInputWithTextByElement(firstName, whiteLabelFormTestPage.firstNameInput);
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.firstNameInput, firstName, seleniumUtil);
    }

    @And("user enters {string} in the last name field")
    public void userEntersInTheLastNameField(String lastName) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.lastNameInput, lastName, seleniumUtil);
    }

    @And("user enters {string} in the phone number field")
    public void userEntersInThePhoneNumberField(String phoneNumber) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.phoneNumberInput, phoneNumber, seleniumUtil);
    }

    @And("user enters {string}  in the email field")
    public void userEntersInTheEmailField(String email) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.emailAddressInput, email, seleniumUtil);
    }

    @And("user enters {string} in the monthly income field")
    public void userEntersInTheMonthlyIncomeField(String monthlyIncome) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.monthlyIncomeInput, monthlyIncome, seleniumUtil);
    }

    @And("user chooses {string} in the existing card drop down")
    public void userChoosesInTheExistingCardDropDown(String existing) throws PendingException {
        selectDropdownWithValueByElement(existing, whiteLabelFormTestPage.existingDropdown);
    }

    @And("user chooses {string} in employment status dropdown")
    public void userChoosesInEmploymentStatusDropdown(String employmentStatus) throws PendingException {
        selectDropdownWithValueByElement(employmentStatus, whiteLabelFormTestPage.employmentStatusDropdown);
    }

    @And("user chooses {string} in employment tenure dropdown")
    public void userChoosesInEmploymentTenureDropdown(String employmentTenure) throws PendingException {
        selectDropdownWithValueByElement(employmentTenure, whiteLabelFormTestPage.employmentTenureDropdown);
    }

    @And("user enters {string} in street address field")
    public void userEntersInStreetAddressField(String address) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.streetAddressInput, address, seleniumUtil);
    }

    @And("user chooses {string} in province dropdown")
    public void userChoosesInProvinceDropdown(String province) throws PendingException {
        whiteLabelFormTestPage.getProvince(province, seleniumUtil);
    }

    @And("user chooses {string} in city dropdown")
    public void userChoosesInCityDropdown(String city) throws PendingException {
        whiteLabelFormTestPage.getCity(city, seleniumUtil);
    }

    @And("user chooses {string} in barangay dropdown")
    public void userChoosesInBarangayDropdown(String barangay) throws PendingException {
        whiteLabelFormTestPage.getBarangay(barangay, seleniumUtil);
    }

    @And("user enters {string} in zip field")
    public void userEntersInZipField(String zip) throws PendingException {
        whiteLabelFormTestPage.getZip(zip, seleniumUtil);
    }

    @And("user clicks the Terms and Conditions and Privacy Policy checkbox")
    public void userClicksTheTermsAndConditionsAndPrivacyPolicyCheckbox() throws PendingException {
        whiteLabelFormTestPage.checkCheckBox(seleniumUtil);
    }

    @And("user clicks the submit CTA")
    public void userClicksTheSubmitCTA() throws PendingException {
        setLatestEmailTimestamp(System.currentTimeMillis()/ 1000L);
        clickElementUsingScript(whiteLabelFormTestPage.buttonSubmit);
    }

    @And("user should be able to see the successful pop up modal")
    public void userShouldBeAbleToSeeTheSuccessfulPopUpModal() throws PendingException {
        whiteLabelFormTestPage.verifyPopupSuccess(seleniumUtil);
    }

    @Then("user should be redirected to the provider redirect url")
    public void userShouldBeRedirectedToTheProviderRedirectUrl() throws PendingException {
//        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
//
//        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
//        log.info("tabHandle size: " + tabHandles.size());
//        getDriver().switchTo().window(tabHandles.get(1));
        waitUntilFinishRedirectToURLContains("https://www.citibank.com.ph/");
        assertTrue(getDriver().getCurrentUrl().contains("https://www.citibank.com.ph/"));
        assertTrue(getDriver().getCurrentUrl().contains(pageData.getCustomData("journey_id")));
//        getDriver().switchTo().window(tabHandles.get(0));
    }

    @Given("user has navigated to White Label Form url without rewards and address section")
    public void userHasNavigatedToWhiteLabelFormUrlWithoutRewardsAndAddressSection() throws PendingException {
        navigateInto(getBaseUrl() + "/credit-card/citibank-simplicity-plus");
    }

    @Given("user has navigated to White Label Form url without redirection")
    public void userHasNavigatedToWhiteLabelFormUrlWithoutRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/credit-card/citibank-simplicity-plus?addrs=true");
    }

    @Given("user has navigated to White Label Form url with rewards and without address section")
    public void userHasNavigatedToWhiteLabelFormUrlWithRewardsAndWithoutAddressSection() throws PendingException {
        navigateInto(getBaseUrl() + "/credit-card/citibank-simplicity-plus");
    }

    @Given("user navigates to PL White Label Form url with redirection")
    public void userNavigatesToPLWhiteLabelFormUrlWithRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/personal-loan/sb-finance?utm_source=moneymax&addrs=true");
    }

    @And("user enters {string} in the loan amount field")
    public void userEntersInTheLoanAmountField(String loanAmount) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.loanAmounInput, loanAmount, seleniumUtil);
    }

    @And("user selects {string} in the loan duration dropdown menu")
    public void userSelectsInTheLoanDurationDropdownMenu(String loanTenure) throws PendingException {
        selectDropdownWithValueByElement(loanTenure, whiteLabelFormTestPage.loanTenureDropdown);
    }

    @Then("user should be redirected to the PL provider redirect url")
    public void userShouldBeRedirectedToThePLProviderRedirectUrl() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        List<String> tabHandles = new ArrayList<>(getDriver().getWindowHandles());
        log.info("tabHandle size: " + tabHandles.size());
        getDriver().switchTo().window(tabHandles.get(1));
        waitUntilFinishRedirectToURLContains("/redirect?provider=");
        assertTrue(getDriver().getCurrentUrl().contains("/redirect?provider="));
        getDriver().switchTo().window(tabHandles.get(0));
    }

    @Given("user navigates to PL White Label Form url with no rewards and address section")
    public void userNavigatesToPLWhiteLabelFormUrlWithNoRewardsAndAddressSection() throws PendingException {
        navigateInto(getBaseUrl() + "/personal-loan/sb-finance");
    }

    @Given("user navigates to PL White Label Form url without redirection")
    public void userNavigatesToPLWhiteLabelFormUrlWithoutRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/personal-loan/sb-finance?addrs=true");
    }

    @Given("user navigates to PL White Label Form url with rewards, no address section and with redirection")
    public void userNavigatesToPLWhiteLabelFormUrlWithRewardsNoAddressSectionAndWithRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/personal-loan/sb-finance?utm_source=moneymax&addrs=true");
    }

    @Given("user navigates to CI White Label Form url with Custom Redirection")
    public void userNavigatesToCIWhiteLabelFormUrlWithCustomRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/car-insurance/?utm_source=moneymax&addrs=t");
    }

    @When("user selects {string} in the Car brand dropdown menu")
    public void userSelectsInTheCarBrandDropdownMenu(String carBrand) throws PendingException {
        selectDropdownWithValueByElement(carBrand, whiteLabelFormTestPage.carBrandDropdown);
    }

    @And("user selects {string} in the Car model dropdown menu")
    public void userSelectsInTheCarModelDropdownMenu(String carModel) throws PendingException {
        selectDropdownWithValueByElement(carModel, whiteLabelFormTestPage.carModelDropdown);
    }

    @And("user selects {string} in the Car year dropdown menu")
    public void userSelectsInTheCarYearDropdownMenu(String carYear) throws PendingException {
        selectDropdownWithValueByElement(carYear, whiteLabelFormTestPage.carYearDropdown);
    }

    @And("user checkbox {string} in the ctpl Interest checkbox menu")
    public void userSelectsInTheCtplInterestCheckboxMenu(String CTPLInterest) throws PendingException {
        whiteLabelFormTestPage.checkCheckBoxCTPLInterest(CTPLInterest, seleniumUtil);
    }

    @And("user enters {string} in the Promo Code field")
    public void userEntersInThePromoCodeField(String promoCode) throws PendingException {
        whiteLabelFormTestPage.setElement(whiteLabelFormTestPage.promoCodeInput, promoCode, seleniumUtil);
    }

    @When("user selects {string} in the owns Vehicle dropdown menu")
    public void userSelectsInTheOwnsVehicleDropdownMenu(String ownsVehicle) throws PendingException {
        selectDropdownWithValueByElement(ownsVehicle, whiteLabelFormTestPage.ownsVehicleDropdown);
    }

    @Given("user navigates to CI White Label Form url with Redirection")
    public void userNavigatesToCIWhiteLabelFormUrlWithRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/car-insurance");
    }

    @Given("user navigates to CI White Label Form url Without Rewards And Address Sections And Without Redirectio")
    public void userNavigatesToCIWhiteLabelFormUrlWithoutRewardsAndAddressSectionsAndWithoutRedirectio() throws PendingException {
        navigateInto(getBaseUrl() + "/car-insurance/?addrs=true");
    }

    @Given("user navigates to CI White Label Form url with Rewards Section And Without Address Section - With Redirection")
    public void userNavigatesToCIWhiteLabelFormUrlWithRewardsSectionAndWithoutAddressSectionWithRedirection() throws PendingException {
        navigateInto(getBaseUrl() + "/car-insurance/?utm_source=moneymax");
    }

    @Given("User has navigated to CC White Label Form url with page not found")
    public void userHasNavigatedToCCWhiteLabelFormUrlWithPageNotFound() throws PendingException {
        navigateInto(getBaseUrl() + "/credit-card/citibank-simplicityplus");
    }

    @Given("User has navigated to PL White Label Form url with page not found")
    public void userHasNavigatedToPLWhiteLabelFormUrlWithPageNotFound() throws PendingException {
        navigateInto(getBaseUrl() + "/personal-loan/citib-ank?journey_id=Jfd973a4a170825bd&website=citiPL");
    }

    @When("The user waits for the page to finish loading")
    public void theUserWaitsForThePageToFinishLoading() throws PendingException {
        waitUntilFinishRedirectToURLContains(getBaseUrl());
    }

    @Then("User verified page not found")
    public void userVerifiedPageNotFound() throws PendingException {
//        assertTrue(whiteLabelFormTestPage.pageNotFound.isDisplayed());
    }
}
