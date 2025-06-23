package stepdefinitions.th;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.en.When;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.th.THHomePage;
import pageobjects.th.THPIForm;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.StringUtil;

import java.util.List;

import static org.junit.Assert.*;

@Slf4j
public class CISubmitSteps extends AbstractSteps {

    THHomePage homePage;

    @Autowired
    public CISubmitSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.homePage = loadPageComponent(THHomePage.class);
    }

    @When("Click on Get a free quote button on CI landing page")
    public void clickOnFreeQuoteBtn() throws PendingException {
        //verify page url to ensure function is done in correct page
        verifyPageUrl(URLSlugs.CI, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        clickElementByLocator(By.cssSelector(".btn"));
    }

    @And("Verify the funnel Page appears")
    public void verifyTheFunnelPageAppears() throws PendingException {
        verifyPageUrl(URLSlugs.CI_NEW_QUOTE, SeleniumUtil.VerifyMethod.IGNORETRAILING);
    }

    @And("Enter your car's details with click the dropdown: {string}, {string}, {string} and {string}")
    public void enterYourCarSDetailsWithClickTheDropdownAnd(String carBrand, String carModel, String carYear, String carVariant) throws PendingException, InterruptedException {
        if (globalManager.display == DisplayType.DESKTOP) {
            selectDropdownWithValueByLocator(carBrand, By.xpath("//select[@class='form-control car-select2']"));
            selectDropdownWithValueByLocator(carModel, By.xpath("//select[@class='form-control car-type2']"));
            getDriver().navigate().refresh();
            selectDropdownWithValueByLocator(carBrand, By.xpath("//select[@class='form-control car-select2']"));
            selectDropdownWithValueByLocator(carModel, By.xpath("//select[@class='form-control car-type2']"));
            selectDropdownWithValueByLocator(carYear, By.xpath("//select[@id='car_year']"), 2);
            selectDropdownWithValueByLocator(carVariant, By.xpath("//select[@id='trim_car']"), 2);

        } else {
            //select car brand
            seleniumUtil.waitFor(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//ul[@id='car-brand']/child::label"), 1));
            String carBrandXpath = "//ul[@id='car-brand']/child::label[contains(.,'" + carBrand + "')]";
            //check if elements exist on list, otherwise use dropdown
            if (elementExist(By.xpath(carBrandXpath)))
                clickElementByLocator(By.xpath(carBrandXpath));
            else
                selectDropdownWithValueByLocator(carBrand, By.cssSelector(".car-select2-mobile"));

            //car model
            seleniumUtil.waitFor(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//ul[@class='list-group radio-button visible-xs car-type2-mobile-list']/child::label"), 1));
            String carModelXpath = "//ul[@class='list-group radio-button visible-xs car-type2-mobile-list']/child::label[contains(.,'" + carModel + "')]";
            //check if elements exist on list, otherwise use dropdown
            if (elementExist(By.xpath(carModelXpath))) {
                By carModelLocator = By.xpath(carModelXpath);
                scrollElementToBelowNavbarHeader(getDriver().findElement(carModelLocator));
                //seleniumUtil.waitFor(ExpectedConditions.stalenessOf(getElement(carModelLocator)));
                handleOutOfViewPortElement(getDriver().findElement(carModelLocator));
                clickElementByLocator(carModelLocator);
            } else {
                By carModelLocator = By.cssSelector(".car-type2-mobile");
                handleOutOfViewPortElement(getDriver().findElement(carModelLocator));
                selectDropdownWithValueByLocator(carModel, carModelLocator);
            }

            By carYearLocator = By.xpath("//select[@id='car_year']");
            handleOutOfViewPortElement(getDriver().findElement(carYearLocator));
            selectDropdownWithValueByLocator(carYear, carYearLocator);

            By carVariantLocator = By.xpath("//select[@id='trim_car']");
            handleOutOfViewPortElement(getDriver().findElement(carVariantLocator));
            selectDropdownWithValueByLocator(carVariant, carVariantLocator, 2);//the last parameter indicating the number of non-candidate option
        }
    }

    private void handleOutOfViewPortElement(WebElement element) {
        if (!seleniumUtil.isElementVisibleOnViewPort(element)) {
            seleniumUtil.scrollIntoElement(element);
            seleniumUtil.waitUntilElementAppearOnViewPort(element);
        }
    }

    @And("Enter your specify the nature of the car used by select {string} as Car usage characteristic question and {string} as The type of car insurance you need")
    public void enterYourSpecifyTheNatureOfTheCarUsedBySelectAsCarUsageCharacteristicQuestionAndAsTheTypeOfCarInsuranceYouNeed(String personalOrCommercial, String carClass) throws PendingException {
        String personalOrCommercialTH = (personalOrCommercial.equals("Personal")) ? "ส่วนบุคคล" : "เชิงพาณิชย์";
        clickElement(getDriver().findElement(By.xpath("//label[contains(.,'" + personalOrCommercialTH + "')]")));
        selectDropdownWithValueByLocator(carClass, By.xpath("//select[@id='car_class']"));
    }

    @And("Click on To Proceed button")
    public void clickOnToProceedButton() throws PendingException {
        clickElement(getDriver().findElement(By.id("button-submit-ci")));
    }

    @And("Click Apply Now button on any data in the given list")
    public void clickApplyNowButtonOnAnyDataInTheGivenList() throws PendingException {
        //check invisibility of PI Form
        THPIForm PIForm = loadPageComponent(THPIForm.class);
        waitUntilElementGone(PIForm.formContainer);
        assertEquals(false, PIForm.isFormDisplayed());

        WebElement listContainer = getDriver().findElement(By.xpath("//div[@id='list-data' and @class='list-data-insurance']"));
        waitUntilChildElementVisible(listContainer, By.tagName("div"));
        List<WebElement> carInsuranceDataList = listContainer.findElements(By.xpath("child::div[contains(concat(' ',@class,' '), ' card-product ')]"));
        //verify there is any insurance data to select apply button on
        assertNotEquals(0, carInsuranceDataList.size());
        WebElement firstDataList = carInsuranceDataList.get(0);

        By applyBtnLocator = By.xpath(globalManager.display == DisplayType.DESKTOP ?
                "descendant::div[@class = 'hidden-xs hidden-sm text-center']/descendant::button[contains(@class, 'btn-apply')]" :
                "descendant::div[@class = 'row visible-xs visible-sm']/descendant::button[contains(@class, 'btn-apply')]");

        //somehow in TH this apply button requires several click to proceed
        clickElement(firstDataList.findElement(applyBtnLocator));
        seleniumUtil.waitFor(new ExpectedCondition<Boolean>() {
            @NullableDecl
            @Override
            public Boolean apply(@NullableDecl WebDriver input) {
                try {
                    clickElement(firstDataList.findElement(applyBtnLocator));
                    return StringUtil.removeTrailingSlash(getDriver().getCurrentUrl()).equals(getBaseUrl() + URLSlugs.CI_SUCCESS);
                } catch (StaleElementReferenceException ex) {
                    return true;
                }
            }
        });
    }

    @Then("the application success page will be displayed")
    public void theApplicationSuccessPageWillBeDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI_SUCCESS, SeleniumUtil.VerifyMethod.IGNORETRAILING);
        waitUntilElementVisible(homePage.imagePLSuccessApp);
        assertTrue(homePage.imageCISuccessPageCar.isDisplayed());
    }

    @When("Scroll down and verify categories of banner promotions")
    public void scrollDownAndVerifyCategoriesOfBannerPromotions() throws PendingException {
//        By locator = By.xpath("//section[@class='promotion-section']");
//        scrollElementToBelowNavbarHeader(getDriver().findElement(locator));
//        assertTrue(getDriver().findElement(locator).isDisplayed());
    }

    @And("Click on CI CTA Promotions section")
    public void clickOnCICTAPromotionsSection() throws PendingException {
//        clickElementUsingScript(getDriver().findElement(By.xpath("//a[.='โปรโมชั่นประกันรถยนต์']")));
        navigateInto(getBaseUrl() + "/promotion/car-insurance/");
        verifyPageUrl(URLSlugs.CI_Promotions, SeleniumUtil.VerifyMethod.SOFT);
    }

    @And("Click on Get Promotion button and PI Form popup appears")
    public void clickOnGetPromotionButtonAndPIFormPopupAppears() throws PendingException {
        By locator = By.xpath("//div[@class='panel-collapse collapse in']//button[contains(@class,'btn-promo btn-lg btn-apply')]");
        waitUntilElementVisible(locator);
        scrollElementToBelowNavbarHeader(getDriver().findElement(locator));
        setProductRedirectUrl(getDriver().findElement(locator).getAttribute("data-providerurl"));
        clickElementByLocator(locator);
    }

    @And("Click on Get Promotion button on Top Promotion Detail and PI Form popup appears")
    public void clickOnGetPromotionButtonOnTopPromotionDetailAndPIFormPopupAppears() throws PendingException {
        clickOnGetPromotionButtonAndPIFormPopupAppears();
    }

    @And("Enter your car's details with click the dropdown: {string}, {string}, and {string}")
    public void enterYourCarSDetailsWithClickTheDropdown(String carBrand, String carModel, String carYear) {
        scrollIntoElement(getDriver().findElement(By.id("car-select")));
        selectDropdownWithValueByLocator(carBrand, By.id("car-select"));
//        selectDropdownWithValueByLocator(carModel, By.id("car_type"));
//        selectDropdownWithValueByLocator(carYear, By.id("car_year"));
    }
}
