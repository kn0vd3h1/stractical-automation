package pageobjects.my;

import enums.DisplayType;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.util.StringUtils;
import pageobjects.base.HomePageView;
import stepdefinitions.base.BaseSteps;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MYHomePage extends HomePageView {
    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Credit Card')]")
    @CacheLookup
    public WebElement CCCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Personal Loan')]")
    @CacheLookup
    public WebElement PLCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Travel Insurance')]")
    @CacheLookup
    public WebElement TICTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Car Insurance')]")
    @CacheLookup
    public WebElement CICTABtn;

    @FindBy(how = How.XPATH, using = "//a[.='Our Partners']")
    @CacheLookup
    public WebElement PartnerCTABtn;

    @FindBy(how = How.CLASS_NAME, using = "popup-overlay")
    public WebElement scammerWarningPopup;

    @FindBy(how = How.ID, using = "kv_form_close")
    public WebElement scammerPopupCloseBtn;

    @FindBy(how = How.CSS, using = "img.bell-icon")
    public WebElement bellIconMobile;

    @FindBy(how = How.CSS, using = "img.bell-icon-mb")
    public WebElement bellIcon;

    @FindBy(how = How.XPATH, using = "//li[@class='ctos-menu']/img")
    public WebElement ctosIconNavbar;

    @FindBy(how = How.CSS, using = "img.bell-icon-mb")
    public WebElement newIconMobile;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Credit Cards']/a[contains(.,'Credit Cards')]")
    public WebElement CCNavBarMenu;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Personal Loans']/a[contains(.,'Personal Loans')]")
    public WebElement PLNavBarMenu;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Insurance']/a[1]")
    public WebElement insuranceNavBarMenu;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Articles']/a[contains(.,'Articles')]")
    public WebElement articlesNavBarMenu;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='About Us']/a[contains(.,'About Us')]")
    public WebElement aboutUsNavBarMenu;

    @FindBy(how = How.XPATH, using = "//li[@class='ctos-menu']/a")
    public WebElement CTOSNavBarMenu;

    @FindBy(how = How.XPATH, using = "//nav[1]/div[2]")
    public WebElement talkToUsNavBarMenu;

    @FindBy(how = How.XPATH, using = "//span[@class='p-1']")
    public WebElement talkToUsCall;

    @FindBy(how = How.XPATH, using = "//div[.='Business Hour']")
    public WebElement talkToUsBusiness;

    @FindBy(how = How.XPATH, using = "//div[.='Monday - Friday']")
    public WebElement talkToUsDay;

    @FindBy(how = How.XPATH, using = "//div[.='9:00 AM - 6:00 PM']")
    public WebElement talkToUsDayTime;

    @FindBy(how = How.XPATH, using = "//div[@class='text-green-500']/div[.='Monday - Friday']")
    public WebElement talkToUsDayMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='text-green-500']/div[.='9:00 AM - 6:00 PM']")
    public WebElement talkToUsDayTimeMobile;

    @FindBy(how = How.XPATH, using = "//div[contains(@class, 'relative z-50')]//span[@class='p-1']")
    public WebElement talkToUsCallMobile;

    @FindBy(how = How.XPATH, using = "//li[@class='dropdown']/a[contains(.,'Contact Us')]")
    public WebElement contactUsMobileNavBarMenu;

    @FindBy(how = How.XPATH, using = "//button[@data-selector-type='mobile-menu-icon']")
    public WebElement mobileNavBarToggle;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='navbar-menu-overlap']")
    public WebElement mobileNavBarOverlap;

    @FindBy(how = How.ID, using = "navbar")
    public WebElement mobileNavBar;

    @FindBy(how = How.XPATH, using = "//a[@href='/financial-health-check' and @data-testid='cta']")
    private WebElement ctosNoticeImage;
    @FindBy(how = How.XPATH, using = "//a[@href='/financial-health-check' and @data-testid='cta']")
    private WebElement ctosNoticeImageMobile;


    // Footer
    @FindBy(how = How.XPATH, using = "//label[@for='footer.4.0' and contains(.,'Contact Us')]")
    public WebElement mobileFooterContactUsorAboutUsMenu;
    @FindBy(how = How.XPATH, using = "//label[contains(.,'Contact Us')]/following-sibling::div")
    private WebElement privacyPolicyMenu;

    @Override
    public void clickOnCtaBtn(BaseSteps.CTAType ctaType, WebDriver driver) {
        WebElement ctabtn = null;
        switch (ctaType) {
            case CC_CTA:
                ctabtn = CCCTABtn;
                break;
            case PL_CTA:
                ctabtn = PLCTABtn;
                break;
            case TI_CTA:
                ctabtn = TICTABtn;
                break;
            case CI_CTA:
                ctabtn = CICTABtn;
                break;
            case Partner_CTA:
                seleniumUtil.scrollIntoElement(mobileFooterContactUsorAboutUsMenu);
                if (globalManager.display == DisplayType.MOBILE) {
                    seleniumUtil.clickElement(mobileFooterContactUsorAboutUsMenu);
                    seleniumUtil.waitUntilElementVisible(mobileFooterContactUsorAboutUsMenu.findElement(By.xpath("./following-sibling::div")));
                }
                ctabtn = PartnerCTABtn;
                break;
        }
        clickCtaBtn(ctabtn, driver);
    }

    @Override
    public void hoverNavBarMenu(String navbarMenu) {
        Stream<String> navBarMenus = Arrays.stream(new String[]{"Credit Cards", "Personal Loans", "Insurance", "Articles", "About Us", "CTOS Score"});
        if (navBarMenus.noneMatch(s -> s.equals(navbarMenu)))
            throw new InvalidSelectorException("navbar menu is not recognized");

        if (globalManager.display == DisplayType.MOBILE) {
            openMobileNavbar();
        }
        Actions actions = new Actions(globalManager.driver);
        WebElement navbarElement = getNavbarMenu(navbarMenu);
        WebElement dropdowMenuView = navbarElement.findElement(By.xpath("./ancestor::label/following-sibling::div"));

        actions.moveToElement(navbarElement);
        if (globalManager.display == DisplayType.DESKTOP) {
            actions.perform();

        } else {
            actions.moveToElement(navbarElement.findElement(By.xpath("./following-sibling::div")));
            actions.click();
            actions.perform();
//            seleniumUtil.waitUntilAttributeElementTobe(navbarElement, "aria-expanded", "true");
        }
        seleniumUtil.waitUntilElementVisible(dropdowMenuView);
    }

    public WebElement getNavbarMenu(String navbarMenu) {
        switch (navbarMenu.toLowerCase()) {
            case "credit cards":
                return CCNavBarMenu;
            case "personal loans":
                return PLNavBarMenu;
            case "insurance":
                return insuranceNavBarMenu;
            case "articles":
                return articlesNavBarMenu;
            case "about us":
                return aboutUsNavBarMenu;
            case "ctos score":
                return CTOSNavBarMenu;
            case "talk to us":
                return talkToUsNavBarMenu;
            default:
                throw new InvalidSelectorException("navbar menu is not recognized");
        }
    }

    public void openMobileNavbar() {
        if (globalManager.display == DisplayType.MOBILE) {
            seleniumUtil.clickElement(mobileNavBarToggle);
            seleniumUtil.waitUntilAttributeElementContains(mobileNavBarOverlap, "class", "Active");
        }
    }

    private boolean isScammerWarningPopupDisplayed() {
        return scammerWarningPopup.isDisplayed();
    }

    private void closeScammerPopup() {
        scammerPopupCloseBtn.click();
    }

    public void closeSurveyOnly() {
        //try to close survey popup if exist
        try {
            By surveyContainerLocator = By.xpath("//div[contains(@class,'surveyContainer')]");
            if (seleniumUtil.elementExist(surveyContainerLocator)) {
                seleniumUtil.clickElementByLocatorUsingScript(By.xpath("//div[contains(@class,'surveyContainer')]//button[contains(@class,'openStateToggle')]"));
                seleniumUtil.waitFor(ExpectedConditions.attributeContains(surveyContainerLocator, "class", "minimized"));
            }

        } catch (NoSuchElementException | TimeoutException ignored) {

        }
    }

    public void handleScammerWarningPopup() {
        try {
            seleniumUtil.waitFor(ExpectedConditions.visibilityOfElementLocated(By.className("popup-overlay")), 5);
            if (seleniumUtil.elementExist(By.className("popup-overlay"))) {
                if (isScammerWarningPopupDisplayed()) {
                    closeScammerPopup();
                    seleniumUtil.waitUntilElementGone(By.className("popup-overlay"));
                }
            }
        } catch (TimeoutException ignored) {
        }
    }

    public WebElement getCtosNoticeImage() {
        return globalManager.display == DisplayType.DESKTOP ? ctosNoticeImage : ctosNoticeImageMobile;
    }

    public WebElement getFooterSubContactUsorAboutUsMenu(String subMenu) {
        return privacyPolicyMenu.findElement(By.xpath(".//a[.='"+ subMenu +"']"));
    }

//    public WebElement getDropDownMenu(String dropDownMenu) {
//        return
//    }
}
