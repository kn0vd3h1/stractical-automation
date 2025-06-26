package pageobjects.ph;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pageobjects.base.HomePageView;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import static org.testng.Assert.assertTrue;

public class WhiteLabelFormTestPage {
    @FindBy(how = How.ID, using = "first_name")
    public WebElement firstNameInput;
    @FindBy(how = How.ID, using = "last_name")
    public WebElement lastNameInput;
    @FindBy(how = How.ID, using = "phone_number")
    public WebElement phoneNumberInput;
    @FindBy(how = How.ID, using = "alt_phone_number")
    public WebElement alternativePhoneNumberInput;
    @FindBy(how = How.ID, using = "email")
    public WebElement emailAddressInput;
    @FindBy(how = How.ID, using = "monthly_income")
    public WebElement monthlyIncomeInput;
    @FindBy(how = How.ID, using = "active_card")
    public WebElement existingDropdown;
    @FindBy(how = How.ID, using = "employment_type")
    public WebElement employmentStatusDropdown;
    @FindBy(how = How.ID, using = "employment_tenure")
    public WebElement employmentTenureDropdown;
    @FindBy(how = How.ID, using = "address")
    public WebElement streetAddressInput;
    @FindBy(how = How.ID, using = "terms")
    public WebElement checkBoxTerm;
    @FindBy(how = How.XPATH, using = "//div[@class='form-checkbox  custom-control custom-checkbox']/label[@class='custom-control-label']")
    public WebElement checkBoxTermClick;
    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-success btn-block btn-lg']")
    public WebElement buttonSubmit;
    @FindBy(how = How.XPATH, using = "//div[@class='fade modal show']")
    public WebElement popupSuccess;
    @FindBy(how = How.XPATH, using = "//p[@class='modal-success-header']")
    public WebElement txtPopupSuccess;
    @FindBy(how = How.XPATH, using = "//div[@class='gift-table']")
    public WebElement giftSelected;

    // pro
    @FindBy(how = How.XPATH, using = "//div[@id='province']//div[@class=' css-1hwfws3']")
    public WebElement dropdownIconLocator;
    @FindBy(how = How.XPATH, using = "//div[@id='province']//div[contains(@class,'css-1ea1l93-menu')]")
    public WebElement cityListPopupXpath;

    // personal loan
    @FindBy(how = How.ID, using = "loan_amount")
    public WebElement loanAmounInput;
    @FindBy(how = How.ID, using = "loan_tenure")
    public WebElement loanTenureDropdown;

    // car insurance
    @FindBy(how = How.ID, using = "owns_vehicle")
    public WebElement ownsVehicleDropdown;
    @FindBy(how = How.ID, using = "car_brand")
    public WebElement carBrandDropdown;
    @FindBy(how = How.ID, using = "car_model")
    public WebElement carModelDropdown;
    @FindBy(how = How.ID, using = "car_year")
    public WebElement carYearDropdown;
    @FindBy(how = How.ID, using = "promo_code")
    public WebElement promoCodeInput;
    @FindBy(how = How.ID, using = "comprehensive_car")
    public WebElement comprehensiveCarCheckbox;
    @FindBy(how = How.XPATH, using = "//div[@class='text-center jumbotron']")
    public WebElement pageNotFound;


    public WebElement getGiftOptions(String data, SeleniumUtil seleniumUtil) {
//        String radioButton = data.equals("Option 1") ? "Gift Option Custom 1" : "Gift Option Custom 2";
        return seleniumUtil.getElement(By.xpath("//div[@class='gift-table']//div[@class='gift-opt-checkbox']/following-sibling::div[contains(., '"+ data +"')]"));
    }

    public void getProvince(String data, SeleniumUtil seleniumUtil) {

        //click the dropdown button to display city list as popup
        streetAddressInput.sendKeys(Keys.TAB + data + Keys.ENTER);
//        seleniumUtil.clickElement(dropdownIconLocator);
//        seleniumUtil.enterInputWithTextByLocator(data, By.xpath("//div[@id='province']//div[@class=' css-1wa3eu0-placeholder']"), false, false);

        //wait for the city list popup
//        seleniumUtil.waitUntilElementVisible(cityListPopupXpath);
//
//        //select value based on @param destination
//        seleniumUtil.clickElement(cityListPopupXpath.findElement(By.xpath("/descendant::div[. = '" + data + "']")));
//        streetAddressInput.sendKeys(Keys.TAB + );
    }

    public void getCity(String data, SeleniumUtil seleniumUtil) {

        //click the dropdown button to display city list as popup
        streetAddressInput.sendKeys("" + Keys.TAB + Keys.TAB + data + Keys.ENTER);
//        streetAddressInput.sendKeys(Keys.TAB);
//        seleniumUtil.getElement(By.xpath("//div[@id='province']//div[@class=' css-1hwfws3']")).sendKeys(Keys.TAB);
//        seleniumUtil.clickElement(seleniumUtil.getElement(By.xpath("//div[@id='city']//div[@class=' css-1hwfws3']")));
//        seleniumUtil.enterInputWithTextByLocator(data, By.xpath("//div[@id='province']//div[@class=' css-1wa3eu0-placeholder']"), false, false);

//        //wait for the city list popup
//        seleniumUtil.waitUntilElementVisible(cityListPopupXpath);
//
//        //select value based on @param destination
//        seleniumUtil.clickElement(cityListPopupXpath.findElement(By.xpath("/descendant::div[. = '" + data + "']")));
//        streetAddressInput.sendKeys(Keys.TAB + );
    }

    public void getBarangay(String data, SeleniumUtil seleniumUtil) {

        //click the dropdown button to display city list as popup
        streetAddressInput.sendKeys("" + Keys.TAB + Keys.TAB + Keys.TAB + data + Keys.ENTER);
//        streetAddressInput.sendKeys(Keys.TAB);
//        seleniumUtil.getElement(By.xpath("//div[@id='province']//div[@class=' css-1hwfws3']")).sendKeys(Keys.TAB);
//        seleniumUtil.clickElement(seleniumUtil.getElement(By.xpath("//div[@id='city']//div[@class=' css-1hwfws3']")));
//        seleniumUtil.enterInputWithTextByLocator(data, By.xpath("//div[@id='province']//div[@class=' css-1wa3eu0-placeholder']"), false, false);

//        //wait for the city list popup
//        seleniumUtil.waitUntilElementVisible(cityListPopupXpath);
//
//        //select value based on @param destination
//        seleniumUtil.clickElement(cityListPopupXpath.findElement(By.xpath("/descendant::div[. = '" + data + "']")));
//        streetAddressInput.sendKeys(Keys.TAB + );
    }

    public void getZip(String data, SeleniumUtil seleniumUtil) {

        //click the dropdown button to display city list as popup
        streetAddressInput.sendKeys("" + Keys.TAB + Keys.TAB + Keys.TAB + Keys.TAB + data + Keys.ENTER);
//        streetAddressInput.sendKeys(Keys.TAB);
//        seleniumUtil.getElement(By.xpath("//div[@id='province']//div[@class=' css-1hwfws3']")).sendKeys(Keys.TAB);
//        seleniumUtil.clickElement(seleniumUtil.getElement(By.xpath("//div[@id='city']//div[@class=' css-1hwfws3']")));
//        seleniumUtil.enterInputWithTextByLocator(data, By.xpath("//div[@id='province']//div[@class=' css-1wa3eu0-placeholder']"), false, false);

//        //wait for the city list popup
//        seleniumUtil.waitUntilElementVisible(cityListPopupXpath);
//
//        //select value based on @param destination
//        seleniumUtil.clickElement(cityListPopupXpath.findElement(By.xpath("/descendant::div[. = '" + data + "']")));
//        streetAddressInput.sendKeys(Keys.TAB + );
    }

    public void checkCheckBox(SeleniumUtil seleniumUtil) {
        seleniumUtil.clickElementUsingScript(checkBoxTermClick);
        seleniumUtil.waitFor(ExpectedConditions.elementSelectionStateToBe(checkBoxTerm, true));
        assertTrue(checkBoxTerm.isSelected());

    }

    public void checkCheckBoxCTPLInterest(String CTPLInterest, SeleniumUtil seleniumUtil) {
        seleniumUtil.clickElementUsingScript(seleniumUtil.getElement(By.xpath("//label[.='"+ CTPLInterest +"']")));
        seleniumUtil.waitFor(ExpectedConditions.elementSelectionStateToBe(comprehensiveCarCheckbox, true));
        assertTrue(comprehensiveCarCheckbox.isSelected());

    }

    public void verifyPopupSuccess(SeleniumUtil seleniumUtil) {
        seleniumUtil.waitUntilElementVisible(popupSuccess);
        assertTrue(popupSuccess.isDisplayed());
        assertTrue(txtPopupSuccess.getText().contains("Thank you for applying via Moneymax!"));
    }

    public void setElement(WebElement element, String elementVal, SeleniumUtil seleniumUtil) {
        seleniumUtil.waitFor(ExpectedConditions.elementToBeClickable(element));
        retryingFindClick(element, seleniumUtil);
        element.clear();
        String value = element.getAttribute("value");
        if (value != null && !value.isEmpty()) {
            System.out.println("input has existing value: " + value);
            element.clear();
            value = element.getAttribute("value");
            System.out.println("input value after clear command: " + value);
        }
        element.sendKeys(elementVal);
    }

    public boolean retryingFindClick(WebElement element, SeleniumUtil seleniumUtil) {
        boolean result = false;
        int attempts = 0;
        while (attempts < 10) {
            try {
                seleniumUtil.clickElementUsingScript(element);
                result = true;
                break;
            } catch (StaleElementReferenceException e) {
            }
            attempts++;
        }
        return result;
    }

    public String filterJourneyID(SeleniumUtil seleniumUtil) {
        final String string = seleniumUtil.getDriver().getCurrentUrl();
        final String[] tokens = string.split("&");
        String journeyID = "";

        for (String token : tokens) {
            if (token.contains("journey_id")) {
                System.out.println(token);
                final String[] journeyIDSplit = token.split("=");
                System.out.println("journey_id=" + journeyIDSplit[1]);
                journeyID = journeyIDSplit[1];
                return journeyID;
            }
        }
        return journeyID;
    }
}
