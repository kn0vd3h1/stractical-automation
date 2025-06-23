package pageobjects.th;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.EnvManager;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import pageobjects.base.HomePageView;
import stepdefinitions.base.BaseSteps;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utils.SeleniumUtil;

import java.util.List;


public class THHomePage  extends HomePageView {
    @FindBy(how = How.XPATH, using = "//div[@class='col-sm-8 col-md-6 three-box']//a[contains(.,'ประกันรถยนต์')]")
    @CacheLookup
    public WebElement CICTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'ประกันรถยนต์')]")
    @CacheLookup
    public WebElement CICTABtnNew;

    @FindBy(how = How.XPATH, using = "//div[@class='col-sm-8 col-md-6 three-box']//a[contains(.,'บัตรเครดิต')]")
    @CacheLookup
    public WebElement CCCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'บัตรเครดิต')]")
    @CacheLookup
    public WebElement CCCTABtnNew;

    @FindBy(how = How.XPATH, using = "//div[@class='col-sm-8 col-md-6 three-box']//a[contains(.,'สินเชื่อ')]")
    @CacheLookup
    public WebElement PLCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'สินเชื่อ')]")
    @CacheLookup
    public WebElement PLCTABtnNew;

    @FindBy(how = How.ID, using = "onesignal-popover-cancel-button")
    public WebElement oneSignalPopup;

    // Navigation bar mobile menu
    @FindBy(how = How.XPATH, using = "//button[@data-selector-type='mobile-menu-icon']")
    @CacheLookup
    public WebElement mobileNavBarToggle;
    @FindBy(how = How.ID, using = "navbar")
    @CacheLookup
    public WebElement mobileNavBar;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='navbar-menu-overlap']")
    @CacheLookup
    public WebElement mobileNavBarOverlap;

    //Navigation bar drop down menus
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='nav-bar-menu-sub-item']/a[contains(.,'รับใบเสนอราคา')]")
    @CacheLookup
    public WebElement CIDropDownMenu;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='nav-bar-menu-sub-item']/a[contains(.,'บัตรกดเงินสด')]")
    @CacheLookup
    public WebElement CCDropDownMenu;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='nav-bar-menu-sub-item']/a[contains(.,'สินเชื่อส่วนบุคคล')]")
    @CacheLookup
    public WebElement PLDropDownMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='บทความ']/a[contains(.,'บทความ')]")
    @CacheLookup
    public WebElement articlesDropDownMenu;

    // Navigation bar menus
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='ประกันรถยนต์']/a[contains(.,'ประกันรถยนต์')]")
    @CacheLookup
    public WebElement CINavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='บัตรเครดิต']/a[contains(.,'บัตรเครดิต')]")
    @CacheLookup
    public WebElement CCNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='สินเชื่อ']/a[contains(.,'สินเชื่อ')]")
    @CacheLookup
    public WebElement PLNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='บทความ']/a[contains(.,'บทความ')]")
    @CacheLookup
    public WebElement articlesNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='เกี่ยวกับเรา']/a[contains(.,'เกี่ยวกับเรา')]")
    @CacheLookup
    public WebElement aboutUsNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='เว็บบอร์ด']/a[contains(.,'เว็บบอร์ด')]")
    @CacheLookup
    public WebElement webboardNavBarMenu;
    @FindBy(how = How.XPATH, using = "//div[@data-hydrated='true']")
    @CacheLookup
    public WebElement talkToUsNavBarMenu;

    //Footer section
    @FindBy(how = How.XPATH, using = "//label[@for='footer.4.0' and contains(.,'เพิ่มเติม')]")
    @CacheLookup
    public WebElement mobileFooterMoreMenu;
    @FindBy(how = How.XPATH, using = "//label[contains(.,'เพิ่มเติม')]/following-sibling::div//a[.='นโยบายความเป็นส่วนตัว']")
    public WebElement privacyPolicyMenu;
    @FindBy(how = How.XPATH, using = "//label[contains(.,'เพิ่มเติม')]/following-sibling::div//a[.='ข้อกำหนดและเงื่อนไข']")
    public WebElement termConditionMenu;

    //Personal loan
    @FindBy(how = How.XPATH, using = "//a[@href='#carforcash']")
    public WebElement selectCar4Cash;
    @FindBy(how = How.XPATH, using = "//div[@class='car-loan-body']")
    public WebElement detailCar4Cash;
    @FindBy(how = How.XPATH, using = "//div[@class='car-loan-header hidden-xs']//button[@id='submit-car-loan']")
    public WebElement submitCar4Cash;
    @FindBy(how = How.XPATH, using = "//div[@class='row second']//button[@id='submit-car-loan']")
    public WebElement submitCar4CashMobile;
    @FindBy(how = How.XPATH, using = "//div[@id='carforcash']//div[@class='car-loan-header hidden-xs']/a[@href='#collapse0']//p[@class='provider-name']")
    public WebElement clickListProductCar4Cash;
    @FindBy(how = How.XPATH, using = "//div[@id='carforcash']/child::*")
    public WebElement listProductCar4Cash;
    @FindBy(how = How.XPATH, using = "//div[@id='carforcash']//div[@class='car-loan-header visible-xs']/a[@href='#collapse0']")
    public WebElement clickListProductCar4CashMobile;
    @FindBy(how = How.XPATH, using = "//div[@class='img-app']")
    public WebElement imagePLSuccessApp;
    @FindBy(how = How.XPATH, using = "//img[@alt='success heart image']")
    public WebElement imagePLSuccessPageHeart;
    @FindBy(how = How.XPATH, using = "//img[@alt='success car image']")
    public WebElement imagePLSuccessPageCar;
    @FindBy(how = How.XPATH, using = "//img[@alt='success ornament image']")
    public WebElement imagePLSuccessPageOrnament;
    @FindBy(how = How.XPATH, using = "//img[@alt='success cash image']")
    public WebElement imagePLSuccessPageCash;
    @FindBy(how = How.XPATH, using = "//img[@alt='success money image']")
    public WebElement imagePLSuccessPageMoney;
    @FindBy(how = How.XPATH, using = "//img[@alt='success coin image']")
    public WebElement imagePLSuccessPageCoin;

    //Car Insurance
    @FindBy(how = How.XPATH, using = "//img[@alt='success car image' and @class='car']")
    public WebElement imageCISuccessPageCar;

    //articles
    @FindBy(how = How.XPATH, using = "//section[@class='articles articles-detail']/a[1]")
    public WebElement bannerArticles;


    // Credit Card
    @FindBy(how = How.XPATH, using = "//i[@class='fa fa-filter']")
    public WebElement mobileFilterIcon;
    @FindBy(how = How.XPATH, using = "//div[@id='filter']//div[@class='modal-body']")
    public WebElement mobileFilterView;
    @FindBy(how = How.XPATH, using = "//div[contains(@class, 'modal-content modal')]//button[@class='close']")
    public WebElement mobileFilterViewFilterBtn;
    @FindBy(how = How.XPATH, using = "//img[@alt='success card image']")
    public WebElement imageCCSuccessPageCard;
    @FindBy(how = How.XPATH, using = "//select[@class='form-control select-cc-category']")
    public WebElement categoryCCResultMobile;

    // follow us or Newsletter subscription
    @FindBy(how = How.XPATH, using = "//div[@data-testid='NewsLetterPanel']")
    public WebElement newsLetterPanel;
    @FindBy(how = How.XPATH, using = "//input[@name='newsLetterEmail']")
    public WebElement newsLetterInput;
    @FindBy(how = How.XPATH, using = "//div[@data-selector='input-field-helper']")
    public WebElement newsLetterValidation;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='NewsLetterPanel']//button[1]")
    public WebElement newsLetterButton;
    @FindBy(how = How.XPATH, using = "//form[contains(@class,'newsletter')]//label[1]/div[contains(.,'Email address')]")
    public WebElement newsLetterLabel;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='successMessage']")
    public WebElement newsletterDisplaySuccessMessage;

    //popup Scammer for Moneyguru
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal-overlay']")
    public WebElement bodyPopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal-overlay']")
    public List<WebElement> listBodyPopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal']//span[@class='Icon_icon__kLs7R']")
    public WebElement closePopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal']//a[contains(@href, 'facebook')]")
    public WebElement facebookImagePopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal']//a[contains(@href, 'bit.ly/2ALS4f7')]")
    public WebElement lineImagePopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal']//a[contains(@href, 'info@moneyguru.co.th')]")
    public WebElement emailImagePopup;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='modal']//a[contains(@href, 'tel:')]")
    public WebElement phoneImagePopup;
    @FindBy(how = How.XPATH, using = "//span[@id='kv_form_close']")
    public WebElement closePopupInPL;

    @Override
    public void clickOnCtaBtn(BaseSteps.CTAType ctaType, WebDriver driver) {
        WebElement ctabtn = null;
        switch (ctaType) {
            case CI_CTA:
                ctabtn = CICTABtnNew;
                break;
            case CC_CTA:
                ctabtn = CCCTABtnNew;
                break;
            case PL_CTA:
                ctabtn = PLCTABtnNew;
                break;
        }
        clickCtaBtn(ctabtn, driver);
    }

//    @Override
//    public void hoverNavBarMenu(String navbarMenu) {
////        Hover on navigation bar menus
//        if (globalManager.display == DisplayType.MOBILE) {
//            openMobileNavbar();
//        }
//        String navBarMenuDropDownAreaXpath = null;
//        WebElement navbarElement = null;
//        Actions actions = new Actions(globalManager.driver);
//        switch (navbarMenu) {
//            case "CI":
//                navbarElement = CINavBarMenu;
//                navBarMenuDropDownAreaXpath = "//a[. = 'ประกันรถยนต์']/following-sibling::ul";
//                actions.moveToElement(CINavBarMenu);
//                break;
//            case "CC":
//                navbarElement = CCNavBarMenu;
//                navBarMenuDropDownAreaXpath = "//a[. = 'บัตรเครดิต']/following-sibling::ul";
//                actions.moveToElement(CCNavBarMenu);
//                break;
//            case "PL":
//                navbarElement = PLNavBarMenu;
//                navBarMenuDropDownAreaXpath = "//a[. = 'สินเชื่อ']/following-sibling::ul";
//                actions.moveToElement(PLNavBarMenu);
//                break;
//            case "articles":
//                navbarElement = articlesDropDownMenu;
//                navBarMenuDropDownAreaXpath = "//a[. = 'บทความ']/following-sibling::ul";
//                actions.moveToElement(articlesDropDownMenu);
//                break;
//            case "talkToUs":
//                actions.moveToElement(globalManager.display == DisplayType.DESKTOP ? talkToUsNavBarMenu : contactUsNavBarMenu);
//                break;
//        }
//        if (globalManager.display == DisplayType.DESKTOP) {
//            actions.perform();
//            if (navBarMenuDropDownAreaXpath != null)
//                seleniumUtil.waitUntilElementVisible(By.xpath(navBarMenuDropDownAreaXpath));
//        } else {
//            actions.click();
//            actions.perform();
//            if (navbarElement != null)
//                seleniumUtil.waitUntilAttributeElementTobe(navbarElement, "aria-expanded", "true");
//        }
//    }

    @Override
    public void hoverNavBarMenu(String navbarMenu) {
//        Hover on navigation bar menus
        if (globalManager.display == DisplayType.MOBILE) {
            openMobileNavbar();
        }
        String navBarMenuDropDownAreaXpath = null;
        WebElement navbarElement = null;
        Actions actions = new Actions(globalManager.driver);
        switch (navbarMenu) {
            case "CI":
                navbarElement = CINavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='ประกันรถยนต์']/following-sibling::div";
                actions.moveToElement(CINavBarMenu);
                break;
            case "CC":
                navbarElement = CCNavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='บัตรเครดิต']/following-sibling::div";
                actions.moveToElement(CCNavBarMenu);
                break;
            case "PL":
                navbarElement = PLNavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='สินเชื่อ']/following-sibling::div";
                actions.moveToElement(PLNavBarMenu);
                break;
            case "articles":
                navbarElement = articlesDropDownMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='บทความ']/following-sibling::div";
                actions.moveToElement(articlesDropDownMenu);
                break;
            case "talkToUs":
                actions.moveToElement(talkToUsNavBarMenu);
                break;
        }
        if (globalManager.display == DisplayType.DESKTOP) {
            actions.perform();
            if (navBarMenuDropDownAreaXpath != null)
                seleniumUtil.waitUntilElementVisible(By.xpath(navBarMenuDropDownAreaXpath));
        } else {
            if (navbarElement != null)
                actions.moveToElement(navbarElement.findElement(By.xpath("./following-sibling::div")));
            actions.click();
            actions.perform();
            if (navbarElement != null)
                seleniumUtil.waitUntilElementVisible(navbarElement);
        }
    }

    public void openMobileNavbar() {
        if (globalManager.display == DisplayType.MOBILE) {
            seleniumUtil.clickElement(mobileNavBarToggle);
            seleniumUtil.waitUntilAttributeElementContains(mobileNavBarOverlap, "class", "Active");
        }
    }

    public void openMobileFooterMoreMenu(SeleniumUtil seleniumUtil) {
        seleniumUtil.scrollIntoElement(mobileFooterMoreMenu);
        seleniumUtil.clickElement(mobileFooterMoreMenu);
        seleniumUtil.waitUntilElementVisible(mobileFooterMoreMenu.findElement(By.xpath("./following-sibling::div")));
    }

    public WebElement getCategoryResult(String category) {
        return seleniumUtil.getElement(By.xpath("//div[@class='hidden-sm row']//a[contains(.,'"+ category +"')]"));
    }

}
