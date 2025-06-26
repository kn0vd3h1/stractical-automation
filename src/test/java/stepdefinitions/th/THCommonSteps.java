package stepdefinitions.th;

import org.openqa.selenium.Keys;
import pageobjects.th.THPIForm;
import stepdefinitions.base.AbstractSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.TimeoutException;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Slf4j
public class THCommonSteps extends AbstractSteps {
    @And("Verify PI form appearance")
    public void verifyPIFormAppearance() throws PendingException {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formContainer);
        //verify modal form visibility
        assertTrue(PIForm.formBody.isDisplayed());
    }

    @And("Enter Personal Information with First Name {string} and Lastname {string} and Email {string} and Phone Number {string} and LineIDorRangeIncome {string} and PromoCode {string}")
    public void enterPersonalInformationWithFirstNameAndSurameAndEmailAndPhoneNumberAndLineIDorRangeIncome(String firstName, String lastName, String email, String phoneNumber, String lineIDorRangeIncome, String promoCode) throws PendingException, InterruptedException {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);
        PIForm.setElement(PIForm.firstNameInput, firstName, seleniumUtil);
        PIForm.setElement(PIForm.lastNameInput, lastName, seleniumUtil);
        PIForm.setElement(PIForm.emailInput, email, seleniumUtil);
        PIForm.setElement(PIForm.phoneInput, phoneNumber, seleniumUtil);
        PIForm.setLineIDorRangeIncome(lineIDorRangeIncome);
        if (!promoCode.equals(""))
            PIForm.setElement(PIForm.promoCodeInput, promoCode, seleniumUtil);

    }

    @And("Check I Agree with Terms and conditions and privacy policy")
    public void checkIAgreeWithTermsAndConditionsAndPrivacyPolicy() throws PendingException {
        THPIForm.checkAgreement(getDriver());
    }

    @And("Click Submit button on PI then wait until PI form disappear")
    public void clickSubmitButtonOnPIThenWaitUntilPIFormDisappear() {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        assertTrue(PIForm.submitBtn.isEnabled());
        setLatestEmailTimestamp(System.currentTimeMillis()/ 1000L);
        clickElementUsingScript(PIForm.submitBtn);

//        try {
//            waitUntilElementGone(PIForm.formContainer);
//        } catch (TimeoutException e) {
//            log.info("cant wait until PIForm.formContainer to disappear due to element not found thus causing TimeoutException");
//        }
    }


    @And("Validate PI form placeholder on First Name {string} and Lastname {string} and Email {string} and Phone Number {string} and PromoCode {string}")
    public void validatePIFormPlaceholderOnFirstNameAndLastnameAndEmailAndPhoneNumberAndPromoCode(String firstNamePlaceholder, String lastNamePlaceholder, String emailPlaceholder, String phoneNumberPlaceholder, String promoCodePlaceholder) {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);
        assertEquals(firstNamePlaceholder, PIForm.checkPlaceholder(PIForm.firstNameInput, seleniumUtil));
        assertEquals(lastNamePlaceholder, PIForm.checkPlaceholder(PIForm.lastNameInput, seleniumUtil));
        assertEquals(emailPlaceholder, PIForm.checkPlaceholder(PIForm.emailInput, seleniumUtil));
        assertEquals(phoneNumberPlaceholder, PIForm.checkPlaceholder(PIForm.phoneInput, seleniumUtil));
        pageData.setCustomData("promoCode", promoCodePlaceholder);
        if (!promoCodePlaceholder.equals(""))
            assertEquals(promoCodePlaceholder, PIForm.checkPlaceholder(PIForm.promoCodeInput, seleniumUtil));
    }

    @And("Validate PI form placeholder appearance for Font {string} and FontSize {string}")
    public void validatePIFormPlaceholderAppearanceForFontAndFontSize(String fontFamily, String fontSize) {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);
        PIForm.checkFontFamilyAndFontSizePlaceholder(PIForm.firstNameInput, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizePlaceholder(PIForm.lastNameInput, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizePlaceholder(PIForm.emailInput, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizePlaceholder(PIForm.phoneInput, fontFamily, fontSize, seleniumUtil);
        if (!pageData.getCustomData("promoCode").equals(""))
            PIForm.checkFontFamilyAndFontSizePlaceholder(PIForm.promoCodeInput, fontFamily, fontSize, seleniumUtil);

    }

    @And("Validate PI form error message on First Name {string} and Lastname {string} and Email {string} and Phone Number {string} and PromoCode {string}")
    public void validatePIFormErrorMessageOnFirstNameAndLastnameAndEmailAndPhoneNumberAndPromoCode(String firstNameError, String lastNameError, String emailError, String phoneNumberError, String PromoCodeError) {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);
        PIForm.setElement(PIForm.firstNameInput, "t", seleniumUtil);
        PIForm.firstNameInput.sendKeys(Keys.BACK_SPACE);
        assertEquals(firstNameError, PIForm.firstNameStatus.getText());

        PIForm.setElement(PIForm.lastNameInput, "T", seleniumUtil);
        PIForm.lastNameInput.sendKeys(Keys.BACK_SPACE);
        assertEquals(lastNameError, PIForm.lastNameStatus.getText());

        PIForm.setElement(PIForm.emailInput, "testci@gmai", seleniumUtil);
        PIForm.emailInput.sendKeys(Keys.COMMAND + "A" + Keys.BACK_SPACE);
        assertTrue(PIForm.emailStatus.getText().contains(emailError));

        PIForm.setElement(PIForm.phoneInput, "1", seleniumUtil);
        PIForm.phoneInput.sendKeys(Keys.BACK_SPACE);
        assertEquals(phoneNumberError, PIForm.phoneStatus.getText());

        if (!PromoCodeError.equals(""))
            PIForm.setElement(PIForm.promoCodeInput, "INVALID PROMO", seleniumUtil);

    }

    @And("Validate PI form Error Message appearance for Font {string} and FontSize {string}")
    public void validatePIFormErrorMessageAppearanceForFontAndFontSize(String fontFamily, String fontSize) {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);
        PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.firstNameStatus, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.lastNameStatus, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.emailStatus, fontFamily, fontSize, seleniumUtil);
        PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.phoneStatus, fontFamily, fontSize, seleniumUtil);
//        if (!pageData.getCustomData("promoCode").equals(""))
//            PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.promoCodeStatus, fontFamily, fontSize, seleniumUtil);
    }

    @And("Validate PI form when giving wrong input on First Name {string} and Lastname {string} and Email  {string} and Phone Number {string} and PromoCode {string}")
    public void validatePIFormWhenGivingWrongInputOnFirstNameAndLastnameAndEmailAndPhoneNumberAndPromoCode(String firstName, String lastName, String email, String phoneNumber, String promoCode) {
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementVisible(PIForm.formBody);

        PIForm.setElement(PIForm.firstNameInput, firstName, seleniumUtil);
        waitUntilElementVisible(PIForm.firstNameStatus);
        assertEquals("กรุณากรอกชื่อ", PIForm.firstNameStatus.getText());
        PIForm.setElement(PIForm.firstNameInput, "testSpace", seleniumUtil);

        PIForm.setElement(PIForm.lastNameInput, lastName, seleniumUtil);

        PIForm.setElement(PIForm.emailInput, email, seleniumUtil);
        waitUntilElementVisible(PIForm.emailStatus);
        assertEquals("กรุณากรอกอีเมล", PIForm.emailStatus.getText());
        PIForm.setElement(PIForm.emailInput, "testci@gmail.com", seleniumUtil);

        PIForm.setElement(PIForm.phoneInput, phoneNumber, seleniumUtil);
        waitUntilElementVisible(PIForm.phoneStatus);
        assertEquals("กรุณากรอกหมายเลขโทรศัพท์ ตัวอย่าง:0811112222", PIForm.phoneStatus.getText());
        PIForm.setElement(PIForm.phoneInput, "(081) 654-321", seleniumUtil);

//        THPIForm.checkAgreement(getDriver());
//        PIForm.setElement(PIForm.phoneInput, phoneNumber, seleniumUtil);
//        assertEquals("กรุณากรอกหมายเลขโทรศัพท์ ตัวอย่าง:0811112222", PIForm.phoneStatus.getText());
//        PIForm.setElement(PIForm.phoneInput, "(081) 654-321", seleniumUtil);


        if (!promoCode.equals("")) {
            PIForm.setElement(PIForm.promoCodeInput, promoCode, seleniumUtil);
            scrollIntoElement(PIForm.promoCodeInput);
            THPIForm.checkAgreement(getDriver());

            assertTrue(PIForm.submitBtn.isEnabled());
            clickElementUsingScript(PIForm.submitBtn);
            waitUntilElementVisible(PIForm.promoCodeStatus);
//            PIForm.checkFontFamilyAndFontSizeStatusMessage(PIForm.promoCodeStatus, "Open Sans", "16px", seleniumUtil);
            assertEquals("กรุณาใส่โค้ดให้ถูกต้อง", PIForm.promoCodeStatus.getText());
        }
    }
}
