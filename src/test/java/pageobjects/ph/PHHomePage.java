package pageobjects.ph;

import enums.DisplayType;
import lombok.extern.slf4j.Slf4j;
import pageobjects.base.HomePageView;
import stepdefinitions.base.BaseSteps;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utils.SeleniumUtil;

@Slf4j
public class PHHomePage extends HomePageView {

    @FindBy(how = How.XPATH, using = "//div[@class='navbar-header']/div[@class='visible-xs']/a[1]")
    private WebElement moneyMaxLogoMobileOld;

    @FindBy(how = How.XPATH, using = "//div[@class='navbar-header']/div[@class='hidden-xs']/a[@class='navbar-brand']")
    private WebElement moneyMaxLogoDesktopOld;

    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='mobile-menu-icon']/following-sibling::div/a[1]")
    public WebElement moneyMaxLogoNew;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Car Insurance')]")
    @CacheLookup
    public WebElement CICTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Credit Card')]")
    @CacheLookup
    public WebElement CCCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'Personal Loan')]")
    @CacheLookup
    public WebElement PLCTABtn;

    @FindBy(how = How.XPATH, using = "//a[@role='button' and contains(.,'OR/CR Loan')]")
    @CacheLookup
    public WebElement ORCRLoanCTABtn;

    @FindBy(how = How.CLASS_NAME, using = "cookie-policy")
    public WebElement cookiePolicyWrapper;

    @FindBy(how = How.XPATH, using = "//button[@id='accept-cookies']")
    public WebElement cookieAcceptBtn;

    // Navigation bar menus
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Car Insurance']/a[contains(.,'Car Insurance')]")
    @CacheLookup
    public WebElement CINavBarMenu;
    @FindBy(how = How.XPATH, using = "//a[contains(.,'File a claim')]")
    @CacheLookup
    public WebElement CIClaimsSubMenu;

    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Credit Cards']/a[contains(.,'Credit Cards')]")
    @CacheLookup
    public WebElement CCNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Loans']/a[contains(.,'Loans')]")
    @CacheLookup
    public WebElement PLNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='Articles']/a[contains(.,'Articles')]")
    @CacheLookup
    public WebElement articlesNavBarMenu;
    @FindBy(how = How.XPATH, using = "//li[@data-selector-id='nav-bar-menu-item']/label[@for='About Us']/a[contains(.,'About Us')]")
    @CacheLookup
    public WebElement aboutUsNavBarMenu;
    @FindBy(how = How.XPATH, using = "//div[@data-hydrated='true']/following-sibling::div")
    @CacheLookup
    public WebElement talkToUsNavBarMenu;
    @FindBy(how = How.XPATH, using = "//a[contains(.,'Contact Us')]")
    public WebElement contactUsNavBarMenu;

    @FindBy(how = How.XPATH, using = "//button[@data-selector-type='mobile-menu-icon']")
    @CacheLookup
    public WebElement mobileNavBarToggle;

    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='navbar-menu-overlap']")
    @CacheLookup
    public WebElement mobileNavBarOverlap;

    @FindBy(how = How.ID, using = "navbar")
    @CacheLookup
    public WebElement mobileNavBar;

    //Navigation bar drop down menus
    @FindBy(how = How.XPATH, using = "//label[@for='Car Insurance']/following-sibling::div//a[contains(.,'Car Insurance')]")
    @CacheLookup
    public WebElement CIDropDownMenu;
    @FindBy(how = How.XPATH, using = "//label[@for='Credit Cards']/following-sibling::div//a[.='Credit Cards']")
    @CacheLookup
    public WebElement CCDropDownMenu;
    @FindBy(how = How.XPATH, using = "//label[@for='Loans']/following-sibling::div//a[contains(.,'Personal Loans')]")
    @CacheLookup
    public WebElement PLDropDownMenu;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'All Articles')]")
    @CacheLookup
    public WebElement articlesDropDownMenu;

    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'All Articles')]")
    public WebElement allArticlesDropDownMenu;

    //Article categories dropdown menus
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Car Insurance')]")
    @CacheLookup
    public WebElement carInsuranceArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Credit Card')]")
    @CacheLookup
    public WebElement creditCardArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Personal Loan')]")
    @CacheLookup
    public WebElement personalLoanArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Loans')]")
    @CacheLookup
    public WebElement LoansArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Personal Finance')]")
    @CacheLookup
    public WebElement personalFinanceArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Lifestyle')]")
    @CacheLookup
    public WebElement lifestyleArticleCategory;
    @FindBy(how = How.XPATH, using = "//label[@for='Articles']/following-sibling::div//a[contains(.,'Government Services')]")
    @CacheLookup
    public WebElement governmentArticleCategory;

    //Newsletter subscription section
    @FindBy(how = How.XPATH, using = "//div[@data-testid='NewsLetterPanel']")
    @CacheLookup
    public WebElement newsletterSection;
    @FindBy(how = How.XPATH, using = "//input[@id='email-desktop']")
    @CacheLookup
    public WebElement emailInputField;
    @FindBy(how = How.XPATH, using = "//button[@id='sub-widget-button-desktop']")
    @CacheLookup
    public WebElement subscribeButton;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//p[.='Thank you for subscribing to the moneymax newsletter']"),
            @FindBy(how = How.CLASS_NAME, using = "subscription-success")
    })
    @CacheLookup
    public WebElement newsLetterSuccessfulMessage;

    //Footer section
    @FindBy(how = How.XPATH, using = "//label[@for='footer.3.0' and contains(.,'More')]")
    @CacheLookup
    public WebElement mobileFooterMoreMenu;
    @FindBy(how = How.XPATH, using = "//label[contains(.,'More')]/following-sibling::div//a[.='Terms & Conditions']")
    public WebElement termConditionMenu;
    @FindBy(how = How.XPATH, using = "//label[contains(.,'More')]/following-sibling::div//a[.='Privacy Policy']")
    public WebElement privacyPolicyMenu;
//    @FindBy(how = How.XPATH, using = "//div[@class='collapse in']//a[contains(.,'Government Services Articles')]")
    @FindBy(how = How.XPATH, using = "//a[contains(.,'Government Services')]")
    public WebElement govServiceArticleMenuMobile;

    //Other Homepage elements
    @FindBy(how = How.XPATH, using = "//div[@data-testid='HeroBanner']")
    @CacheLookup
    public WebElement homepageBanner;
    @FindBy(how = How.XPATH, using = "//div[@class='relative hidden lg:block w-full']")
    @CacheLookup
    public WebElement homepageHeadingImage;
    @FindBy(how = How.XPATH, using = "//div[@class='relative lg:hidden w-full']")
    @CacheLookup
    public WebElement homepageHeadingImageMobile;
    @FindBy(how = How.XPATH, using = "//div[@data-testid='partners']")
    @CacheLookup
    public WebElement homepagePartnersBar;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-id='cag-components-testimonialsPanel']")
    @CacheLookup
    public WebElement homePageTestimonials;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='component-business-model-panel']")
    @CacheLookup
    public WebElement homePageBusinessModel;
    @FindBy(how = How.XPATH, using = "//button[@data-selector='business-model-panel-cta-btn']")
    @CacheLookup
    public WebElement homePageBusinessModelButton;
    @FindBy(how = How.XPATH, using = "//button[@id='facadeButton-x0' and @arial-label='Play video']")
    @CacheLookup
    public WebElement homepageVideo;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='cag-components-missionStatementPanel']")
    @CacheLookup
    public WebElement homepageMissionStatement;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='component-blog-panel']")
    @CacheLookup
    public WebElement homePageFeaturedArticles;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='component-blog-panel']//a[.='View More Articles']")
    @CacheLookup
    public WebElement homePageFeaturedArticlesButton;
    @FindBy(how = How.XPATH, using = "//footer[contains(@class, 'contain-content')]")
    @CacheLookup
    public WebElement homePageFooterSection;
    @FindBy(how = How.XPATH, using = "//div[@data-selector-type='component-sns-widget']")
    @CacheLookup
    public WebElement homepageSocialMediaBar;

    @Override
    public void clickOnCtaBtn(BaseSteps.CTAType ctaType, WebDriver driver) {
        WebElement ctabtn = null;
        switch (ctaType) {
            case CI_CTA:
                ctabtn = CICTABtn;
                break;
            case CC_CTA:
                ctabtn = CCCTABtn;
                break;
            case PL_CTA:
                ctabtn = PLCTABtn;
                break;
            case ORCRLoan_CTA:
                ctabtn = ORCRLoanCTABtn;
                break;
        }
        clickCtaBtn(ctabtn, driver);
    }

    @Override
    public void hoverNavBarMenu(String navbarMenu) {
        //Hover on navigation bar menus
        if (globalManager.display == DisplayType.MOBILE && !navbarMenu.equals("talkToUs")) {
            openMobileNavbar();
        }
        String navBarMenuDropDownAreaXpath = null;
        WebElement navbarElement = null;
        Actions actions = new Actions(globalManager.driver);
        switch (navbarMenu) {
            case "carInsurance":
                navbarElement = CINavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='Car Insurance']/following-sibling::div";
                actions.moveToElement(CINavBarMenu);
                break;
            case "creditCard":
                navbarElement = CCNavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='Credit Cards']/following-sibling::div";
                actions.moveToElement(CCNavBarMenu);
                break;
            case "personalLoan":
                navbarElement = PLNavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='Loans']/following-sibling::div";
                actions.moveToElement(PLNavBarMenu);
                break;
            case "articles":
                navbarElement = articlesNavBarMenu;
                navBarMenuDropDownAreaXpath = "//label[@for='Articles']/following-sibling::div";
                actions.moveToElement(articlesNavBarMenu);
                break;
            case "aboutUs":
                actions.click(aboutUsNavBarMenu);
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

    public boolean isCookiePolicyDisplayed(WebDriver driver) {
        if (seleniumUtil.elementExist(By.className("cookie-policy")))
            return cookiePolicyWrapper.isDisplayed();
        else
            return false;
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

    public WebElement getHomepageHeadingImage() {
        return (globalManager.display == DisplayType.MOBILE) ? homepageHeadingImageMobile : homepageHeadingImage;
    }

    public WebElement getFooterLink(String subFooter) {
        return seleniumUtil.getElement(By.xpath("//label[contains(.,'More')]/following-sibling::div//a[.='"+ subFooter +"']"));
    }

    public WebElement getMoneyMaxLogo() {
        By logoNew = By.xpath("//div[@data-selector-type='mobile-menu-icon']/following-sibling::div/a[1]");
        return (seleniumUtil.elementExist(logoNew)) ?
                moneyMaxLogoNew :
                (globalManager.display == DisplayType.MOBILE) ?
                       moneyMaxLogoMobileOld : moneyMaxLogoDesktopOld;
    }
}
