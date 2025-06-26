package stepdefinitions.th;

import enums.CountryType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import pageobjects.th.THHomePage;
import stepdefinitions.base.AbstractSteps;
import utils.SeleniumUtil;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.*;

@Slf4j
public class HomepageSteps extends AbstractSteps {
    THHomePage homePage;

    @Autowired
    public HomepageSteps(GlobalManager globalManager, SeleniumUtil seleniumUtil) {
        this.globalManager = globalManager;
        this.seleniumUtil = seleniumUtil;
        this.homePage = loadPageComponent(THHomePage.class);
    }

    @When("Hover pointer over TH {string} menu in the navigation bar")
    public void hoverPointerOverTHMenuInTheNavigationBar(String Category) throws PendingException {
//        setModHeaderExtension();
        homePage.hoverNavBarMenu(Category);
    }

    @And("Click on TH Car Insurance dropdown option")
    public void clickOnTHCarInsuranceDropdownOption() throws PendingException {
        clickElement(homePage.CIDropDownMenu);

    }

    @Then("Verify TH Car Insurance page is displayed")
    public void verifyTHCarInsurancePageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI_NEW_QUOTE, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @And("Click on TH Credit Card dropdown option")
    public void clickOnTHCreditCardDropdownOption() throws PendingException {
        clickElement(homePage.CCDropDownMenu);
    }

    @Then("Verify TH Credit Card page is displayed")
    public void verifyTHCreditCardPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CC_CASHCARD, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @And("Click on TH Personal Loans dropdown option")
    public void clickOnTHPersonalLoansDropdownOption() throws PendingException {
        clickElement(homePage.PLDropDownMenu);
    }

    @Then("Verify TH Personal Loans page is displayed")
    public void verifyTHPersonalLoansPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.PL, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @And("Click on TH {string} dropdown option")
    public void clickOnTHDropdownOption(String subArticle) throws PendingException{
        String subArticleTH;
        switch (subArticle){
            case "Car insurance" :
            default:
                subArticleTH = "ประกันภัย";
                break;
            case "Credit card" :
                subArticleTH = "บัตรต่างๆ";
                break;
            case "Personal loan" :
                subArticleTH = "สินเชื่อ";
                break;
            case "Lifestyle" :
                subArticleTH = "ไลฟ์สไตล์";
                break;
            case "Financial-tips" :
                subArticleTH = "เคล็ดลับการเงิน";
                break;

        }
        clickElementByLocator(By.xpath("//label[@for='บทความ']/following-sibling::div//a[contains(.,'"+ subArticleTH +"')]"));
    }

    @Then("Verify  TH {string} page is displayed")
    public void verifyTHPageIsDisplayed(String url) throws PendingException {
        verifyPageUrl(URLSlugs.ALL_ARTICLE + "/" + url, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @When("Click on TH About Us navigation bar menu")
    public void clickOnTHAboutUsNavigationBarMenu() throws PendingException {
        if (globalManager.display == DisplayType.MOBILE)
            homePage.openMobileNavbar();

        clickElement(homePage.aboutUsNavBarMenu);
    }

    @Then("Verify TH About page is displayed")
    public void verifyTHAboutPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.ABOUTUS, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @When("Click on TH Talk To Us navigation bar menu")
    public void clickOnTHTalkToUsNavigationBarMenu() throws PendingException {
        clickElement(homePage.talkToUsNavBarMenu);
//        homePage.hoverNavBarMenu("talkToUs");
        if (isMobile()) waitUntilElementVisible(By.xpath("//div[contains(@class, 'bg-black')]"));
    }

    @Then("Verify TH Talk To Us Section is displayed")
    public void verifyTHTalkToUsSectionIsDisplayed() throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP) {
            waitUntilElementVisible(By.xpath("//span[.='โทร: 02-653-0020']"));
            waitUntilElementVisible(By.xpath("//span[.='@MoneyGuruThailand']"));
            waitUntilElementVisible(By.xpath("//div[.='เวลาทำการ']"));
        } else {
            waitUntilElementVisible(By.xpath("//div[@class='text-green-500']/div[.='วันจันทร์ - ศุกร์']"));
            waitUntilElementVisible(By.xpath("//div[@class='text-green-500']/div[.='เวลา 8.30 - 18:00 น.']"));
            waitUntilElementVisible(By.xpath("//div[@class='relative z-50 p-2 m-auto bg-white rounded-lg shadow']/a[@href='tel:02-653-0020']/span[@class='p-1']"));
            waitUntilElementVisible(By.xpath("//div[@class='relative z-50 p-2 m-auto bg-white rounded-lg shadow']/a[@href='http://bit.ly/2ALS4f7']/span[@class='p-1']"));
        }
    }

    @When("Click on TH Webboard navigation bar menu")
    public void clickOnTHWebboardNavigationBarMenu() throws PendingException {
        if (globalManager.display == DisplayType.MOBILE)
            homePage.openMobileNavbar();

        clickElement(homePage.webboardNavBarMenu);
    }

    @Then("Verify TH Webboard Section is displayed")
    public void verifyTHWebboardSectionIsDisplayed() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        swithToWindow(1);
        assertTrue(getDriver().getTitle().contains("MoneyGuru.co.th Webboard"));
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @When("Scroll into More menu in the Moneyguru footer")
    public void scrollIntoMoreMenuInTheMoneyguruFooter() throws PendingException {
        if (globalManager.display == DisplayType.MOBILE) {
            homePage.openMobileFooterMoreMenu(seleniumUtil);
            waitUntilElementVisible(homePage.privacyPolicyMenu);
        }
        scrollIntoElement(homePage.privacyPolicyMenu);
    }

    private void clickHomePageMenu(WebElement element, String expectedUrlSegment) {
        clickElement(element);
        waitUntilFinishRedirectToURLWithOptionalTrailingSlash(getBaseUrl() + expectedUrlSegment);
    }

    @And("Click on TH Privacy Policy")
    public void clickOnTHPrivacyPolicy() throws PendingException {
        clickHomePageMenu(homePage.privacyPolicyMenu, URLSlugs.PRIVACY_POLICY);
    }

    @Then("Verify TH Privacy Policy page is displayed")
    public void verifyTHPrivacyPolicyPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.PRIVACY_POLICY, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @And("Click on TH Terms & Conditions")
    public void clickOnTHTermsConditions() throws PendingException {
        clickHomePageMenu(homePage.termConditionMenu, URLSlugs.TERM_AND_CONDITION);
    }

    @Then("Verify TH Terms & Conditions page is displayed")
    public void verifyTHTermsConditionsPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.TERM_AND_CONDITION, SeleniumUtil.VerifyMethod.SOFT);
        log.info("curl: " + getDriver().getCurrentUrl());
    }

    @Given("Open Article single page")
    public void openArticleSinglePage() throws PendingException {
        navigateInto(getBaseUrl() + URLSlugs.ARTICLE_CI_SINGLE_PAGE);
    }

    @When("Check for banner in artcle page")
    public void checkForBannerInArtclePage() throws PendingException {
        waitUntilElementVisible(homePage.bannerArticles);
        assertTrue(homePage.bannerArticles.isDisplayed());
    }

    @And("Click for banner")
    public void clickForBanner() throws PendingException {
        clickElement(homePage.bannerArticles);
    }

    @Then("Verify redirect in singsaver page")
    public void verifyRedirectInSingsaverPag() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));

        swithToWindow(1);
        seleniumUtil.verifyPageUrl("https://www.singsaver.com.sg/credit-card/best-deals?providers=citibank", SeleniumUtil.VerifyMethod.SOFT);
        log.info("redirect URL: " + getDriver().getCurrentUrl());
    }

    @When("user redirect to articles")
    public void userRedirectToArticles() throws PendingException {
        if(!frontBack(getDriver().getCurrentUrl()).equals("/")){
            log.info("list issue URL trailing slash: " + getDriver().getCurrentUrl());
        }
        setModHeaderExtension();
        navigateInto(getBaseUrl() + URLSlugs.ARTICLE_CI);
    }

    @And("check url article from page")
    public void checkUrlArticleFromPage() throws PendingException {
        if(!frontBack(getDriver().getCurrentUrl()).equals("/")){
            log.info("list issue URL trailing slash: " + getDriver().getCurrentUrl());
        }
    }

    @Then("Homepage headline and sub headline is displayed")
    public void homepageHeadlineAndSubHeadlineIsDisplayed() {
//        waitUntilElementVisible(phHomePage.homepageSubHeadline);
//        phHomePage.homepageHeadline.isDisplayed();
//        waitUntilElementVisible(phHomePage.homepageSubHeadline);
//        phHomePage.homepageSubHeadline.isDisplayed();
    }

    @Then("Homepage partners bar is displayed")
    public void homepagePartnersBarIsDisplayed() {
//        phHomePage.homepagePartnersBar.isDisplayed();
    }

    @Then("Homepage Latest Articles is displayed")
    public void homepageTestimonialsSectionIsDisplayed() {
//        phHomePage.homePageTestimonials.isDisplayed();
    }

    @Then("Homepage Youtube video section is displayed")
    public void homepageYoutubeVideoSectionIsDisplayed() {
//        phHomePage.homepageVideo.isDisplayed();
    }

    @Then("Homepage Moneymax is Accredited by Top Institutions section is displayed")
    public void homepageGetStartedStepsSectionIsDisplayed() {
//        phHomePage.homepageGetStartedSteps.isDisplayed();
    }

    @Then("Homepage testimonial section is displayed")
    public void homepageFeaturedArticlesSectionIsDisplayed() {
//        phHomePage.homePageFeaturedArticles.isDisplayed();
    }

    @Then("Homepage newsletter section is dis played")
    public void homepageNewsletterSectionIsDisPlayed() {
//        phHomePage.newsletterSection.isDisplayed();
    }

    @Then("Homepage footer section is displayed")
    public void homepageFooterSectionIsDisplayed() {
//        phHomePage.homePageFooterSection.isDisplayed();
    }

    @Then("Homepage social media bar section is displayed")
    public void homepageSocialMediaBarSectionIsDisplayed() {
//        phHomePage.homepageSocialMediaBar.isDisplayed();
    }

    @And("User clicks the MoneyMax logo")
    public void clickMoneyMaxLogo(){
//        waitUntilElementClickable(phHomePage.moneyMaxLogo);
//        clickElement(phHomePage.moneyMaxLogo);
    }

    @Then("Homepage business model section is displayed")
    public void homepageBusinessModelSectionIsDisplayed() {

    }

    @Then("Verify strailing slash and HTTPs from redirect page")
    public void verifyStrailingSlashFromRedirectPage() throws PendingException {
        List<WebElement> lastElement;
        List<String> urlNonSlash = new ArrayList<String>();
        List<String> urlHTTPs = new ArrayList<String>();
        List<String> checkURL = new ArrayList<String>();
        int k =0;
        int CountPagination = Integer.parseInt(seleniumUtil.getElement(By.xpath("//ul[@class='pagination']/li[1]/a[3]")).getText());
        for (int j=1; j<=CountPagination; j++){ //CountPagination
            if(j!=1) {
                clickElement(seleniumUtil.getElement(By.xpath("//a[.='" + j + "']")));
                waitUntilFinishRedirectToURLContains("articles");
            }
            lastElement = seleniumUtil.getElements(By.xpath("//div[@class='media blog']//li[2]"));
            for(int i=1; i<= lastElement.size(); i++){ //
                String attributeURL = seleniumUtil.getElement(By.xpath("//div[@class='col-sm-8 col-md-9 left-side']/div[" + i + "]//ul[@class='list-unstyled list-inline']/li[2]")).getText();
                k++;
                if (attributeURL.equals("")) {
                    log.info("page number [" + j + "] row to [" + i + "]");
                    checkURL.add(attributeURL);
                }
//                if (!checkLastString(getDriver().getCurrentUrl()).equals("https")) {
//                    log.info("list issue HTTPs: " + attributeURL);
//                    urlHTTPs.add(attributeURL);
//                }
//                if(!frontBack(attributeURL).equals("/")){
//                    log.info("list issue URL trailing slash: " + attributeURL);
//                    urlNonSlash.add(attributeURL);
//                }
            }
        }
//        log.info("total correct HTTPs: " + k);
//        log.info("total correct URL trailing slash: " + k);
//        log.info("total issue URL trailing slash: " + urlNonSlash.size());
//        log.info("total issue URL HTTPs: " + urlHTTPs.size());
        log.info("total issue date on articles: " + checkURL.size());
    }

    public String frontBack(String str) {
        if (str == "" || str == null)
            return "";
        return str.substring((str.length() - 1), str.length());
//        char lc = str.charAt(str.length() - 1);
//        return String.valueOf(lc);
    }

    public String checkLastString(String str) {
        if (str == "" || str == null || str.length() <= 32)
            return "";
        return str.substring(0, 33);
    }

    @When("user redirect to Non Blog")
    public void userRedirectToNonBlog() throws PendingException {
//        setModHeaderExtension();
        List<String> urlNonSlash = new ArrayList<String>();
        String[] urlNonBlog = {
                "/car-insurance/",
                "/car-insurance/new-quote/",
                "/car-insurance/results/",
                "/car-insurance/partners/msig-thai/",
                "/car-insurance/application-success/",

                "/credit-card/",
                "/credit-card/all/",
                "/credit-card/airmiles/",
                "/credit-card/cashcard/",
                "/credit-card/rewards/",
                "/credit-card/no-annual-fee/",
                "/credit-card/partners/citibank/",
                "/credit-card/partners/kbank/",
                "/credit-card/product/citibank/citi-cash-back?version=augmented/",
                "/credit-card/product/citibank/citi-prestige?version=standalone/",
                "/credit-card/application-success/",

                "/personal-loan/",
                "/personal-loan/car4cash/",
                "/personal-loan/car4cash/#carforcash/",
                "/personal-loan/car4cash/application-success/",
                "/personal-loan/results/",
                "/personal-loan/loan-details/",
                "/personal-loan/partners/citibank/",
                "/personal-loan/application-success/",

                "/about-us/",

                "/promotion/car-insurance/",
                "/promotion/credit-card/",
                "/promotion/personal-loan/",

                "/terms-and-conditions/",
                "/privacy-policy/",

                "/guide/เคลมประกันอย่างไร/",
                "/guide/พรบ-กับ-ประกันภัยรถยนต์/",
                "/guide/ประกันภัยรถยนต์มีกี่ปร/",
                "/guide/บัตรเครดิตคืออะไร/",
                "/guide/ขั้นตอนในการ-สมัครบัตรเ/",
                "/guide/คุณสมบัติของผู้สมัครบั/",
                "/guide/สินเชื่อบุคคลคืออะไร/",
                "/guide/สิ่งที่คุณต้องรู้ก่อนส/",
                "/guide/คุณสมบัติของผู้กู้สินเ/",

                "/car-insurance/partners/deves/",
                "/car-insurance/partners/sompo/",
                "/car-insurance/partners/lmginsurance/",
                "/car-insurance/partners/asset/",
                "/car-insurance/partners/bangkokinsurance/",
                "/car-insurance/partners/axa/",
                "/car-insurance/partners/seic/",
                "/car-insurance/partners/namsengins/",
                "/car-insurance/partners/thaipaiboon/",
                "/car-insurance/partners/tsi/",
                "/car-insurance/partners/msig-thai/",
                "/car-insurance/partners/viriyah/",
                "/car-insurance/partners/fwd/",
                "/car-insurance/partners/jpinsurance/",
                "/car-insurance/partners/muangthaiinsurance/",
                "/car-insurance/partners/chubb/",
                "/car-insurance/partners/thaipat/",
                "/car-insurance/partners/tokiomarine/",
                "/car-insurance/partners/asiainsurance/",
                "/car-insurance/partners/thaisri/",
                "/car-insurance/partners/mittare/",
                "/car-insurance/partners/dhipaya/",


                "/credit-card/partners/kbank/",
                "/credit-card/partners/citibank/",
                "/credit-card/partners/aeon/",
                "/credit-card/partners/kkp/",
                "/credit-card/partners/ttb/",
                "/credit-card/partners/ktc/",
                "/credit-card/partners/uob/",
                "/credit-card/partners/scb/",
                "/credit-card/partners/bay/",


                "/personal-loan/partners/cimb/",
                "/personal-loan/partners/kkp/",
                "/personal-loan/partners/kbj/",
                "/personal-loan/partners/uob/",
                "/personal-loan/partners/citibank/",
                "/personal-loan/partners/ttb/",
                "/personal-loan/partners/scb/",
                "/personal-loan/partners/ktb/",
                "/personal-loan/partners/ktc/",
                "/personal-loan/partners/bay/",
                "/personal-loan/partners/kbank/",
                "/personal-loan/partners/bbl/",

                "/articles/",
                "/articles/car-insurance/",
                "/articles/credit-card/",
                "/articles/lifestyle/",
                "/articles/financial-tips/",
                "/articles/personal-loan/",

                "/credit-card/product/kbank/kbank-xpress-cash/",
                "/credit-card/product/kbank/kbank-muang-thai-smile-pink-gold/",
                "/credit-card/product/kbank/kbank-line-point/",
                "/credit-card/product/kbank/jcb-kbank/",
                "/credit-card/product/kbank/jcb-kbank-gold/",
                "/credit-card/product/kbank/kbank-muang-thai-smile-pink/",
                "/credit-card/product/kbank/kbank-thammasat-classic/",
                "/credit-card/product/kbank/kbank-thammasat-gold/",
                "/credit-card/product/kbank/kbank-thammasat-platinum/",
                "/credit-card/product/kbank/kbank-amway-classic/",
                "/credit-card/product/kbank/kbank-amway-gold/",
                "/credit-card/product/kbank/kbank-amway-platinum/",
                "/credit-card/product/kbank/kbank-cga-sft-classic/",
                "/credit-card/product/kbank/kbank-cga-sft-gold/",
                "/credit-card/product/kbank/kbank-cga-sft-platinum/",
                "/credit-card/product/kbank/kbank-thai-chamber-of-commerce/",
                "/credit-card/product/kbank/kbank-bdms-platinum/",
                "/credit-card/product/kbank/kbank-bdms-gold/",
                "/credit-card/product/kbank/kbank-king-power-platinum/",
                "/credit-card/product/kbank/k-home-smiles-club-gold/",
                "/credit-card/product/kbank/k-home-smiles-club-platinum/",
                "/credit-card/product/kbank/kbank-unionpay-gold/",
                "/credit-card/product/kbank/kbank-unionpay-classic/",
                "/credit-card/product/kbank/kbank-unionpay-platinum/",
                "/credit-card/product/kbank/kbank-k-wave-visa/",
                "/credit-card/product/kbank/kbank-%20the-passion-visa-signature/",
                "/credit-card/product/kbank/kbank-mastercard-titanium/",
                "/credit-card/product/kbank/kbank-mastercard-classic/",
                "/credit-card/product/kbank/kbank-visa-classic/",
                "/credit-card/product/kbank/jcb-kbank-platinum/",
                "/credit-card/product/kbank/onesiam-kbank-visa-platinum/",
                "/credit-card/product/kbank/kbank-mastercard-platinum/",
                "/credit-card/product/kbank/kbank-visa-platinum/",
                "/credit-card/product/kbank/kbank-ppt-bluecard/",
                "/credit-card/product/kbank/kbank-shopee/",
                "/credit-card/product/kbank/kbank-mastercard-gold/",
                "/credit-card/product/kbank/kbank-visa-gold/",


                "/credit-card/product/citibank/citi-premier/",
                "/credit-card/product/citibank/citi-cash-back/",
                "/credit-card/product/citibank/citi-reward/",
                "/credit-card/product/citibank/citi-prestige/",
                "/credit-card/product/citibank/citi-royal-orchid-plus-preferred/",
                "/credit-card/product/citibank/citi-royal-orchid-plus-select/",
                "/credit-card/product/citibank/citi-lazada/",
                "/credit-card/product/citibank/citi-grab/",
                "/credit-card/product/citibank/citi-makro/",
                "/credit-card/product/citibank/citi-mercedes-benz/",
                "/credit-card/product/citibank/citi-ready-credit/",

                "/credit-card/product/aeon/aeon-classic-visa/",
                "/credit-card/product/aeon/aeon-gold-jcb/",
                "/credit-card/product/aeon/aeon-gold-mastercard/",
                "/credit-card/product/aeon/aeon-gold-visa/",
                "/credit-card/product/aeon/aeon-royal-orchid-plus-jcb-platinum/",
                "/credit-card/product/aeon/aeon-royal-orchid-plus-visa-platinum/",
                "/credit-card/product/aeon/aeon-royal-orchid-world-mastercard/",
                "/credit-card/product/aeon/aeon-big-c-world-mastercard/",
                "/credit-card/product/aeon/aeon-union-pay-platinum/",
                "/credit-card/product/aeon/aeon-digital-your-cash-a/",
                "/credit-card/product/aeon/aeon-j-premier-platinum/",
                "/credit-card/product/aeon/aeon-big-c-exclusive/",
                "/credit-card/product/aeon/aeon-club-thailand-jcb/",
                "/credit-card/product/aeon/aeon-club-thailand-mastercard/",
                "/credit-card/product/aeon/aeon-club-thailand-visa/",
                "/credit-card/product/aeon/aeon-b-quik-visa/",
                "/credit-card/product/aeon/aeon-m-gen-visa/",
                "/credit-card/product/aeon/aeon-big-c-platinum-visa/",
                "/credit-card/product/aeon/aeon-visa-olympic/",
                "/credit-card/product/aeon/aeon-classic-jcb/",
                "/credit-card/product/aeon/aeon-classic-mastercard/",

                "/credit-card/product/kkp/kkp-cash-card/",

                "/credit-card/product/ttb/ttb-royal-top-brass/",
                "/credit-card/product/ttb/ttb-so-smart/",
                "/credit-card/product/ttb/ttb-so-chill/",
                "/credit-card/product/ttb/ttb-so-fast/",
                "/credit-card/product/ttb/ttb-absolute/",
                "/credit-card/product/ttb/ttb-flash/",

                "/credit-card/product/ktc/ktc-bangchak-visa-platinum/",
                "/credit-card/product/ktc/citi-cashback-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-jcb-platinum/",
                "/credit-card/product/ktc/ktc-royal-orchid-plus-world-mastercard/",
                "/credit-card/product/ktc/ktc-royal-orchid-plus-visa-platinum/",
                "/credit-card/product/ktc/ktc-royal-orchid-plus-jcb-platinum/",
                "/credit-card/product/ktc/ktc-cashback-visa-platinum/",
                "/credit-card/product/ktc/ktc-toyota-sasa-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-thonburi-auto-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-thonburi-auto-visa-platinum/",
                "/credit-card/product/ktc/ktc-red-cross-nation-blood-centre-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-taweekit-supercenter-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-taweekit-complex-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-subaru-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-ssc-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-snp-2000-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-snp-2000-visa-platinum/",
                "/credit-card/product/ktc/ktc-senior-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-senior-visa-platinum/",
                "/credit-card/product/ktc/ktc-samitivej-hospital-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-samitivej-hospital-visa-platinum/",
                "/credit-card/product/ktc/ktc-royal-orchid-plus-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-rev-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-rev-visa-platinum/",
                "/credit-card/product/ktc/ktc-mini-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-klang-plaza-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-i-am-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-fico-visa-platinum/",
                "/credit-card/product/ktc/ktc-fairy-plaza-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-dhipaya-insurance-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-unionpay-diamond/",
                "/credit-card/product/ktc/ktc-unionpay-platinum/",
                "/credit-card/product/ktc/ktc-bnh-hospital-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-bnh-hospital-visa-platinum/",
                "/credit-card/product/ktc/ktc-big-camera-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-big-camera-visa-platinum/",
                "/credit-card/product/ktc/ktc-gmm-grammy-visa/",
                "/credit-card/product/ktc/ktc-bangkok-hospital-group-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-bangkok-hospital-group-visa-platinum/",
                "/credit-card/product/ktc/ktc-bangchak-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-vejthani-hospital-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-vejthani-hospital-visa-signature/",
                "/credit-card/product/ktc/ktc-bangkok-airways-jcb-platinum/",
                "/credit-card/product/ktc/ktc-bangkok-airways-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-bangkok-airways-visa-platinum/",
                "/credit-card/product/ktc/ktc-bangkok-airways-world-rewards-mastercard/",
                "/credit-card/product/ktc/ktc-x-bangkok-airways-world-rewards-mastercard/",
                "/credit-card/product/ktc/ktc-bangkok-airways-visa-signature/",
                "/credit-card/product/ktc/ktc-x-bangkok-airways-visa-signature/",
                "/credit-card/product/ktc/ktc-best-western-platinum-mastercard/",
                "/credit-card/product/ktc/ktc-visa-platinum/",
                "/credit-card/product/ktc/ktc-visa-signature/",
                "/credit-card/product/ktc/ktc-x-visa-signature/",
                "/credit-card/product/ktc/ktc-world-rewards-mastercard/",
                "/credit-card/product/ktc/ktc-x-world-rewards-mastercard/",
                "/credit-card/product/ktc/ktc-proud/",

                "/credit-card/product/uob/uob-yolo-platinum/",
                "/credit-card/product/uob/uob-cash-plus/",
                "/credit-card/product/uob/uob-ladys/",
                "/credit-card/product/uob/uob-ladys-solitaire/",
                "/credit-card/product/uob/uob-preferred-platinum/",
                "/credit-card/product/uob/uob-privi-miles-card/",


                "/credit-card/product/scb/scb-jcb-platinum/",
                "/credit-card/product/scb/scb-up2me/",
                "/credit-card/product/scb/scb-my-travel/",
                "/credit-card/product/scb/scb-family-plus/",
                "/credit-card/product/scb/scb-ultra-platinum-visa/",
                "/credit-card/product/scb/scb-beyond-platinum-mastercard/",
                "/credit-card/product/bay/krungsri-exclusive-signature/",
                "/credit-card/product/bay/krungsri-aia-visa/",
                "/credit-card/product/bay/krungsri-aia-visa-platinum/",
                "/credit-card/product/bay/krungsri-manchester-united-visa-platinum/",
                "/credit-card/product/bay/krungsri-siam-takashimaya-jcb/",
                "/credit-card/product/bay/krungsri-siam-takashimaya-visa/",
                "/credit-card/product/bay/krungsri-siam-takashimaya-finest/",
                "/credit-card/product/bay/krungsri-homepro-visa-platinum/",
                "/credit-card/product/bay/krungsri-lady-titanium/",
                "/credit-card/product/bay/krungsri-mastercard/",
                "/credit-card/product/bay/krungsri-visa/",
                "/credit-card/product/bay/krungsri-platinum-mastercard/",
                "/credit-card/product/bay/krungsri-platinum/",
                "/credit-card/product/bay/krungsri-jcb-platinum/",
                "/credit-card/product/bay/krungsri-signature/"
        };

        for (String s: urlNonBlog) {
            navigateInto(getBaseUrl() + s);
            if(!frontBack(getDriver().getCurrentUrl()).equals("/")){
                log.info("list issue URL trailing slash: " + getDriver().getCurrentUrl());
                urlNonSlash.add(getDriver().getCurrentUrl());
            }
        }
        log.info("total correct URL trailing slash: " + urlNonBlog.length);
        log.info("total issue URL trailing slash: " + urlNonSlash.size());
    }

    @Then("Verify url HTTPs and stailing slash")
    public void verifyUrlStailingSlash() throws PendingException {
//        setModHeaderExtension();
    }

//    @Then("Verify HTTPs form Content in the Article")
//    public void verifyHTTPsFormContentInTheArticle() throws PendingException {
////        setModHeaderExtension();
//        List<String> urlHTTPs = new ArrayList<String>();
//        String[] urlBlog = {
//                "/lifestyle/articles/%e0%b8%97%e0%b8%b4%e0%b8%9b%e0%b8%aa%e0%b9%8c%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1"
//        };
//
//        for (String s: urlBlog) {
//            navigateInto(getBaseUrl() + s);
//            getDriver().navigate().refresh();
//            waitUntilElementVisible(By.xpath("//div[@class='blogcontent']"));
//            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//div[@class='blogcontent']//a"));
//            List<String> listContentLink = new ArrayList<String>();
//            if(elementBlogLink.size() > 0){
//                for (WebElement we: elementBlogLink){
//                    String linkContent = we.getAttribute("href");
//                    if (checkLastString(linkContent).equals("http:")) {
//                        log.info("list issue Content : " + linkContent);
//                        listContentLink.add(linkContent);
//                    }
//                }
//            }
//            if (listContentLink.size() > 0){
//                log.info("list issue Content Articles HTTPs: " + getDriver().getCurrentUrl());
//                urlHTTPs.add(getDriver().getCurrentUrl());
//            }
//        }
//        log.info("Total correct URL Content Articles: " + urlBlog.length);
//        log.info("Total issue Content Articles HTTPs: " + urlHTTPs.size());
//    }



    @Then("Verify HTTPs form Content in the Article")
    public void verifyHTTPsFormContentInTheArticle() throws PendingException {
//        setModHeaderExtension();
        List<String> urlHTTPs = new ArrayList<String>();
        List<String> urlBlog = new ArrayList<String>();
        waitUntilElementVisible(By.xpath("//div[@class='blogcontent']"));
        List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//div[@class='blogcontent']//a"));
        List<String> listContentLink = new ArrayList<String>();
        if(elementBlogLink.size() > 0){
            for (WebElement we: elementBlogLink){
                String linkContent = we.getAttribute("href");
                if (checkLastString(linkContent).equals("http:")) {
                    log.info("list issue Content : " + linkContent);
                    listContentLink.add(linkContent);
                }
            }
        }
        if (listContentLink.size() > 0){
            log.info("list issue Content Articles HTTPs: " + getDriver().getCurrentUrl());
            urlHTTPs.add(getDriver().getCurrentUrl());
        }
        urlBlog.add(getDriver().getCurrentUrl());
        log.info("Total correct URL Content Articles: " + urlBlog.size());
        log.info("Total issue Content Articles HTTPs: " + urlHTTPs.size());
    }

//    @Then("Verify HTTPs form Content in the Article")
//    public void verifyHTTPsFormContentInTheArticle() throws PendingException {
////        setModHeaderExtension();
//        List<String> urlHTTPs = new ArrayList<String>();
//        String[] urlBlog = {
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-22-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%99-3-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-19-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-18-%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-17-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%a3%e0%b8%b8%e0%b8%9b%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2-%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%b2-39-%e0%b9%81%e0%b8%a5%e0%b8%b0-40-%e0%b8%97%e0%b8%b8%e0%b8%81%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-15-%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-14-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-14-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99-astrazeneca-%e0%b8%aa%e0%b8%b3%e0%b8%ab%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%ad%e0%b8%b2%e0%b8%aa%e0%b8%b2%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b8%8a%e0%b8%b5%e0%b8%9e%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b8%a0%e0%b8%b1%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%94%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-12-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-12-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%82%e0%b8%ad%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%ab%e0%b8%a3%e0%b8%b7%e0%b8%ad%e0%b8%95%e0%b8%81%e0%b8%87%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%82%e0%b8%ad%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%ab%e0%b8%a3%e0%b8%b7%e0%b8%ad%e0%b8%95%e0%b8%81%e0%b8%87%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-10-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-9-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%98%e0%b8%99%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b8%aa%e0%b8%b4%e0%b8%99-%e0%b8%99%e0%b8%b2%e0%b8%99-6-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%96%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-8-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-6-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-5-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%97%e0%b8%b3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%a5%e0%b8%81%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-4-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-3-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%99%e0%b8%b1%e0%b8%87%e0%b8%aa%e0%b8%b7%e0%b8%ad%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b9%84%e0%b8%97%e0%b8%a2-coe/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%99%e0%b8%b1%e0%b8%87%e0%b8%aa%e0%b8%b7%e0%b8%ad%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b9%84%e0%b8%97%e0%b8%a2-coe/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-1-%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-1-%e0%b8%aa-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19%e0%b8%9f%e0%b8%a3%e0%b8%b5-%e0%b8%97%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-1-%e0%b8%aa-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19%e0%b8%9f%e0%b8%a3%e0%b8%b5-%e0%b8%97%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-31-%e0%b8%81-%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-31/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-30/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-29/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89%e0%b9%84%e0%b8%82%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b9%80%e0%b8%8a%e0%b9%88%e0%b8%b2%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%ad%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%84%e0%b8%8b%e0%b8%84%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-28/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-28/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-27/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-26/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%87%E0%B8%AB%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%aa%e0%b8%b4%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-25/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%94%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-24-25-%e0%b9%81%e0%b8%a5%e0%b8%b0-28-%e0%b8%81-%e0%b8%84-%e0%b8%99%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-24/?PurgeAll=1",
//                "/credit-card/articles/%e0%b9%80%e0%b8%8a%e0%b9%88%e0%b8%b2%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b8%81%e0%b8%b1%e0%b8%9a%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%8b%e0%b8%b4%e0%b8%95%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%9e%e0%b8%a3%e0%b9%89%e0%b8%ad%e0%b8%a1%e0%b8%82%e0%b8%99%e0%b8%b2%e0%b8%94%e0%b9%84%e0%b8%ab%e0%b8%99%e0%b8%96%e0%b8%b6%e0%b8%87%e0%b8%88%e0%b8%b0%e0%b8%82%e0%b8%ad%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-23/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-22-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-22-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%8a%e0%b8%a3%e0%b9%8c%e0%b8%ad%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%84%e0%b8%b4%e0%b8%94%e0%b8%94%e0%b8%ad%e0%b8%81%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-21/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-20/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-19/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-18-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-18/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%90%e0%b8%b2%e0%b8%99-sha-plus/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19-%e0%b8%aa%e0%b8%b2%e0%b8%a2%e0%b8%9e%e0%b8%b1%e0%b8%99%e0%b8%98%e0%b8%b8%e0%b9%8c%e0%b9%80%e0%b8%94%e0%b8%a5%e0%b8%95%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-16/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%8b%e0%b8%b4%e0%b9%82%e0%b8%99%e0%b8%9f%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%a1%e0%b8%9f%e0%b8%a3%e0%b8%b5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-15-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-15/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%99%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%b2-33-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-10000-%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-14/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%82%e0%b8%ab%e0%b8%a5%e0%b8%94%e0%b9%80%e0%b8%ad%e0%b8%81%e0%b8%aa%e0%b8%b2%e0%b8%a3%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%80%e0%b8%a7%e0%b8%a5%e0%b8%b2%e0%b9%80%e0%b8%84%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%9f%e0%b8%b4%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a1%e0%b8%b2%e0%b8%96%e0%b8%b6%e0%b8%87%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%9c%e0%b8%aa%e0%b8%a1%e0%b8%ad%e0%b8%b1%e0%b8%a5%e0%b8%9f%e0%b9%88%e0%b8%b2-%e0%b9%80%e0%b8%94%e0%b8%a5%e0%b8%95%e0%b9%89%e0%b8%b2-%e0%b8%a5%e0%b9%88%e0%b8%b2%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b9%80%e0%b8%88%e0%b8%ad-7-%e0%b8%84%e0%b8%99%e0%b9%83%e0%b8%99%e0%b9%84%e0%b8%97%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%89%e0%b8%b5%e0%b8%94-sinovac-%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b9%82%e0%b8%94%e0%b8%aa%e0%b8%a0%e0%b8%b9%e0%b8%a1%e0%b8%b4%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%88%e0%b8%b0%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%82%e0%b8%99%e0%b8%b2%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%b1%e0%b8%9a%e0%b8%95%e0%b8%b2%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%ad%e0%b8%b2%e0%b8%88%e0%b9%81%e0%b8%88%e0%b8%81%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1-3000-%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-13/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%94%e0%b8%aa%e0%b8%b3%e0%b8%ab%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%84%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-7%e0%b8%9e%e0%b8%b1%e0%b8%99%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-12-18-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-11/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-10/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a%e0%b8%84%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b9%83%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%88%e0%b8%b3%e0%b8%9b%e0%b8%b5-2564/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b2%e0%b8%a8%e0%b8%a5%e0%b9%87%e0%b8%ad%e0%b8%81%e0%b8%94%e0%b8%b2%e0%b8%a7%e0%b8%99%e0%b9%8c-14-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%88%e0%b8%b3%e0%b8%81%e0%b8%b1%e0%b8%94%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%99-%e0%b8%a1-33-%e0%b9%83%e0%b8%99-4-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%a8%e0%b8%a3%e0%b8%a9%e0%b8%90%e0%b8%81%e0%b8%b4%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%95%e0%b8%b5%e0%b8%a2%e0%b8%87%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%9b%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-9-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b8%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b8%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%95%e0%b8%a3-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-9-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%a1%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%a3%e0%b8%b8%e0%b8%99%e0%b9%81%e0%b8%a3%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%81%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19-%e0%b8%95%e0%b8%b2%e0%b8%a1%e0%b8%aa%e0%b8%b5%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%86/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-8-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%99-%e0%b8%a1-33-%e0%b9%83%e0%b8%99-4-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%a8%e0%b8%a3%e0%b8%a9%e0%b8%90%e0%b8%81%e0%b8%b4%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%99-%e0%b8%a1-33-%e0%b9%83%e0%b8%99-4-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%a8%e0%b8%a3%e0%b8%a9%e0%b8%90%e0%b8%81%e0%b8%b4%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-9-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b8%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b8%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%95%e0%b8%a3-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-9-%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%a1%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%a3%e0%b8%b8%e0%b8%99%e0%b9%81%e0%b8%a3%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%81%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19-%e0%b8%95%e0%b8%b2%e0%b8%a1%e0%b8%aa%e0%b8%b5%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%86/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-8-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%9419/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%97%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-7-%e0%b8%81-%e0%b8%84-64/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%88%e0%b8%b1%e0%b8%94%e0%b8%aa%e0%b8%a3%e0%b8%a3%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%8b%e0%b8%b4%e0%b9%82%e0%b8%99%e0%b8%9f%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%a1-%e0%b8%84%e0%b8%a3%e0%b8%b1%e0%b9%89%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88-3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%94%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%ad%e0%b8%9a3-%e0%b8%87%e0%b8%a7%e0%b8%94%e0%b9%81%e0%b8%a3%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%88%E0%B8%AD%E0%B8%87%E0%B8%89%E0%B8%B5%E0%B8%94%E0%B8%A7%E0%B8%B1%E0%B8%84%E0%B8%8B%E0%B8%B5%E0%B8%99%E0%B9%82%E0%B8%A1%E0%B9%80%E0%B8%94%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%99%E0%B8%B2%E0%B9%82%E0%B8%A3%E0%B8%87%E0%B8%9E%E0%B8%A2%E0%B8%B2%E0%B8%9A%E0%B8%B2%E0%B8%A5%E0%B8%88%E0%B8%B8%E0%B8%AC%E0%B8%B2%E0%B8%A3%E0%B8%B1%E0%B8%95%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b0%e0%b8%a2%e0%b8%b2%e0%b8%a7/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%a5%e0%b8%94%e0%b8%88%e0%b8%b2%e0%b8%81%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-citi/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%81%E0%B8%84%E0%B8%8A%E0%B8%88%E0%B8%AD%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b8%aa%e0%b8%ad%e0%b8%9a%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad-8/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%b1%e0%b8%81%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%ad%e0%b8%a2%e0%b8%b9%e0%b9%88%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b9%81%e0%b8%9a%e0%b8%9a-home-isolation/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-2564/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%8a%e0%b8%94%e0%b9%80%e0%b8%8a%e0%b8%a2%e0%b9%81%e0%b8%a3%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1-7-%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%a3%e0%b8%b2%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b9%87%e0%b8%ad%e0%b8%81%e0%b8%94%e0%b8%b2%e0%b8%a7%e0%b8%99%e0%b9%8c%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%9b%e0%b8%a3%e0%b8%b4%e0%b8%a1%e0%b8%93%e0%b8%91%e0%b8%a5-%e0%b9%80%e0%b8%a3%e0%b8%b4%e0%b9%88%e0%b8%a1-28-%e0%b8%a1%e0%b8%b4%e0%b8%96%e0%b8%b8%e0%b8%99%e0%b8%b2%e0%b8%a2%e0%b8%99-2564/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%9f%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%a3%e0%b8%99%e0%b8%94%e0%b9%8c/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-2564/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-2564/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%8a%e0%b8%94%e0%b9%80%e0%b8%8a%e0%b8%a2%e0%b9%81%e0%b8%a3%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1-7-%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%a3%e0%b8%b2%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b9%87%e0%b8%ad%e0%b8%81%e0%b8%94%e0%b8%b2%e0%b8%a7%e0%b8%99%e0%b9%8c%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%9b%e0%b8%a3%e0%b8%b4%e0%b8%a1%e0%b8%93%e0%b8%91%e0%b8%a5-%e0%b9%80%e0%b8%a3%e0%b8%b4%e0%b9%88%e0%b8%a1-28-%e0%b8%a1%e0%b8%b4%e0%b8%96%e0%b8%b8%e0%b8%99%e0%b8%b2%e0%b8%a2%e0%b8%99-2564/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%9f%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%a3%e0%b8%99%e0%b8%94%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%a3%e0%b8%81%e0%b8%8e%e0%b8%b2%e0%b8%84%e0%b8%a1-64-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1-1200-%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b8%a2%e0%b8%b7%e0%b8%99%e0%b8%a2%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%95%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%9f%e0%b8%aa3-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b8%88%e0%b8%ad%e0%b8%87%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99-%e0%b8%8b%e0%b8%b4%e0%b9%82%e0%b8%99%e0%b8%9f%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%a1-%e0%b8%aa%e0%b8%b3%e0%b8%ab%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%8a%e0%b8%b2%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a5%e0%b8%94%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%94%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad-25-%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a0%e0%b8%b2%e0%b8%9e%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b8%8b%e0%b8%b4%e0%b9%82%e0%b8%99%e0%b9%81%e0%b8%a7%e0%b8%84%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%8b%e0%b8%b4%e0%b9%82%e0%b8%99%e0%b8%9f%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%a1/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b9%81%e0%b8%9a%e0%b8%87%e0%b8%81%e0%b9%8c%e0%b8%a3%e0%b8%b1%e0%b8%90%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%a5%e0%b8%94%e0%b8%94%e0%b8%ad%e0%b8%81%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad-0-%e0%b8%99%e0%b8%b2%e0%b8%99-6-%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e2%80%8b/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%80%e0%b8%9f%e0%b8%aa-2-%e0%b8%98%e0%b8%81%e0%b8%aa-%e0%b8%9b%e0%b8%a5%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%81%e0%b8%b9%e0%b9%89-1-2-%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%80%e0%b8%9f%e0%b8%aa-2-%e0%b8%98%e0%b8%81%e0%b8%aa-%e0%b8%9b%e0%b8%a5%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%81%e0%b8%b9%e0%b9%89-1-2-%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%81%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%9a%e0%b8%b2%e0%b8%97%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b8%b5%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%8a%e0%b9%89%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%82%e0%b8%84%e0%b8%a3%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b8%81%e0%b8%b3%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-1200-%e0%b8%9a%e0%b8%b2%e0%b8%97/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%9c%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%84%e0%b8%ab%e0%b8%a7-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%99%e0%b8%b1%e0%b8%94%e0%b8%ab%e0%b8%a1%e0%b8%b2%e0%b8%a2%e0%b8%82%e0%b8%ad%e0%b8%89%e0%b8%b5%e0%b8%84%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%ad%e0%b8%87%e0%b8%84%e0%b9%8c%e0%b8%81%e0%b8%a3-%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%81%e0%b8%a5%e0%b8%b8%e0%b9%88%e0%b8%a1%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%a9%e0%b8%b1%e0%b8%97/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a1%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%94%E0%B9%87%E0%B8%81%E0%B8%88%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%B8%E0%B8%A1%E0%B8%B1%E0%B8%95%E0%B8%B4%E0%B9%84%E0%B8%A7?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-19/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%b8%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%8a%e0%b8%b4%e0%b8%87%e0%b8%a3%e0%b8%b8/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b9%83%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%97%e0%b8%b3%e0%b8%9b/?PurgeAll=1",
//                "/personal-loan/articles/kashjoy-%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%b8%e0%b8%84%e0%b8%94%e0%b8%b4%e0%b8%88%e0%b8%b4%e0%b8%97%e0%b8%b1%e0%b8%a5/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a2%e0%b8%81%e0%b9%80%e0%b8%a5%e0%b8%b4%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a2%e0%b8%b7%e0%b8%99%e0%b8%a2%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%95%e0%b8%99%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a3%e0%b8%b1/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b4%e0%b8%95%e0%b8%b5/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%a2%e0%b8%b6%e0%b8%94-%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a3%e0%b9%88%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%84%e0%b8%a3%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3-%e0%b8%a2%e0%b8%b4/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b9%83%e0%b8%9a%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-18/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%84%e0%b8%99%e0%b8%95%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%94%e0%b8%aa%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%a1%e0%b8%97%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%96%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%94%e0%b8%aa%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%a1%e0%b8%97%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%94%e0%b8%aa%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%a1%e0%b8%97%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%aa%e0%b8%b3%e0%b8%ab/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-17/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%b1%e0%b8%90%e0%b9%81%e0%b8%88%e0%b8%87%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2%e0%b9%82/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%8d%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%82%e0%b8%97%e0%b9%80%e0%b8%84-2/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%a1%e0%b8%ab%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%81%e0%b8%81%e0%b9%89/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad-sme-%e0%b8%97%e0%b9%88%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%8d%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%82%e0%b8%97%e0%b9%80%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%a3%e0%b8%b1%e0%b8%9a-sms-%e0%b8%a5%e0%b8%87%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-17/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%81%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%9e%e0%b8%a5%e0%b8%b4%e0%b9%80%e0%b8%84%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%9b%e0%b9%8b%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%99%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%9a%e0%b8%b9%e0%b9%82%e0%b8%a3%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87%e0%b8%9c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99%e0%b8%aa%e0%b8%a7%e0%b8%b1%e0%b8%aa%e0%b8%94%e0%b8%b4%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%9b%e0%b9%8a%e0%b8%9b%e0%b8%8b%e0%b8%b5%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%b9%e0%b8%81%e0%b8%88%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%b9%e0%b9%89-%e0%b8%a5%e0%b8%b2%e0%b8%89%e0%b8%b5%e0%b8%84%e0%b8%a7%e0%b8%b1%e0%b8%84/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%8d%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%82%e0%b8%97-3/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%b9%e0%b9%82%e0%b8%ad%e0%b8%9a-6/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a2%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%a2%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b9%84%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%95%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2-%e0%b8%97%e0%b8%b8/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%8d%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%82%e0%b8%97-2/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a3%e0%b8%96%e0%b8%ab%e0%b8%b2%e0%b8%a2%e0%b8%88%e0%b8%b2%e0%b8%81%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b9%82%e0%b8%88%e0%b8%a3%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1-%e0%b9%84/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3100621?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%8d%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%82%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%b1%e0%b8%90%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%88%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%81%e0%b8%88%e0%b8%9a/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-16/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-16/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%99%e0%b8%b0%e0%b8%99%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%991-%e0%b8%97/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%946221?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%9E%E0%B8%B4%E0%B9%88%E0%B8%A16%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%88%E0%B8%AD%E0%B8%87%E0%B8%89%E0%B8%B5%E0%B8%94%E0%B8%A7%E0%B8%B1%E0%B8%84%E0%B8%8B%E0%B8%B5%E0%B8%99%E0%B9%82%E0%B8%A1%E0%B9%80%E0%B8%94%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%99%E0%B8%B2?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b4%e0%b8%95%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%a1%e0%b8%ab%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%84%e0%b8%81%e0%b8%a5%e0%b9%88%e0%b9%80%e0%b8%81%e0%b8%a5/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%83%e0%b8%9a%e0%b8%aa%e0%b8%b1%e0%b9%88%e0%b8%87%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%b8%e0%b9%89%e0%b8%99%e0%b8%ad%e0%b8%99%e0%b8%b8%e0%b8%a1%e0%b8%b1%e0%b8%95%e0%b8%b4-%e0%b9%80%e0%b8%95%e0%b8%b4%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%97%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%a5-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-16/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b8%b8%e0%b8%a1%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%84%e0%b8%a7%e0%b9%83%e0%b8%99-1-%e0%b8%a7%e0%b8%b1-2/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1-33-%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%81%e0%b8%b1%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1-33-%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%81%e0%b8%b1%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99-3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%a1%e0%b8%b4%e0%b8%96%e0%b8%b8%e0%b8%99%e0%b8%b2%e0%b8%a2%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99%e0%b8%b0%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%80%e0%b8%a3-3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%a2%e0%b8%b2%e0%b8%a2%e0%b9%80%e0%b8%a7%e0%b8%a5%e0%b8%b2%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad-7/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b8%87%e0%b9%88-5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b8%e0%b8%97%e0%b8%98%e0%b9%8c%e0%b8%81%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%a5%e0%b8%b3-%e0%b8%aa%e0%b8%b1%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%9a%e0%b8%97%e0%b8%a7/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b8%a1%e0%b8%b4%e0%b8%96%e0%b8%b8%e0%b8%99%e0%b8%b2%e0%b8%a2%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99%e0%b8%b0%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%80%e0%b8%a3-3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%a2%e0%b8%b2%e0%b8%a2%e0%b9%80%e0%b8%a7%e0%b8%a5%e0%b8%b2%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad-7/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b8%87%e0%b9%88-5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b8%e0%b8%97%e0%b8%98%e0%b9%8c%e0%b8%81%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%a5%e0%b8%b3-%e0%b8%aa%e0%b8%b1%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%9a%e0%b8%97%e0%b8%a7/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a3%e0%b9%88%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3-%e0%b8%9e/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1-33-%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%95%e0%b8%b1%e0%b9%89%e0%b8%87%e0%b8%ab-2/?PurgeAll=1",
//                "/credit-card/articles/6-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99%e0%b8%9b%e0%b8%a5%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%99%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%9a/?PurgeAll=1",
//                "/travel-insurance/articles/%e0%b8%96%e0%b8%99%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%96%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b9%83%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%99%e0%b8%a7%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%99%e0%b8%a7%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99%e0%b8%b0%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%80%e0%b8%a3-2/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b8%a5%e0%b8%b9%e0%b8%81%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89-%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99%e0%b8%b0%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%80%e0%b8%a3/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%88-2/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b8%b8%e0%b8%a1%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%84%e0%b8%a7%e0%b9%83%e0%b8%99-1-%e0%b8%a7%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%95%e0%b8%9e%e0%b8%b7%e0%b9%89%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b9%82/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-15/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%a2%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%82%e0%b8%a3%e0%b8%87%e0%b8%9e%e0%b8%a2%e0%b8%b2%e0%b8%9a%e0%b8%b2%e0%b8%a5%e0%b8%a3%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99%e0%b8%b0%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%80%e0%b8%a3%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99-14/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-ktc-%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%a5%e0%b8%81%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b8%b7%e0%b8%ad%e0%b8%ad%e0%b8%b0/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%95%e0%b8%81%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%ab/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b3%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b8%aa%e0%b8%b4-3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3-4/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b3%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b3%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3-4/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%95%e0%b9%89-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%a3%e0%b8%b8%e0%b8%9b%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1-33-%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%81%e0%b8%94%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b9%83%e0%b8%9a%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b-3/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%8a%e0%b8%87%e0%b9%81%e0%b8%81%e0%b9%89-%e0%b8%9e-%e0%b8%a3-%e0%b8%9a-%e0%b8%99%e0%b8%b3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa/?PurgeAll=1",
//                "/credit-card/articles/%e0%b9%83%e0%b8%84%e0%b8%a3%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%84%e0%b8%ab%e0%b8%a7%e0%b8%a1%e0%b8%b2%e0%b8%97%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%81%e0%b8%b9%e0%b9%89-%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b4%e0%b8%95%e0%b8%b4%e0%b9%89-%e0%b8%a3-2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b8%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b8%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%95%e0%b8%a3%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%AD%E0%B9%80%E0%B8%AD%E0%B8%AA%E0%B9%80%E0%B8%AD%E0%B9%87%E0%B8%99%E0%B9%84%E0%B8%9F%E0%B9%81%E0%B8%99%E0%B8%99%E0%B8%8B%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a2%e0%b8%b5%e0%b8%a2%e0%b8%a7%e0%b8%a2%e0%b8%b2-%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%96%e0%b8%b2%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%89%e0%b8%b5%e0%b8%94%e0%b8%a7%e0%b8%b1%e0%b8%84%e0%b8%8b%e0%b8%b5%e0%b8%99%e0%b9%82%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b9%80%e0%b8%a3%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b8%95%e0%b9%89%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97-8/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%88%E0%B8%AD%E0%B8%87%E0%B8%89%E0%B8%B5%E0%B8%94%E0%B8%A7%E0%B8%B1%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94-%e0%b8%aa%e0%b8%b5%e0%b9%81%e0%b8%94%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%a1%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%b1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%84%e0%b8%9f%e0%b9%84%e0%b8%ab%e0%b8%a1%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%88%e0%b8%b2%e0%b8%81%e0%b8%aa%e0%b8%b2%e0%b9%80/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9e%e0%b8%a3%e0%b8%b2%e0%b8%b0%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%88%e0%b8%b6%e0%b8%87%e0%b8%88%e0%b8%b3%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%88%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-%e0%b9%83%e0%b8%ab/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b9%81%e0%b8%97%e0%b8%99%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b8%e0%b8%9b%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b9%8c%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A164?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B1%E0%B8%A7%E0%B8%AB%E0%B8%A5-2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AE%E0%B8%AD%E0%B8%99%E0%B8%94%E0%B9%89%E0%B8%B2%E0%B9%80%E0%B8%95%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%A1%E0%B9%80%E0%B8%A5%E0%B8%B4%E0%B8%81%E0%B8%9C%E0%B8%A5%E0%B8%B4%E0%B8%95%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-9/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%86%e0%b9%88%e0%b8%b2%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b9%84%e0%b8%a7%e0%b8%a3%e0%b8%b1%e0%b8%aa%e0%b9%82%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94-%e0%b8%aa%e0%b8%b5%e0%b9%81%e0%b8%94%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%a1%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b8%88%e0%b8%b1%e0%b8%87%e0%b8%ab%e0%b8%a7%e0%b8%b1%e0%b8%94-%e0%b8%aa%e0%b8%b5%e0%b9%81%e0%b8%94%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%a1%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b8%b1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9e%e0%b8%a3%e0%b8%b2%e0%b8%b0%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%88%e0%b8%b6%e0%b8%87%e0%b8%88%e0%b8%b3%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%88%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-%e0%b9%83%e0%b8%ab/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b9%81%e0%b8%97%e0%b8%99%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b8%e0%b8%9b%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b9%8c%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A164?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B1%E0%B8%A7%E0%B8%AB%E0%B8%A5-2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AE%E0%B8%AD%E0%B8%99%E0%B8%94%E0%B9%89%E0%B8%B2%E0%B9%80%E0%B8%95%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%A1%E0%B9%80%E0%B8%A5%E0%B8%B4%E0%B8%81%E0%B8%9C%E0%B8%A5%E0%B8%B4%E0%B8%95%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-9/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%86%e0%b9%88%e0%b8%b2%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b9%84%e0%b8%a7%e0%b8%a3%e0%b8%b1%e0%b8%aa%e0%b9%82%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b8%95%e0%b8%b4%e0%b8%99%e0%b8%b2%e0%b8%84%e0%b8%b4%e0%b8%99%e0%b8%a0%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b9%82%e0%b8%84/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-ktc-%e0%b8%a2%e0%b8%b1/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%82%e0%b8%b2%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b9%84%e0%b8%9b%e0%b9%81%e0%b8%a5/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%82%E0%B8%B2%E0%B8%94%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B9%82%E0%B8%A2%E0%B8%8A%E0%B8%99%E0%B9%8C%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97-6/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%9419-%e0%b9%81%e0%b8%9a%e0%b8%9a/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%b8%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b8%e0%b8%99%e0%b8%9a-7/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%9419%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%A3%E0%B8%B1%E0%B8%90%E0%B8%A2%E0%B9%89%E0%B8%B3%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B8%E0%B8%81%E0%B8%A3%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%A3%E0%B8%B1%E0%B8%90%E0%B8%A2%E0%B9%89%E0%B8%B3%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B8%E0%B8%81%E0%B8%A3%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%A5%E0%B8%B3%E0%B9%82%E0%B8%9E%E0%B8%87?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%84%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%9915?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%82%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B8%A3%E0%B8%B0%E0%B8%A2%E0%B8%B0%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%94%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9f%e0%b8%a3%e0%b8%b5%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%a1%e0%b8%a9/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%81%E0%B8%88%E0%B8%81%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%95%E0%B8%B4%E0%B8%A1%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%A9?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%881%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%a3-3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a4%e0%b8%81%e0%b8%a9%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%a1%e0%b8%a9%e0%b8%b2%e0%b8%a2%e0%b8%99-2564/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%84%e0%b8%b2%e0%b8%94%e0%b8%a1%e0%b8%b2%e0%b9%80/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3%e0%b8%b6%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%84%e0%b8%b2%e0%b8%94%e0%b8%a1%e0%b8%b2%e0%b9%80/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B9%88%E0%B8%AD%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%94%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1-33%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%87%E0%B8%A7%E0%B8%94%E0%B9%80%E0%B8%94%E0%B8%B5%E0%B8%A2%E0%B8%A77%E0%B8%9E%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%87%E0%B8%A7%E0%B8%943%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%82%E0%B8%AD%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%81%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B8%95%E0%B8%B4%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B4%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%97%E0%B8%A3%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%94%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B018%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B9%81%E0%B8%9E%E0%B9%89%E0%B8%A7%E0%B8%B1%E0%B8%84%E0%B8%8B%E0%B8%B5%E0%B8%99%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%9419?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3-2/?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%81%E0%B8%99%E0%B8%A7%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%97%E0%B8%B3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B9%80%E0%B8%9F%E0%B8%AA330%E0%B8%A5%E0%B9%89%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3-2/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3-2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B9%80%E0%B8%9F%E0%B8%AA330%E0%B8%A5%E0%B9%89%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B8%A3%E0%B8%AD%E0%B8%A1%E0%B8%B4%E0%B8%AA%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B8%A2%E0%B8%B7%E0%B8%A1%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%89%E0%B8%B8%E0%B8%81%E0%B9%80%E0%B8%89%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%B1%E0%B8%94%E0%B8%81%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B8%84%E0%B8%B8%E0%B8%93%E0%B8%AA%E0%B8%A1%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%81%E0%B8%99%E0%B8%B0%E0%B8%99%E0%B8%B3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B8%87%E0%B9%88%E0%B8%B2%E0%B8%A2speedyloan?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%87%E0%B8%A7%E0%B8%942%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8B%E0%B8%B4%E0%B8%95%E0%B8%B5%E0%B9%89%E0%B9%81%E0%B8%84%E0%B8%8A%E0%B9%81%E0%B8%9A%E0%B9%87%E0%B8%81?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B8%89%E0%B8%B8%E0%B8%81%E0%B9%80%E0%B8%89%E0%B8%B4%E0%B8%99%E0%B8%98%E0%B8%81%E0%B8%AA?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%87%E0%B8%A7%E0%B8%94%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8811%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%AB%E0%B8%A5%E0%B8%B2%E0%B8%A2%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%9C%E0%B8%A5%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B8%A2%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%82%E0%B8%B1%E0%B9%89%E0%B8%99%E0%B8%95%E0%B9%88%E0%B8%B3%E0%B8%82%E0%B8%AD%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%97%E0%B8%B3%E0%B9%84%E0%B8%A1%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B9%80%E0%B8%9F%E0%B8%AA3?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95ktc%E0%B8%9C%E0%B9%88%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%87%E0%B8%A7%E0%B8%941?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%87%E0%B8%A7%E0%B8%944%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95ktc%E0%B8%AD%E0%B8%99%E0%B8%B8%E0%B8%A1%E0%B8%B1%E0%B8%95%E0%B8%B4%E0%B9%84%E0%B8%A7?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95ktc%E0%B8%AD%E0%B8%99%E0%B8%B8%E0%B8%A1%E0%B8%B1%E0%B8%95%E0%B8%B4%E0%B9%84%E0%B8%A7?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%b2%e0%b8%a2-3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%97%E0%B8%A3%E0%B8%B9%E0%B8%A1%E0%B8%B5%E0%B8%8464?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%8A%E0%B8%B3%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%A1%E0%B8%B5%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%881%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%B5%E0%B8%8464?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%97%E0%B8%B4%E0%B8%AA%E0%B9%82%E0%B8%81%E0%B9%89%E0%B8%AD%E0%B8%AD%E0%B9%82%E0%B8%95%E0%B9%89%E0%B9%81%E0%B8%84%E0%B8%8A%E0%B8%A1%E0%B8%B5%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%81%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%98%E0%B8%81%E0%B8%AA%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B025%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%A2%E0%B8%B9%E0%B9%82%E0%B8%AD%E0%B8%9A%E0%B8%B5%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%88/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-7/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-7/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B02000?PurgeAll=1",
//                "/financial-tips/articles/%E0%B9%81%E0%B8%81%E0%B9%89%E0%B8%9B%E0%B8%B1%E0%B8%8D%E0%B8%AB%E0%B8%B2%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%99%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%9A?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B9%89%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%81%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B8%95%E0%B8%B4%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%81%E0%B8%AA%E0%B8%B5%E0%B8%A3%E0%B8%96%E0%B8%9B%E0%B8%B564?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B8%84%E0%B8%99%E0%B8%97%E0%B8%B1%E0%B9%88%E0%B8%A7%E0%B9%84%E0%B8%9B?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A1%E0%B8%AB%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%84%E0%B8%81%E0%B8%A5%E0%B9%88%E0%B9%80%E0%B8%81%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A310%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A310%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%AB%E0%B8%A7%E0%B9%89%E0%B9%80%E0%B8%88%E0%B9%89%E0%B8%B2%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B8%A3%E0%B8%A7%E0%B8%A264?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b9%84%e0%b8%ab%e0%b8%99%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b5%e0%b8%a7%e0%b8%b4%e0%b8%a7%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b5%e0%b8%a7%e0%b8%b4%e0%b8%a7%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%9A%E0%B8%B4%E0%B8%81%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9E%E0%B8%A3%E0%B8%9A%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%A5%E0%B8%94%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%9E?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%8A33%E0%B8%A5%E0%B8%94%E0%B9%80%E0%B8%81%E0%B9%87%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%81%E0%B8%9E64?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%81-4/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B07%E0%B8%9E%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B07%E0%B8%9E%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B9%80%E0%B8%81%E0%B9%87%E0%B8%9A%E0%B8%95%E0%B8%8120?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%B0?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%9918%E0%B8%A1%E0%B8%84?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b4%e0%b8%95%e0%b8%b5%e0%b9%89-%e0%b9%80%e0%b8%9e/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%84%e0%b8%ab%e0%b8%a7%e0%b9%89%e0%b9%81%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%b564/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%94%E0%B9%89%E0%B8%A7%E0%B8%A2%E0%B8%81%E0%B8%B1%E0%B8%991%E0%B8%A5%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%A1%E0%B8%81%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%9419%E0%B8%94%E0%B9%89%E0%B8%A7%E0%B8%A2%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B9%80%E0%B8%AD%E0%B8%87?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b9%82%e0%b8%84%e0%b8%a3%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%94%e0%b9%88%e0%b8%a7-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%84%e0%b8%99%e0%b8%88-10/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a1%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-6/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8818%E0%B8%98%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%872%E0%B8%A3%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%872%E0%B8%A3%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%9B%E0%B8%B564?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8B%E0%B8%B4%E0%B8%95%E0%B8%B5%E0%B9%89%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%98%E0%B8%B1%E0%B8%99%E0%B8%A7%E0%B8%B2%E0%B8%84%E0%B8%A1/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%AB%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%96%E0%B8%B9%E0%B8%81?PurgeAll=1",
//                "/car-insurance/articles/ShockingSale1212?PurgeAll=1",
//                "/car-insurance/articles/ShockingSale1212?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AD%E0%B8%B1%E0%B8%9E%E0%B9%80%E0%B8%94%E0%B8%97%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%8A%E0%B8%B3%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%95%E0%B9%89%E0%B8%99%E0%B8%AD%E0%B8%AD%E0%B8%A1%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%9B%E0%B8%B4%E0%B8%94%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B8%84%E0%B8%B7%E0%B8%9A%E0%B8%AB%E0%B8%99%E0%B9%89%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%B2%E0%B8%A2%E0%B9%84%E0%B8%94%E0%B9%89%E0%B8%A2%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B9%80%E0%B8%9F%E0%B8%AA2%E0%B8%A5%E0%B9%88%E0%B8%B2%E0%B8%AA%E0%B8%B8%E0%B8%94?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%88%E0%B8%B3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%98%E0%B8%B1%E0%B8%99%E0%B8%A7%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%89%E0%B8%B8%E0%B8%81%E0%B9%80%E0%B8%89%E0%B8%B4%E0%B8%99%E0%B8%98%E0%B8%81%E0%B8%AA%E0%B8%98%E0%B8%84?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B8%A8%E0%B8%A3%E0%B8%B5%E0%B9%80%E0%B8%9F%E0%B8%B4%E0%B8%A3%E0%B9%8C%E0%B8%AA%E0%B8%8A%E0%B9%89%E0%B8%AD%E0%B8%A2%E0%B8%AA%E0%B9%8C?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%84%E0%B8%8B%E0%B8%95%E0%B9%8C%E0%B8%98%E0%B8%81%E0%B8%AA?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%84%E0%B8%8B%E0%B8%95%E0%B9%8C%E0%B8%98%E0%B8%81%E0%B8%AA?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%82%e0%b8%9a%e0%b8%a3%e0%b8%81%e0%b9%80%e0%b8%81%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%ab/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%83%E0%B8%9A%E0%B8%81%E0%B8%B3%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%84%E0%B8%AB%E0%B8%99%E0%B8%99%E0%B8%B3%E0%B9%84%E0%B8%9B%E0%B8%A5%E0%B8%94%E0%B8%AB%E0%B8%A2%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B9%88%E0%B8%AD%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%9B%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%81%E0%B9%88%E0%B8%B2%E0%B9%81%E0%B8%A5%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A4?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%84%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9E%E0%B8%A3%E0%B8%AD%E0%B8%A1%E0%B8%B4%E0%B8%AA?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%88%e0%b9%89%e0%b8%87%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8%e0%b9%80%e0%b8%95%e0%b8%b4%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9E%E0%B8%B4%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%98%E0%B8%81%E0%B8%AA?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B9%88%E0%B8%AD%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B9%88%E0%B8%AD%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%9B%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%81%E0%B9%88%E0%B8%B2%E0%B9%81%E0%B8%A5%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A4?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%84%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%9E%E0%B8%A3%E0%B8%AD%E0%B8%A1%E0%B8%B4%E0%B8%AA?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%88%e0%b9%89%e0%b8%87%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8%e0%b9%80%e0%b8%95%e0%b8%b4%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b8%99%e0%b8%a5%e0%b8%b0%e0%b8%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9E%E0%B8%B4%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%98%E0%B8%81%E0%B8%AA?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%A3%E0%B8%B1%E0%B8%81%E0%B8%A9%E0%B8%B2%E0%B8%9E%E0%B8%A2%E0%B8%B2%E0%B8%9A%E0%B8%B2%E0%B8%A5%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%97%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B9%89%E0%B8%AD%E0%B8%99%E0%B8%A8%E0%B8%A3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%94%e0%b8%ad%e0%b8%81%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%95%e0%b9%88%e0%b8%b3-%e0%b8%9e%e0%b8%a2%e0%b8%b8/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B9%84%E0%B8%94%E0%B9%89%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%A2%E0%B9%89%E0%B8%AD%E0%B8%99%E0%B8%AB%E0%B8%A5%E0%B8%B1%E0%B8%87?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B9%84%E0%B8%97%E0%B8%A2smartmoney?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%84%E0%B8%99%E0%B8%88%E0%B8%9915%E0%B8%9E%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%8A%E0%B9%89%E0%B8%AD%E0%B8%9B%E0%B8%94%E0%B8%B5%E0%B8%A1%E0%B8%B5%E0%B8%84%E0%B8%B7%E0%B8%99vs%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B1%E0%B8%8D%E0%B8%8D%E0%B8%B2%E0%B8%93?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%ADGSBDVers?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B8%A5%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B8%AB%E0%B8%99%E0%B9%89%E0%B8%B2%E0%B8%81%E0%B8%97%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B9%80%E0%B8%9F%E0%B8%AA2?PurgeAll=1",
//                "/car-news/articles/%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%9E%E0%B8%A4%E0%B8%A8%E0%B8%88%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD5Plus%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B9%84%E0%B8%97%E0%B8%A2?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B9%80%E0%B8%9B%E0%B9%87%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8CPPV%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%A2%E0%B8%B1%E0%B8%94%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8810%E0%B8%9E%E0%B8%A2?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%82%E0%B8%B1%E0%B9%89%E0%B8%99%E0%B8%95%E0%B8%AD%E0%B8%99%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9B%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%AA%E0%B8%A3%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%9B%E0%B9%89%E0%B8%B2%E0%B8%A2%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B8%9E%E0%B8%B2%E0%B8%93%E0%B8%B4%E0%B8%8A%E0%B8%A2%E0%B9%8C?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%9C%E0%B8%A5%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%AA%E0%B8%A3%E0%B8%B4%E0%B8%A1%E0%B8%9E%E0%B8%A5%E0%B8%B1%E0%B8%87%E0%B8%90%E0%B8%B2%E0%B8%99%E0%B8%A3%E0%B8%B2%E0%B8%81%E0%B8%A3%E0%B8%AD%E0%B8%9A2?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%AA%E0%B8%A3%E0%B8%B4%E0%B8%A1%E0%B8%9E%E0%B8%A5%E0%B8%B1%E0%B8%87%E0%B8%90%E0%B8%B2%E0%B8%99%E0%B8%A3%E0%B8%B2%E0%B8%81%E0%B8%A3%E0%B8%AD%E0%B8%9A2?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B9%83%E0%B8%9A%E0%B8%AA%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%88%E0%B8%A3%E0%B8%B2%E0%B8%88%E0%B8%A3%E0%B8%A3%E0%B8%B8%E0%B8%9B%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/car-maintenance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%94%e0%b8%b9%e0%b9%81%e0%b8%a5%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%a9%e0%b8%b2%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B8%9B%E0%B8%B565?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%88%E0%B8%B0%E0%B9%82%E0%B8%94%E0%B8%99%E0%B8%95%E0%B8%B1%E0%B8%94%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%94KTCPROUD%E0%B8%9E%E0%B8%A2?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%94%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B8%95%E0%B8%B3%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%A7%E0%B8%B1%E0%B8%94%E0%B9%81%E0%B8%AD%E0%B8%A5%E0%B8%81%E0%B8%AD%E0%B8%AE%E0%B8%AD%E0%B8%A5%E0%B9%8C?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%98%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B9%80%E0%B8%97%E0%B8%9E%E0%B8%9E%E0%B8%A2?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%84%E0%B8%B4%E0%B8%94%E0%B8%94%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9C%E0%B8%B4%E0%B8%94%E0%B8%99%E0%B8%B1%E0%B8%94%E0%B8%8A%E0%B8%B3%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96ShockingSale?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%82%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%82%E0%B9%89%E0%B8%B2%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%82%e0%b8%84%e0%b8%a3%e0%b8%87%e0%b8%aa-2/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%8A%E0%B8%B1%E0%B9%89%E0%B8%991%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%9E%E0%B8%A2?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%81%E0%B8%A5%E0%B9%82%E0%B8%81%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%A3%E0%B8%B9%E0%B8%9B%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%94%E0%B8%B9%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%83%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%B2%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B9%83%E0%B8%9A%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%81%E0%B8%9E%E0%B8%97%E0%B8%A2%E0%B9%8C?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%81%E0%B8%A5%E0%B9%82%E0%B8%81%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%A3%E0%B8%B9%E0%B8%9B%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%94%E0%B8%B9%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%83%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%81%E0%B8%A5%E0%B9%82%E0%B8%81%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%A3%E0%B8%B9%E0%B8%9B%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%94%E0%B8%B9%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%83%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B9%83%E0%B8%9A%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%81%E0%B8%9E%E0%B8%97%E0%B8%A2%E0%B9%8C?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%84%E0%B8%A5%E0%B8%B4%E0%B8%99%E0%B8%B4%E0%B8%81%E0%B9%81%E0%B8%81%E0%B9%89%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%AB%E0%B8%B1%E0%B8%81%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%8A%E0%B9%89%E0%B8%AD%E0%B8%9B%E0%B8%94%E0%B8%B5%E0%B8%A1%E0%B8%B5%E0%B8%84%E0%B8%B7%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99ACash?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B9%80%E0%B8%81%E0%B9%87%E0%B8%9A%E0%B8%95%E0%B8%81?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%ADSMEs%E0%B8%A1%E0%B8%B5%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b8%aa%e0%b8%ad%e0%b8%9a%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b9%8c%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad-6/?PurgeAll=1",
//                "/financial-tips/articles/moneyguruwebboard?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%97%E0%B8%AD%E0%B8%87%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%84%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%B8%E0%B8%87%E0%B9%80%E0%B8%97%E0%B8%9E?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%95%E0%B8%B4%E0%B8%A1%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%82%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%AD%E0%B8%9B%E0%B9%80%E0%B8%9B%E0%B9%8B%E0%B8%B2%E0%B8%95%E0%B8%B1%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%993%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%95%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%8A%E0%B8%B2%E0%B8%A7%E0%B8%AA%E0%B8%A7%E0%B8%99%E0%B8%A2%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%8A%E0%B8%B2%E0%B8%A7%E0%B8%AA%E0%B8%A7%E0%B8%99%E0%B8%A2%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%88%E0%B8%AD%E0%B8%87%E0%B9%80%E0%B8%A5%E0%B8%82%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B23%E0%B8%9E%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A2%E0%B9%89%E0%B8%B2%E0%B8%A2%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B9%82%E0%B8%A3%E0%B8%87%E0%B8%9E%E0%B8%A2%E0%B8%B2%E0%B8%9A%E0%B8%B2%E0%B8%A5?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%84%E0%B8%A3%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AB%E0%B8%A5%E0%B8%B1%E0%B8%81%E0%B9%80%E0%B8%81%E0%B8%93%E0%B8%91%E0%B9%8C%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A5%E0%B8%94%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%A1%E0%B8%97%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%95%E0%B8%B1%E0%B9%8B%E0%B8%A7%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%9A%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%94%E0%B9%89%E0%B8%A7%E0%B8%A2%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1%e0%b8%a5%e0%b8%94%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1%e0%b8%a5%e0%b8%94%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87/?PurgeAll=1",
//                "/car-news/articles/%E0%B9%81%E0%B8%88%E0%B9%89%E0%B8%87%E0%B8%8B%E0%B8%B2%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%81%E0%B9%88%E0%B8%B2%E0%B8%88%E0%B8%AD%E0%B8%94%E0%B8%97%E0%B8%B4%E0%B9%89%E0%B8%87%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B2%E0%B8%98%E0%B8%B2%E0%B8%A3%E0%B8%93%E0%B8%B0?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%82%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A131%E0%B8%AA%E0%B8%B4%E0%B8%87%E0%B8%AB%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%84%E0%B8%A3%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%84%E0%B8%A3%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%84%E0%B8%A3%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/car-care/articles/%E0%B9%83%E0%B8%9A%E0%B8%AA%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%88%E0%B8%A3%E0%B8%B2%E0%B8%88%E0%B8%A3%E0%B8%A3%E0%B8%B9%E0%B8%9B%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%B1%E0%B8%81%E0%B8%AB%E0%B8%A1%E0%B8%B8%E0%B8%94%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B1%E0%B8%94%E0%B8%97%E0%B8%B3%E0%B8%9E%E0%B8%B2%E0%B8%AA%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%95%E0%B9%83%E0%B8%99%E0%B8%AB%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%A1%E0%B8%B5%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B9%84%E0%B8%AB%E0%B8%99%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%9B%E0%B8%94%E0%B8%B9%E0%B8%81%E0%B8%B1%E0%B8%99/?PurgeAll=1",
//                "/car-news/articles/%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%81%E0%B8%AD%E0%B8%9E%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%96%E0%B8%B7%E0%B8%AD%E0%B9%84%E0%B8%94%E0%B9%89%E0%B9%81%E0%B8%84%E0%B9%88%E0%B9%84%E0%B8%AB%E0%B8%99/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A34%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%9C%E0%B8%A5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%82%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%AA%E0%B8%A7%E0%B8%99%E0%B8%A2%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%AA%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%9F%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%AA%E0%B8%B2%E0%B8%A2%E0%B9%81%E0%B8%9F%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B9%80%E0%B8%82%E0%B9%89%E0%B8%B2%E0%B8%A1%E0%B8%B2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%95%E0%B8%81%E0%B8%AB%E0%B8%A5%E0%B9%88%E0%B8%99%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%95%E0%B8%81%E0%B8%AB%E0%B8%A5%E0%B9%88%E0%B8%99%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%AB%E0%B8%A2%E0%B8%B8%E0%B8%94%E0%B8%8A%E0%B8%94%E0%B9%80%E0%B8%8A%E0%B8%A2%E0%B8%AA%E0%B8%87%E0%B8%81%E0%B8%A3%E0%B8%B2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/car-maintenance/articles/%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%AB%E0%B8%AD%E0%B8%A1%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%97%E0%B8%B3%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B9%81%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%95%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%8B%E0%B9%88%E0%B8%AD%E0%B8%A1%E0%B9%80%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A1%E0%B8%A5%E0%B9%8C%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%94%E0%B9%89%E0%B8%A7%E0%B8%A2%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%81%E0%B8%84%E0%B9%8810%E0%B8%9A%E0%B8%B2%E0%B8%97?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%95%E0%B8%A5%E0%B8%AD%E0%B8%94%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A2%E0%B8%B6%E0%B8%94%E0%B8%84%E0%B8%B7%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%87%E0%B8%AB%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%8A%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8810%E0%B8%AA%E0%B8%84?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%84%E0%B8%AB%E0%B8%A1%E0%B8%97%E0%B8%94%E0%B9%81%E0%B8%97%E0%B8%99%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/government-benefit/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%82%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%96%E0%B8%B6%E0%B8%8715%E0%B8%AA%E0%B8%84?PurgeAll=1",
//                "/government-benefit/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%82%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%96%E0%B8%B6%E0%B8%8715%E0%B8%AA%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%B0%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%82%E0%B8%B2%E0%B8%A2%E0%B8%94%E0%B8%B5%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%83%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B8%9B%E0%B8%B563%E0%B8%84%E0%B8%A3%E0%B8%B6%E0%B9%88%E0%B8%87%E0%B8%9B%E0%B8%B5%E0%B9%81%E0%B8%A3%E0%B8%81?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%82%E0%B8%AD%E0%B8%87%E0%B9%81%E0%B8%9A%E0%B8%A3%E0%B8%99%E0%B8%94%E0%B9%8C%E0%B9%80%E0%B8%99%E0%B8%A1%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%88%E0%B8%B0%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B8%E0%B8%99/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%A5%E0%B8%A5%E0%B8%B9%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%95%E0%B8%81%E0%B8%AB%E0%B8%A5%E0%B9%88%E0%B8%99?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A3%E0%B8%96%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%B04%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%95%E0%B8%B9%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B8%A2%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%9B%E0%B8%B5%E0%B8%A5%E0%B9%88%E0%B8%B0%E0%B9%80%E0%B8%97%E0%B9%88%E0%B8%B2%E0%B9%84%E0%B8%A3?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%80%E0%B8%AA%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A5%E0%B8%B1%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%9B%E0%B8%B563?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96EV%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%99%E0%B9%88%E0%B8%B2%E0%B8%AA%E0%B8%99%E0%B9%83%E0%B8%88%E0%B9%83%E0%B8%99%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%B0%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B9%83%E0%B8%99%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%83%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C2020?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%80%E0%B8%AA%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A5%E0%B8%B1%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%9B%E0%B8%B563?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96EV%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%99%E0%B9%88%E0%B8%B2%E0%B8%AA%E0%B8%99%E0%B9%83%E0%B8%88%E0%B9%83%E0%B8%99%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%B0%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B9%83%E0%B8%99%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%83%E0%B8%99%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C2020?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%82%E0%B8%8A%E0%B8%A7%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%9F%E0%B8%A3%E0%B8%B56%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%AB%E0%B8%A2%E0%B8%B8%E0%B8%94?PurgeAll=1",
//                "/car-insurance/articles/10%E0%B9%80%E0%B8%A3%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%A3%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%84%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B8%84%E0%B8%99%E0%B8%AD%E0%B8%B7%E0%B9%88%E0%B8%99?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B8%99%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%B239%E0%B8%AB%E0%B8%B2%E0%B8%81%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%AA%E0%B9%88%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B9%82%E0%B8%84%E0%B8%A3%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%84%E0%B8%A5%E0%B8%B4%E0%B8%99%E0%B8%B4%E0%B8%81%E0%B9%81%E0%B8%81%E0%B9%89%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%82%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B2%E0%B8%B0%E0%B8%9A%E0%B8%B2%E0%B8%873000%E0%B8%9A%E0%B8%B2%E0%B8%97?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A319%E0%B8%81%E0%B8%8463?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8818%E0%B8%81%E0%B8%84?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%81%E0%B8%81%E0%B9%89%E0%B8%9B%E0%B8%B1%E0%B8%8D%E0%B8%AB%E0%B8%B2%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B9%84%E0%B8%AB%E0%B8%A7?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A13%E0%B8%A3%E0%B8%B1%E0%B8%9A15000?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8816%E0%B8%81%E0%B8%84?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%80%E0%B8%AD%E0%B8%81%E0%B8%AA%E0%B8%B2%E0%B8%A3%E0%B8%AA%E0%B8%B3%E0%B8%84%E0%B8%B1%E0%B8%8D%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%88%E0%B8%B0%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%81%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%AA%E0%B8%B2%E0%B8%A2%E0%B9%81%E0%B8%9F%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%8E%E0%B8%B2%E0%B8%84%E0%B8%A1/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8815%E0%B8%81%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%8815%E0%B8%81%E0%B8%84?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%81%E0%B8%88%E0%B9%89%E0%B8%87%E0%B9%80%E0%B8%A5%E0%B8%82%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5%E0%B8%98%E0%B8%81%E0%B8%AA%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%95%E0%B8%81%E0%B8%AB%E0%B8%A5%E0%B9%88%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%AA%E0%B8%A1%E0%B8%B1%E0%B8%84%E0%B8%A3%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%8A%E0%B8%B3%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%98%E0%B8%AD%E0%B8%AA?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A115000%E0%B8%9A%E0%B8%B2%E0%B8%97?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%A5%E0%B8%B0%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B25%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%84%E0%B8%B7%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%8A%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%94%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B9%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%81%E0%B8%81%E0%B9%8A%E0%B8%AA%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%94%E0%B9%89%E0%B8%A7%E0%B8%A2%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B9%80%E0%B8%AD%E0%B8%87?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%8A%E0%B8%B2%E0%B8%8A%E0%B8%99%E0%B8%82%E0%B8%AD%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%84%E0%B8%94%E0%B9%89%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A15%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%8E%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A29-30?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B9%82%E0%B8%84%E0%B9%89%E0%B8%87%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%96%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%AA%E0%B9%88%E0%B8%87%E0%B8%99%E0%B8%B1%E0%B8%81%E0%B9%80%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%9B%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%82%E0%B8%B2%E0%B8%A2%E0%B8%94%E0%B8%B5%E0%B9%83%E0%B8%99%E0%B9%82%E0%B8%A5%E0%B8%81%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%96%E0%B8%99%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%9D%E0%B8%99%E0%B8%95%E0%B8%81%E0%B9%83%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%A2?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%A3%E0%B8%96%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%AA%E0%B9%88%E0%B8%87%E0%B8%99%E0%B8%B1%E0%B8%81%E0%B9%80%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%9B%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%82%E0%B8%B2%E0%B8%A2%E0%B8%94%E0%B8%B5%E0%B9%83%E0%B8%99%E0%B9%82%E0%B8%A5%E0%B8%81%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%96%E0%B8%99%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%9D%E0%B8%99%E0%B8%95%E0%B8%81%E0%B9%83%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%8E%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%97%E0%B8%B3%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B9%81%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%A1%E0%B8%B2%E0%B9%80%E0%B8%A2%E0%B9%87%E0%B8%99%E0%B8%89%E0%B9%88%E0%B8%B3?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%81%E0%B8%8E%E0%B8%B2%E0%B8%84%E0%B8%A163?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%80%E0%B8%AB%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%A3%E0%B8%B2%E0%B8%A2%E0%B8%A2%E0%B9%88%E0%B8%AD%E0%B8%A2%E0%B9%80%E0%B8%9F%E0%B8%AA2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A22%E0%B8%A1%E0%B8%B4%E0%B8%96%E0%B8%B8%E0%B8%99%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/uncategorized/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%82%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B25%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8B%E0%B8%B4%E0%B8%95%E0%B8%B5%E0%B9%89%E0%B8%AA%E0%B8%B3%E0%B8%AB%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%AA%E0%B8%B2%E0%B8%A2%E0%B9%81%E0%B8%9F%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%82%E0%B8%B2%E0%B8%8A%E0%B9%89%E0%B8%AD%E0%B8%9B/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%9B%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B8%E0%B8%82%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B9%84%E0%B8%9B%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/uncategorized/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B8%97%E0%B9%89%E0%B8%B2%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%8c-%e0%b8%9f%e0%b8%ad%e0%b8%a3%e0%b9%8c-%e0%b9%81%e0%b8%84%e0%b8%8a-%e0%b8%8a%e0%b8%b9%e0%b9%81%e0%b8%99%e0%b8%a7%e0%b8%84%e0%b8%b4%e0%b8%94-fight-together/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A15%E0%B8%A1%E0%B8%B4%E0%B8%96%E0%B8%B8%E0%B8%99%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B9%81%E0%B8%81%E0%B9%89%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%84%E0%B8%84%E0%B8%A5%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%AB%E0%B8%A5%E0%B8%B1%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%94%E0%B8%B4%E0%B8%99%E0%B9%84%E0%B8%A3%E0%B9%89%E0%B9%80%E0%B8%AD%E0%B8%81%E0%B8%AA%E0%B8%B2%E0%B8%A3%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%82%E0%B8%AD%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%94%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%97%E0%B8%B3%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%94%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%94%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%84%E0%B8%AB%E0%B8%99%E0%B8%94%E0%B8%B5%E0%B8%81%E0%B8%A7%E0%B9%88%E0%B8%B2%E0%B8%81%E0%B8%B1%E0%B8%99/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%9E%E0%B8%A3%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/credit-card/articles/CitiCreditCardPromotionJun2020/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%96%E0%B8%B8%E0%B8%87%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%A1%E0%B8%B9%E0%B8%A5%E0%B8%99%E0%B8%B4%E0%B8%98%E0%B8%B4%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%88%E0%B8%81%E0%B9%80%E0%B8%87%E0%B8%B2?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%82%E0%B8%B2%E0%B8%94%E0%B8%A1%E0%B8%B23%E0%B8%9B%E0%B8%B5?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A3?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%8A%E0%B8%B1%E0%B9%89%E0%B8%993%E0%B8%81%E0%B8%B1%E0%B8%9A3%E0%B8%9A%E0%B8%A7%E0%B8%81?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%A7%E0%B8%87%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%95%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3/?PurgeAll=1",
//                "/car-care/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%A1%E0%B8%B4%E0%B8%96%E0%B8%B8%E0%B8%99%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%80%E0%B8%A7%E0%B9%87%E0%B8%9A%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B4%E0%B9%89%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%94%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%B8%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B8%E0%B8%99%E0%B8%9A%E0%B8%B8%E0%B8%95%E0%B8%A3?PurgeAll=1",
//                "/car-news/articles/%E0%B8%A5%E0%B8%94%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C50%E0%B9%80%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%80%E0%B8%8B%E0%B9%87%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%81%E0%B8%88%E0%B9%89%E0%B8%87%E0%B9%80%E0%B8%A5%E0%B8%82%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%81%E0%B8%88%E0%B9%89%E0%B8%87%E0%B9%80%E0%B8%A5%E0%B8%82%E0%B8%9A%E0%B8%B1%E0%B8%8D%E0%B8%8A%E0%B8%B5%E0%B9%80%E0%B8%9E%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%AD%E0%B8%B1%E0%B8%9E%E0%B9%80%E0%B8%94%E0%B8%97%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B9%82%E0%B8%A2%E0%B8%8A%E0%B8%99%E0%B9%8C%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%AB%E0%B8%A5%E0%B8%B1%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B8%84%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%84%E0%B8%A5%E0%B8%B2%E0%B8%A2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%8A%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B8%99%E0%B8%9E%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%8A%E0%B8%94%E0%B9%80%E0%B8%8A%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B9%8C%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%AD%E0%B8%9A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%81%E0%B8%A5%E0%B8%B8%E0%B9%88%E0%B8%A1%E0%B8%AD%E0%B8%B2%E0%B8%8A%E0%B8%B5%E0%B8%9E%E0%B8%99%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%9A%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%88%E0%B8%AD%E0%B8%94%E0%B8%A3%E0%B8%96%E0%B8%95%E0%B8%B2%E0%B8%81%E0%B9%81%E0%B8%94%E0%B8%94%E0%B8%86%E0%B9%88%E0%B8%B2%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B9%84%E0%B8%94%E0%B9%89?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A2%E0%B8%B7%E0%B9%88%E0%B8%99%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A2%E0%B8%AD%E0%B8%94%E0%B8%9B%E0%B8%8F%E0%B8%B4%E0%B9%80%E0%B8%AA%E0%B8%98%E0%B8%9B%E0%B8%A5%E0%B9%88%E0%B8%AD%E0%B8%A2%E0%B8%81%E0%B8%B9%E0%B9%89%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%9E%E0%B8%B8%E0%B9%88%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A3%E0%B8%B2%E0%B8%A2%E0%B8%9B%E0%B8%B5%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B8%A5%E0%B8%87?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%84%E0%B8%B4Vat%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9e%e0%b9%80%e0%b8%94%e0%b8%97%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%96%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9e%e0%b9%80%e0%b8%94%e0%b8%97%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%96%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A3%E0%B8%B0%E0%B8%A2%E0%B8%B0%E0%B8%AA%E0%B8%B1%E0%B9%89%E0%B8%99%E0%B8%84%E0%B8%B7%E0%B8%AD%E0%B8%AD%E0%B8%B0%E0%B9%84%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%82%E0%B8%82%E0%B9%89%E0%B8%AD%E0%B8%AA%E0%B8%87%E0%B8%AA%E0%B8%B1%E0%B8%A2%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%AD%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%84%E0%B8%8B%E0%B8%84%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B21%E0%B8%AB%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%99%E0%B8%A3%E0%B8%AD%E0%B8%9A2?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%80%E0%B8%AB%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B9%80%E0%B8%8A%E0%B9%88%E0%B8%B2%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B9%82%E0%B8%A2%E0%B8%8A%E0%B8%99%E0%B9%8C%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A5%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%9B%E0%B8%B2%E0%B8%99%E0%B8%84%E0%B8%A3%E0%B8%AB%E0%B8%A5%E0%B8%A7%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B9%82%E0%B8%A2%E0%B8%8A%E0%B8%99%E0%B9%8C%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A5%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%9B%E0%B8%B2%E0%B8%99%E0%B8%84%E0%B8%A3%E0%B8%AB%E0%B8%A5%E0%B8%A7%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%84%E0%B8%A5%E0%B8%A1%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AA%E0%B8%94%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B9%81%E0%B8%AB%E0%B9%89%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B21%E0%B8%AB%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B4%E0%B8%97%E0%B8%98%E0%B8%B4%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B21%E0%B8%AB%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%81%E0%B8%A9%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C-%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%9F%E0%B8%A3%E0%B8%B5%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%9B%E0%B8%B5%E0%B8%AB%E0%B8%99%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B9%80%E0%B8%84%E0%B8%A5%E0%B8%A1%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%8A%E0%B8%B1%E0%B9%89%E0%B8%99-1-%E0%B9%82%E0%B8%94%E0%B8%A2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B8%84%E0%B8%B9%E0%B9%88%E0%B8%81%E0%B8%A3%E0%B8%93%E0%B8%B5?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A4%E0%B8%81%E0%B8%A9%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%9E%E0%B8%A4%E0%B8%A9%E0%B8%A0%E0%B8%B2%E0%B8%84%E0%B8%A12563?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AB%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%8B%E0%B8%B8%E0%B8%9B%E0%B9%80%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B9%8C?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%8B%E0%B8%B8%E0%B8%9B%E0%B9%80%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B9%8C?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%A2%E0%B8%B1%E0%B8%94%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%82%E0%B8%97%E0%B8%A3%E0%B8%9F%E0%B8%A3%E0%B8%B5100%E0%B8%99%E0%B8%B2%E0%B8%97%E0%B8%B5/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%88%E0%B8%B1%E0%B8%87%E0%B8%AB%E0%B8%A7%E0%B8%B1%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A1%E0%B8%B5%E0%B9%82%E0%B8%AD%E0%B8%81%E0%B8%B2%E0%B8%AA%E0%B9%80%E0%B8%A5%E0%B8%B4%E0%B8%81%E0%B8%A5%E0%B9%87%E0%B8%AD%E0%B8%81%E0%B8%94%E0%B8%B2%E0%B8%A7%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AD%E0%B8%B9%E0%B9%88%E0%B9%83%E0%B8%99%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B8%82%E0%B8%AD%E0%B8%87%E0%B8%9A%E0%B8%A3%E0%B8%B4%E0%B8%A9%E0%B8%B1%E0%B8%97%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A1%E0%B8%B5%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%81%E0%B8%B5%E0%B9%88%E0%B9%83%E0%B8%9A%E0%B8%96%E0%B8%B6%E0%B8%87%E0%B8%88%E0%B8%B0%E0%B8%9E%E0%B8%AD/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B9%81%E0%B8%95%E0%B9%88%E0%B8%87%E0%B8%97%E0%B8%B3%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%81%E0%B8%9E%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B5%E0%B9%88?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AD%E0%B8%B1%E0%B8%9E%E0%B9%80%E0%B8%94%E0%B8%97%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%97%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%B2%E0%B8%A1?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%89%E0%B8%B8%E0%B8%81%E0%B9%80%E0%B8%89%E0%B8%B4%E0%B8%99%E0%B8%AD%E0%B8%AD%E0%B8%A1%E0%B8%AA%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AA%E0%B8%96%E0%B8%B2%E0%B8%99%E0%B8%B0%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%9A%E0%B8%AA%E0%B8%AD%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B8%A2%E0%B8%AB%E0%B8%B2%E0%B8%A2%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%AB%E0%B8%A5%E0%B8%B1%E0%B8%87%E0%B8%97%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%AD%E0%B8%B2%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B8%A3%E0%B8%AD%E0%B8%94%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B3%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%9F%E0%B8%9F%E0%B8%B4%E0%B8%A8/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%B4%E0%B8%88%E0%B8%81%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%81%E0%B8%81%E0%B9%89%E0%B9%80%E0%B8%9A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87SocialDistancing/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%84%E0%B8%A5%E0%B8%A1%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B8%84%E0%B8%B9%E0%B9%88%E0%B8%81%E0%B8%A3%E0%B8%93%E0%B8%B5%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B9%80%E0%B8%AD%E0%B8%B2%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%81%E0%B8%A3%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B8%A5%E0%B8%94%E0%B8%94%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%82%E0%B8%A3%E0%B8%87%E0%B8%9E%E0%B8%A2%E0%B8%B2%E0%B8%9A%E0%B8%B2%E0%B8%A5%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%9419?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%98%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%97%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%95%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B1%E0%B9%89%E0%B8%87%E0%B8%94%E0%B8%AD%E0%B8%81%E0%B8%99%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AD%E0%B8%9A%E0%B8%A3%E0%B8%A1%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B8%E0%B8%84%E0%B8%84%E0%B8%A5%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%A2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%84%E0%B8%B9%E0%B9%88%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%9B%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%88%E0%B8%B5%E0%B8%99?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B8%9C%E0%B9%89%E0%B8%B2%E0%B9%80%E0%B8%9A%E0%B8%A3%E0%B8%84%E0%B8%84%E0%B8%A7%E0%B8%A3%E0%B9%80%E0%B8%88%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B8%88%E0%B8%B2%E0%B8%99%E0%B9%80%E0%B8%9A%E0%B8%A3%E0%B8%84%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD%E0%B9%84%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B9%80%E0%B8%81%E0%B8%95%E0%B8%AD%E0%B8%B2%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%9419%E0%B8%AB%E0%B8%B2%E0%B8%81%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%81%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B9%83%E0%B8%99%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%AA%E0%B8%97%E0%B8%8A%E0%B9%81%E0%B8%88%E0%B8%81%E0%B9%80%E0%B8%99%E0%B9%87%E0%B8%95%E0%B8%9F%E0%B8%A3%E0%B8%B5/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%8A%E0%B8%94%E0%B9%80%E0%B8%8A%E0%B8%A25%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%9A%E0%B8%B2%E0%B8%97?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%A3%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19%E0%B9%80%E0%B8%A3%E0%B9%88%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%A2%E0%B8%B1%E0%B8%94%E0%B9%84%E0%B8%9F%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87Workfromhome/?PurgeAll=1",
//                "/car-news/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99-%E0%B8%9E-%E0%B8%A3-%E0%B8%9A-%E0%B8%9B%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9E%E0%B8%B4%E0%B9%88%E0%B8%A1%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%81%E0%B8%A3%E0%B8%87%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B9%80%E0%B8%A5%E0%B8%B4%E0%B8%81%E0%B8%88%E0%B9%89%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%94%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%995000%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%99%E0%B8%B5%E0%B9%89?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%AA%E0%B8%97%E0%B8%8A%E0%B9%81%E0%B8%88%E0%B8%81%E0%B9%80%E0%B8%99%E0%B9%87%E0%B8%95%E0%B8%9F%E0%B8%A3%E0%B8%B5/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%81%E0%B8%AA%E0%B8%97%E0%B8%8A%E0%B9%81%E0%B8%88%E0%B8%81%E0%B9%80%E0%B8%99%E0%B9%87%E0%B8%95%E0%B8%9F%E0%B8%A3%E0%B8%B5/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%8A%E0%B8%94%E0%B9%80%E0%B8%8A%E0%B8%A25%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%9A%E0%B8%B2%E0%B8%97?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9A%E0%B8%A3%E0%B8%B4%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19%E0%B9%80%E0%B8%A3%E0%B9%88%E0%B8%87%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%A2%E0%B8%B1%E0%B8%94%E0%B9%84%E0%B8%9F%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87Workfromhome/?PurgeAll=1",
//                "/car-news/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99-%E0%B8%9E-%E0%B8%A3-%E0%B8%9A-%E0%B8%9B%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%9E%E0%B8%B4%E0%B9%88%E0%B8%A1%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%81%E0%B8%A3%E0%B8%87%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B9%80%E0%B8%A5%E0%B8%B4%E0%B8%81%E0%B8%88%E0%B9%89%E0%B8%B2%E0%B8%87?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%94%E0%B9%89%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%995000%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%80%E0%B8%A1%E0%B8%A9%E0%B8%B2%E0%B8%99%E0%B8%B5%E0%B9%89?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%a1%e0%b8%b2%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%98%e0%b8%99%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%9A%E0%B8%A3%E0%B8%84%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%96%E0%B8%B9%E0%B8%81%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%9C%E0%B8%B1%E0%B8%99%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%99%E0%B8%B2%E0%B8%996%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%82%E0%B8%A2%E0%B8%B2%E0%B8%A2%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%B2%E0%B8%A2%E0%B8%B8%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%81%E0%B9%84%E0%B8%9B?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%A7%E0%B9%87%E0%B8%9A%E0%B8%9B%E0%B8%A5%E0%B8%AD%E0%B8%A1%E0%B9%80%E0%B8%A3%E0%B8%B2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B4%E0%B9%89%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%AA%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%AB%E0%B8%B2%E0%B8%A3%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%9C%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B8%A5%E0%B8%B4%E0%B8%87%E0%B8%81%E0%B9%8C%E0%B9%84%E0%B8%AD%E0%B9%81%E0%B8%9A%E0%B8%87%E0%B8%81%E0%B8%B4%E0%B9%89%E0%B8%87/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B9%80%E0%B8%9B%E0%B9%87%E0%B8%99%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%AD%E0%B8%B2%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B8%A3%E0%B8%AD%E0%B8%94%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%A2%E0%B8%B5%E0%B8%A2%E0%B8%A7%E0%B8%A2%E0%B8%B2%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%A3%E0%B8%B1%E0%B8%90%E0%B8%9A%E0%B8%B2%E0%B8%A5%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%82%E0%B9%89%E0%B8%B2%E0%B8%A7%E0%B8%81%E0%B8%A5%E0%B9%88%E0%B8%AD%E0%B8%87%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%995000%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%94%E0%B8%B9%E0%B9%81%E0%B8%A5%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%AD%E0%B8%9A%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%94%E0%B8%B9%E0%B9%81%E0%B8%A5%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%88%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%A3%E0%B8%B2%E0%B8%A2%E0%B8%A7%E0%B8%B1%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B9%80%E0%B8%9B%E0%B8%B4%E0%B8%94%E0%B8%AB%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%8B%E0%B8%B9%E0%B9%80%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%A1%E0%B8%B2%E0%B8%A3%E0%B9%8C%E0%B9%80%E0%B8%81%E0%B9%87%E0%B8%95%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A1%E0%B8%B5%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B9%84%E0%B8%94%E0%B9%89%E0%B8%A1%E0%B8%B1%E0%B9%89%E0%B8%A2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%80%E0%B8%A7%E0%B9%87%E0%B8%9A%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B9%81%E0%B8%AD%E0%B8%9E%E0%B8%AA%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%AB%E0%B8%B2%E0%B8%A3%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%95%E0%B8%81%E0%B8%87%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%80%E0%B8%AB%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%84%E0%B8%99%E0%B8%95%E0%B8%81%E0%B8%87%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%94%E0%B8%B9%E0%B9%81%E0%B8%A5%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%AD%E0%B8%9A%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%94%E0%B8%B9%E0%B9%81%E0%B8%A5%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%AD%E0%B8%9A%E0%B8%81%E0%B8%B2%E0%B8%A3?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2%E0%B9%80%E0%B8%9B%E0%B8%B4%E0%B8%94%E0%B8%AB%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%8B%E0%B8%B9%E0%B9%80%E0%B8%9B%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%A1%E0%B8%B2%E0%B8%A3%E0%B9%8C%E0%B9%80%E0%B8%81%E0%B9%87%E0%B8%95%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A1%E0%B8%B5%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%99%E0%B9%84%E0%B8%94%E0%B9%89%E0%B8%A1%E0%B8%B1%E0%B9%89%E0%B8%A2/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B9%80%E0%B8%A7%E0%B9%87%E0%B8%9A%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B9%81%E0%B8%AD%E0%B8%9E%E0%B8%AA%E0%B8%B1%E0%B9%88%E0%B8%87%E0%B8%AD%E0%B8%B2%E0%B8%AB%E0%B8%B2%E0%B8%A3%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%95%E0%B8%81%E0%B8%87%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B9%80%E0%B8%AB%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%84%E0%B8%99%E0%B8%95%E0%B8%81%E0%B8%87%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9E%E0%B8%B1%E0%B8%81%E0%B8%8A%E0%B8%B3%E0%B8%A3%E0%B8%B0%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B9%83%E0%B8%9A%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%AA%E0%B8%AD%E0%B8%87%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%84%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B8%99%E0%B8%B4%E0%B8%A2%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%A7%E0%B8%A1%E0%B8%8B%E0%B8%B5%E0%B8%A3%E0%B8%B5%E0%B8%AA%E0%B9%8C%E0%B9%80%E0%B8%81%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%AD%E0%B9%80%E0%B8%94%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B8%B2%E0%B8%A2%E0%B9%84%E0%B8%94%E0%B9%89%E0%B9%80%E0%B8%AA%E0%B8%A3%E0%B8%B4%E0%B8%A1%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A5%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%9B%E0%B8%B2?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%82%E0%B8%94%E0%B8%99%E0%B8%AB%E0%B8%A5%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B9%80%E0%B8%81%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B9%8C?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%82%E0%B8%94%E0%B8%99%E0%B8%AB%E0%B8%A5%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9B%E0%B8%A5%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%99%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B9%80%E0%B8%81%E0%B8%B5%E0%B8%A2%E0%B8%A3%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%A1%E0%B8%B4%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%84%E0%B8%9F%E0%B8%9F%E0%B9%89%E0%B8%B2%E0%B9%81%E0%B8%9A%E0%B8%9A%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%A1%E0%B8%B2%E0%B8%95%E0%B8%A3%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%98%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%A2%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B8%AB%E0%B8%B2%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%9A%E0%B9%89%E0%B8%B2%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%96ev%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%82%E0%B8%B2%E0%B8%A2%E0%B9%83%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%A2?PurgeAll=1",
//                "/lifestyle/articles/WorkFromHome/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%8A%E0%B8%B8%E0%B8%94%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A3%E0%B8%B1%E0%B8%90%E0%B8%9A%E0%B8%B2%E0%B8%A5%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%99%E0%B9%89%E0%B8%B3-%E0%B9%84%E0%B8%9F?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%96%E0%B8%99%E0%B8%99%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A3%E0%B8%96%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%AA%E0%B8%B8%E0%B8%94%E0%B9%83%E0%B8%99%E0%B8%81%E0%B8%97%E0%B8%A1?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B8%97%E0%B8%B3%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3%E0%B9%80%E0%B8%A1%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B8%8A%E0%B8%99%E0%B8%84%E0%B8%99?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%A5%E0%B8%87%E0%B8%97%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B8%A2%E0%B8%99%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%A1%E0%B8%B4%E0%B9%80%E0%B8%95%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%84%E0%B8%9F%E0%B8%9F%E0%B9%89%E0%B8%B2?PurgeAll=1",
//                "/car-and-insurance-tips/articles/%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%96%E0%B8%B9%E0%B8%81?PurgeAll=1",
//                "/car-maintenance/articles/%E0%B8%84%E0%B8%B1%E0%B8%99%E0%B9%80%E0%B8%A3%E0%B9%88%E0%B8%87%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B8%87-%E0%B9%80%E0%B8%81%E0%B8%B4%E0%B8%94%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%AD%E0%B8%B0%E0%B9%84%E0%B8%A3/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%81%E0%B8%99%E0%B8%A7%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B8%A3%E0%B8%B1%E0%B8%81%E0%B8%A9%E0%B8%B2%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19%E0%B8%81%E0%B8%A5%E0%B8%B2%E0%B8%A2%E0%B8%9E%E0%B8%B1%E0%B8%99%E0%B8%98%E0%B8%B8%E0%B9%8C?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%AB%E0%B8%A2%E0%B8%B8%E0%B8%94?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B9%80%E0%B8%8A%E0%B8%B7%E0%B9%88%E0%B8%AD%E0%B8%9A%E0%B8%B8%E0%B8%84%E0%B8%84%E0%B8%A5%E0%B9%80%E0%B8%94%E0%B8%B7%E0%B8%AD%E0%B8%99%E0%B8%A1%E0%B8%B5%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%A1?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%81%E0%B8%88%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19%E0%B8%9F%E0%B8%A3%E0%B8%B5?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%a5%e0%b8%b8%e0%b9%88%e0%b8%a1%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%87%e0%b9%82%e0%b8%84%e0%b8%a7%e0%b8%b4%e0%b8%94-19/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%97%E0%B8%84%E0%B8%99%E0%B8%B4%E0%B8%84%E0%B8%A5%E0%B8%94%E0%B8%94%E0%B8%AD%E0%B8%81%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%84%E0%B9%82%E0%B8%84%E0%B8%A7%E0%B8%B4%E0%B8%94-19%E0%B9%80%E0%B8%9B%E0%B9%87%E0%B8%99%E0%B9%82%E0%B8%A3%E0%B8%84%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%AD%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B8%A3%E0%B8%B2%E0%B8%A2/?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%81%E0%B8%AA%E0%B8%B4%E0%B8%81%E0%B8%A3%E0%B9%84%E0%B8%97%E0%B8%A2%E0%B9%81%E0%B8%88%E0%B8%81%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%8A%E0%B8%B5%E0%B8%A7%E0%B8%B4%E0%B8%95%E0%B8%9F%E0%B8%A3%E0%B8%B5?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%AA%E0%B8%B1%E0%B8%87%E0%B8%84%E0%B8%A1%E0%B8%95%E0%B8%A3%E0%B8%A7%E0%B8%88%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B9%82%E0%B8%A3%E0%B8%99%E0%B9%88%E0%B8%B2?PurgeAll=1",
//                "/lifestyle/articles/%E0%B8%A7%E0%B8%B4%E0%B8%98%E0%B8%B5%E0%B8%9B%E0%B8%8F%E0%B8%B4%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%B4%E0%B8%9B%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B9%82%E0%B8%A3%E0%B8%99%E0%B8%B2/?PurgeAll=1",
//                "/travel-insurance/articles/%E0%B8%A2%E0%B8%81%E0%B9%80%E0%B8%A7%E0%B9%89%E0%B8%99%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%98%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%80%E0%B8%99%E0%B8%B5%E0%B8%A2%E0%B8%A1%E0%B8%AA%E0%B8%B2%E0%B8%A2%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9A%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/travel-insurance/articles/%E0%B8%A2%E0%B8%81%E0%B9%80%E0%B8%A7%E0%B9%89%E0%B8%99%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%98%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%80%E0%B8%99%E0%B8%B5%E0%B8%A2%E0%B8%A1%E0%B8%AA%E0%B8%B2%E0%B8%A2%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B8%9A%E0%B8%B4%E0%B8%99?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%98%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B8%B4%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%98%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%80%E0%B8%99%E0%B8%B5%E0%B8%A2%E0%B8%A1/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B8%98%E0%B8%99%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%A3%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B8%B4%E0%B8%94%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%98%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%80%E0%B8%99%E0%B8%B5%E0%B8%A2%E0%B8%A1/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%A5%E0%B8%B7%E0%B8%AD%E0%B8%81%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%84%E0%B8%A7%E0%B8%A3%E0%B8%B1%E0%B8%AA%E0%B9%82%E0%B8%84%E0%B9%82%E0%B8%A3%E0%B8%99%E0%B9%88%E0%B8%B2?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%84%e0%b8%a5%e0%b8%b4%e0%b8%99%e0%b8%b4%e0%b8%81%e0%b9%81%e0%b8%81%e0%b9%89%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b9%80%e0%b8%9f%e0%b8%aa3-%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b9%81%e0%b8%9a/?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%82%E0%B8%9B%E0%B8%A3%E0%B9%82%E0%B8%A1%E0%B8%8A%E0%B8%B1%E0%B9%88%E0%B8%99%E0%B8%A7%E0%B8%B1%E0%B8%99%E0%B8%A7%E0%B8%B2%E0%B9%80%E0%B8%A5%E0%B8%99%E0%B9%84%E0%B8%97%E0%B8%99%E0%B9%8C2563/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%84%e0%b8%84%e0%b8%a5-uob/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%84%e0%b8%84%e0%b8%a5-uob/?PurgeAll=1",
//                "/financial-tips/articles/%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%94%E0%B8%B4%E0%B8%99%E0%B9%81%E0%B8%A5%E0%B8%B0%E0%B8%AA%E0%B8%B4%E0%B9%88%E0%B8%87%E0%B8%9B%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AA%E0%B8%A3%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%a1%e0%b8%b2%e0%b8%88%e0%b8%b2%e0%b8%81%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b8%9b%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%9b/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%95%E0%B8%B4%E0%B8%A1%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%A1%E0%B8%B1%E0%B8%99%E0%B8%9C%E0%B8%B4%E0%B8%94-%E0%B8%97%E0%B8%B3%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B9%84%E0%B8%87%E0%B8%94%E0%B8%B5?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%ad%e0%b8%b9%e0%b9%88-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%9e-%e0%b9%80%e0%b8%a5/?PurgeAll=1",
//                "/credit-card/articles/%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81-%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d%e0%b8%9b%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-%e0%b8%8a%e0%b8%99%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b9%80%e0%b8%89%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7-%e0%b9%80%e0%b8%84/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%a1%e0%b8%b5%e0%b8%a7%e0%b8%b4/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A5%E0%B8%B8%E0%B8%A2%E0%B8%AB%E0%B8%99%E0%B8%B2%E0%B8%A7-%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%88%E0%B8%81%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%9B%E0%B9%87%E0%B8%99%E0%B8%9D%E0%B9%89%E0%B8%B2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%82%e0%b8%b2-%e0%b8%a5%e0%b8%87%e0%b9%80%e0%b8%82%e0%b8%b2-%e0%b8%94%e0%b9%89%e0%b8%a7%e0%b8%a2%e0%b9%80/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%B9%E0%B9%89%E0%B8%81%E0%B8%8E-%E0%B9%82%E0%B8%94%E0%B8%99%E0%B8%88%E0%B8%B1%E0%B8%9A%E0%B8%84%E0%B8%A7%E0%B8%B2%E0%B8%A1%E0%B9%80%E0%B8%A3%E0%B9%87%E0%B8%A7/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%8A%E0%B9%87%E0%B8%84%E0%B8%A3%E0%B8%96%E0%B8%81%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B9%80%E0%B8%94%E0%B8%B4%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%81%E0%B8%A5%E0%B8%A2/?PurgeAll=1",
//                "/credit-card/articles/%E0%B8%A3%E0%B8%B9%E0%B8%94%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%87%E0%B9%84%E0%B8%A3-%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B9%83%E0%B8%AB%E0%B9%89%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B8%AB%E0%B8%99%E0%B8%B5%E0%B9%89%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95/?PurgeAll=1",
//                "/credit-card/articles/%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%88%E0%B9%88%E0%B8%B2%E0%B8%A2-%E0%B8%9A%E0%B8%B1%E0%B8%95%E0%B8%A3%E0%B9%80%E0%B8%84%E0%B8%A3%E0%B8%94%E0%B8%B4%E0%B8%95%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%81%E0%B8%A7%E0%B9%88%E0%B8%B2%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%AA%E0%B8%94/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%A3%E0%B8%96%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88-%E0%B8%8A%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B8%9B%E0%B8%B5%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88-%E0%B8%AD%E0%B8%A2%E0%B9%88%E0%B8%B2%E0%B8%A5%E0%B8%B7/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%95%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%A1%E0%B8%9E%E0%B8%A3%E0%B9%89%E0%B8%AD%E0%B8%A1%E0%B8%81%E0%B9%88%E0%B8%AD%E0%B8%99-%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%A0%E0%B8%B2%E0%B8%A9%E0%B8%B5%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%aa%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a1-%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b9%80%e0%b8%87%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b8%97%e0%b8%b5%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%aa%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a1-%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b9%80%e0%b8%87%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b8%97%e0%b8%b5%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A2%E0%B8%B2%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%87-%E0%B8%A7%E0%B8%B9%E0%B8%9A%E0%B8%82%E0%B8%93%E0%B8%B0%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B8%B4%E0%B9%88%E0%B8%87%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%84%E0%B8%A7%E0%B8%A3%E0%B8%97%E0%B8%B3%E0%B8%81%E0%B9%88%E0%B8%AD%E0%B8%99-%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%82%E0%B9%89%E0%B8%B2%E0%B8%AD%E0%B8%B9%E0%B9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87%e0%b8%9b%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%E0%B9%80%E0%B8%AA%E0%B9%89%E0%B8%99%E0%B8%97%E0%B8%B2%E0%B8%87-%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B8%A2%E0%B8%A7%E0%B8%9B%E0%B8%B5%E0%B9%83%E0%B8%AB%E0%B8%A1%E0%B9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%8a%e0%b8%99%e0%b8%ab%e0%b8%99%e0%b8%b1%e0%b8%81%e0%b8%88%e0%b8%99%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87-%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%8b%e0%b8%b2%e0%b8%81-%e0%b8%84%e0%b8%b7%e0%b8%99%e0%b8%97/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AB%E0%B8%B4%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B9%80%E0%B8%94%E0%B9%87%E0%B8%99%E0%B9%83%E0%B8%AA%E0%B9%88%E0%B8%81%E0%B8%A3%E0%B8%B0%E0%B8%88%E0%B8%81%E0%B8%A3%E0%B8%96-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A3%E0%B8%B2%E0%B8%84%E0%B8%B2%E0%B8%96%E0%B8%B9%E0%B8%81-%E0%B8%95%E0%B9%89%E0%B8%AD%E0%B8%87%E0%B8%A3%E0%B8%B9%E0%B9%89/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b9%82%e0%b8%97%e0%b8%a3%e0%b9%83%e0%b8%ab%e0%b9%89/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%82%e0%b8%b2%e0%b8%94-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%a5%e0%b8%b2%e0%b8%81%e0%b8%a3%e0%b8%96-%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%81%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b8%81%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%aa%e0%b8%b5-%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%89%e0%b9%84%e0%b8%a5%e0%b8%aa%e0%b8%a7%e0%b8%a2/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96-%E0%B8%97%E0%B8%B5%E0%B9%88%E0%B9%80%E0%B8%94%E0%B8%B4%E0%B8%A1-%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD-%E0%B9%80/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b1%e0%b8%9e%e0%b9%80%e0%b8%81%e0%b8%a3%e0%b8%94%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%99-2-3-%e0%b9%80%e0%b8%9b/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%A7%E0%B8%99%E0%B8%84%E0%B8%B7%E0%B8%99%E0%B8%81%E0%B8%A3%E0%B8%A1%E0%B8%98%E0%B8%A3%E0%B8%A3%E0%B8%A1%E0%B9%8C-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%84%E0%B8%A7%E0%B8%A3-%E0%B8%95%E0%B9%88%E0%B8%AD%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96-%E0%B8%A5%E0%B9%88%E0%B8%A7%E0%B8%87%E0%B8%AB%E0%B8%99%E0%B9%89%E0%B8%B2/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%AA%E0%B8%AD%E0%B8%87-%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B8%A1%E0%B8%B7%E0%B8%AD%E0%B8%AA%E0%B8%AD%E0%B8%87-%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%b0-%e0%b8%a1%e0%b8%b5%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2-%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%8a%e0%b8%99%e0%b8%8b%e0%b9%89%e0%b8%ad%e0%b8%99%e0%b8%84%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b8%ad%e0%b8%b9%e0%b9%88%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%94%e0%b8%b5%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b8%e0%b8%94-%e0%b8%aa%e0%b8%b3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9a%e0%b9%88%e0%b8%ad%e0%b8%a2-%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%a3%e0%b8%b2%e0%b9%84%e0%b8%9b%e0%b8%8a%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%97%e0%b8%b8%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1-%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%8a%e0%b8%99-%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%ab%e0%b8%a3%e0%b8%b9-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%8b%e0%b8%b8%e0%b8%9b%e0%b9%80%e0%b8%9b%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b8%84%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b9%88%e0%b8%b2-excess-%e0%b8%84%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%97%e0%b9%88%e0%b8%b2%e0%b9%84/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%97%E0%B8%B3%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B9%84%E0%B8%87%E0%B9%83%E0%B8%AB%E0%B9%89-%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%96%E0%B8%B9%E0%B8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a-%e0%b8%8a%e0%b8%99%e0%b8%97%e0%b9%89%e0%b8%b2%e0%b8%a2-%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%aa%e0%b8%a1%e0%b8%ad%e0%b9%84%e0%b8%9b-%e0%b8%88%e0%b8%a3%e0%b8%b4/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b8%84%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b9%88%e0%b8%b2-excess-%e0%b8%84%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%97%e0%b9%88%e0%b8%b2%e0%b9%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%a3%e0%b8%ad%e0%b8%9a%e0%b8%84%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b9%88%e0%b8%b2-excess-%e0%b8%84%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%97%e0%b9%88%e0%b8%b2%e0%b9%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a-%e0%b8%8a%e0%b8%99%e0%b8%97%e0%b9%89%e0%b8%b2%e0%b8%a2-%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%aa%e0%b8%a1%e0%b8%ad%e0%b9%84%e0%b8%9b-%e0%b8%88%e0%b8%a3%e0%b8%b4/?PurgeAll=1",
//                "/car-insurance/articles/4-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%96%e0%b8%b9%e0%b8%81-%e0%b9%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a2%e0%b8%81%e0%b9%80%e0%b8%a5%e0%b8%b4%e0%b8%81%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%b1%e0%b8%9a%e0%b9%84%e0%b8%9f/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%81%e0%b9%88%e0%b8%b2-%e0%b8%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%9b%e0%b8%b4%e0%b8%94-%e0%b8%81%e0%b8%b1%e0%b8%9a-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99-%E0%B8%9A%E0%B8%A3%E0%B8%B4%E0%B8%A9%E0%B8%B1%E0%B8%97%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B9%82%E0%B8%9A%E0%B8%A3%E0%B8%81%E0%B9%80%E0%B8%81%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A0%E0%B8%B1%E0%B8%A2?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b8%ab%e0%b8%a3%e0%b8%b7%e0%b8%ad%e0%b9%84%e0%b8%a1%e0%b9%88-%e0%b8%97%e0%b8%b3-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%8b%e0%b9%88%e0%b8%ad/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%89%e0%b8%b8%e0%b8%81%e0%b9%80%e0%b8%89%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%a1%e0%b8%b2%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7%e0%b8%82%e0%b8%b1%e0%b8%9a-%e0%b8%ab%e0%b8%b2%e0%b8%81%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b8%e0%b8%9a%e0%b8%b1%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%A1%E0%B8%B2%E0%B8%97%E0%B8%A3%E0%B9%88%E0%B8%A7%E0%B8%A1-%E0%B9%83%E0%B8%84%E0%B8%A3%E0%B8%A3%E0%B8%B1%E0%B8%9A%E0%B8%9C%E0%B8%B4%E0%B8%94?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad-%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1%e0%b8%a3%e0%b8%96-%e0%b9%80%e0%b8%9e%e0%b8%a3%e0%b8%b2%e0%b8%b0%e0%b8%9d%e0%b8%99%e0%b8%95/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%81%e0%b8%9a%e0%b8%9a-p2p-lending-%e0%b8%8a%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b9%83%e0%b8%ab%e0%b8%a1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%b2%e0%b8%ab%e0%b8%b4%e0%b8%99-%e0%b8%a1%e0%b8%b2%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%b1%e0%b8%87-%e0%b8%88%e0%b8%b0%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%83%e0%b8%9a%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88-%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%95%e0%b9%89%e0%b8%ad/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a1%e0%b8%ad%e0%b9%84%e0%b8%8b%e0%b8%84%e0%b9%8c-%e0%b8%8a%e0%b8%99%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7%e0%b8%ab%e0%b8%99%e0%b8%b5-%e0%b9%81%e0%b8%96%e0%b8%a1%e0%b8%97%e0%b8%b3%e0%b8%81%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a3%e0%b8%a7%e0%b8%a2-%e0%b9%84%e0%b8%94%e0%b9%89%e0%b9%81%e0%b8%99%e0%b9%88%e0%b8%99%e0%b8%ad%e0%b8%99-%e0%b8%96%e0%b9%89%e0%b8%b2%e0%b8%97%e0%b8%b3%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b9%80/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%95%E0%B8%B4%E0%B8%94%E0%B9%81%E0%B8%81%E0%B9%8A%E0%B8%AA-lpg-%E0%B8%AB%E0%B8%A3%E0%B8%B7%E0%B8%AD-ngv-%E0%B9%80%E0%B8%9A%E0%B8%B5%E0%B9%89%E0%B8%A2%E0%B8%9B%E0%B8%A3%E0%B8%B0/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%a3%e0%b8%ad%e0%b8%a2%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%B0%E0%B9%80%E0%B8%9A%E0%B8%B4%E0%B8%94-%E0%B8%88%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B9%82%E0%B8%94%E0%B8%99%E0%B8%A5%E0%B8%B9%E0%B8%81%E0%B8%AB%E0%B8%A5%E0%B8%87/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B9%81%E0%B8%95%E0%B9%88%E0%B8%87-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87%E0%B9%84%E0%B8%AB%E0%B8%A1/?PurgeAll=1",
//                "/personal-loan/articles/%E0%B9%80%E0%B8%87%E0%B8%B4%E0%B8%99%E0%B8%94%E0%B9%88%E0%B8%A7%E0%B8%99-checklist/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96-10-%e0%b8%9b%e0%b8%b5-%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b9%84%e0%b8%ab/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9C%E0%B9%88%E0%B8%AD%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B9%84%E0%B8%9B%E0%B9%80%E0%B8%94%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%81%E0%B8%A1%E0%B8%99-%E0%B8%9B%E0%B8%B0%E0%B8%97%E0%B8%B0-%E0%B8%AD%E0%B8%AA%E0%B8%B9%E0%B8%A3%E0%B8%98%E0%B8%B2%E0%B8%95%E0%B8%B8/?PurgeAll=1",
//                "/car-insurance/articles/4-%E0%B8%84%E0%B8%B3%E0%B8%96%E0%B8%B2%E0%B8%A1%E0%B9%80%E0%B8%A7%E0%B8%A5%E0%B8%B2-%E0%B8%8B%E0%B8%B7%E0%B9%89%E0%B8%AD%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%97%E0%B9%88%E0%B8%A7%E0%B8%A1%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B8%AB%E0%B8%B2%E0%B8%A2-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B8%8A%E0%B8%99%E0%B8%84%E0%B8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%8B%E0%B9%88%E0%B8%AD%E0%B8%A1%E0%B8%AB%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%8B%E0%B9%88%E0%B8%AD%E0%B8%A1%E0%B8%AD%E0%B8%B9%E0%B9%88/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B9%84%E0%B8%9B%E0%B9%80%E0%B8%94%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%81%E0%B8%A1%E0%B8%99-%E0%B8%9B%E0%B8%B0%E0%B8%97%E0%B8%B0-%E0%B8%AD%E0%B8%AA%E0%B8%B9%E0%B8%A3%E0%B8%98%E0%B8%B2%E0%B8%95%E0%B8%B8/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%AA%E0%B9%84%E0%B8%9B%E0%B9%80%E0%B8%94%E0%B8%AD%E0%B8%A3%E0%B9%8C%E0%B9%81%E0%B8%A1%E0%B8%99-%E0%B8%9B%E0%B8%B0%E0%B8%97%E0%B8%B0-%E0%B8%AD%E0%B8%AA%E0%B8%B9%E0%B8%A3%E0%B8%98%E0%B8%B2%E0%B8%95%E0%B8%B8/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%99%E0%B9%89%E0%B8%B3%E0%B8%97%E0%B9%88%E0%B8%A7%E0%B8%A1%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%84%E0%B8%B8%E0%B9%89%E0%B8%A1%E0%B8%84%E0%B8%A3%E0%B8%AD%E0%B8%87/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%A3%E0%B8%96%E0%B8%AB%E0%B8%B2%E0%B8%A2-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%A3%E0%B8%96%E0%B8%8A%E0%B8%99%E0%B8%84%E0%B8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%8B%E0%B9%88%E0%B8%AD%E0%B8%A1%E0%B8%AB%E0%B9%89%E0%B8%B2%E0%B8%87%E0%B8%81%E0%B8%B1%E0%B8%9A%E0%B8%8B%E0%B9%88%E0%B8%AD%E0%B8%A1%E0%B8%AD%E0%B8%B9%E0%B9%88/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%95%E0%B8%B1%E0%B8%A7%E0%B8%9C%E0%B8%B9%E0%B9%89%E0%B8%82%E0%B8%B1%E0%B8%9A%E0%B8%82%E0%B8%B5%E0%B9%88/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B9%80%E0%B8%AA%E0%B8%B5%E0%B8%A2%E0%B8%AB%E0%B8%B2%E0%B8%A2%E0%B8%AA%E0%B9%88%E0%B8%A7%E0%B8%99%E0%B9%81%E0%B8%A3%E0%B8%81/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%9E%E0%B8%A3%E0%B8%9A-%E0%B8%81%E0%B8%B1%E0%B8%9A-%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%97%E0%B8%B8%E0%B8%99%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99-%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96%E0%B8%A2%E0%B8%99%E0%B8%95%E0%B9%8C%E0%B8%AD%E0%B8%AD%E0%B8%99%E0%B9%84%E0%B8%A5%E0%B8%99%E0%B9%8C?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%ad%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%94%e0%b8%ad%e0%b8%81%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7/?PurgeAll=1",
//                "/banking-finance/articles/jcb-visa-mastercard-%e0%b8%96%e0%b8%b7%e0%b8%ad%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b9%84%e0%b8%ab%e0%b8%99%e0%b8%94%e0%b8%b5%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a3%e0%b8%b5%e0%b9%84%e0%b8%9f%e0%b9%81%e0%b8%99%e0%b8%99%e0%b8%8b%e0%b9%8c%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%83%e0%b8%ab%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b8%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%9a/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%97%e0%b8%b8%e0%b8%9a%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%8a%e0%b8%b1/?PurgeAll=1",
//                "/personal-loan/articles/statement-%e0%b8%94%e0%b8%b9%e0%b8%94%e0%b8%b5%e0%b8%81%e0%b9%87-%e0%b8%82%e0%b8%ad%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%87%e0%b9%88/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a3%e0%b8%b5%e0%b9%84%e0%b8%9f%e0%b9%81%e0%b8%99%e0%b8%99%e0%b8%8b%e0%b9%8c%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%83%e0%b8%ab%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b8%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%9a/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%97%e0%b8%b8%e0%b8%9a%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%8a%e0%b8%b1/?PurgeAll=1",
//                "/personal-loan/articles/statement-%e0%b8%94%e0%b8%b9%e0%b8%94%e0%b8%b5%e0%b8%81%e0%b9%87-%e0%b8%82%e0%b8%ad%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%87%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B8%84%E0%B9%88%E0%B8%B2%E0%B8%82%E0%B8%B2%E0%B8%94%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B9%82%E0%B8%A2%E0%B8%8A%E0%B8%99%E0%B9%8C%E0%B8%88%E0%B8%B2%E0%B8%81%E0%B8%81%E0%B8%B2%E0%B8%A3%E0%B9%83%E0%B8%8A%E0%B9%89%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%99%e0%b8%84%e0%b9%89%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%82/?PurgeAll=1",
//                "/banking-finance/articles/4-%e0%b8%8a%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b8%99%e0%b9%89%e0%b8%b3/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b9%80%e0%b8%9e%e0%b8%a3%e0%b8%b2%e0%b8%b0%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3%e0%b8%84%e0%b8%b8%e0%b8%93%e0%b8%96%e0%b8%b6%e0%b8%87-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%ab%e0%b8%b2%e0%b8%a2%e0%b8%97%e0%b8%b3%e0%b8%a2%e0%b8%b1%e0%b8%87%e0%b9%84%e0%b8%87%e0%b8%94%e0%b8%b5/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%b1%e0%b8%87/",
//                "/uncategorized/articles/%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b8%99%e0%b8%ad%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%9a-%e0%b8%a1%e0%b8%b2%e0%b8%a3%e0%b8%b9%e0%b9%89/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%a3%e0%b8%96%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%b0%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%88%e0%b8%b2%e0%b8%81%e0%b8%aa%e0%b8%96%e0%b8%b2%e0%b8%9a%e0%b8%b1%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%99%e0%b8%b1%e0%b8%87%e0%b8%aa%e0%b8%b7%e0%b8%ad%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%a2-%e0%b8%97%e0%b8%b3%e0%b8%a2%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%82%e0%b8%ad%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b8%a7%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9a%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%99%e0%b8%b1%e0%b8%87%e0%b8%aa%e0%b8%b7%e0%b8%ad%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%ab%e0%b8%b2%e0%b8%a2-%e0%b8%97%e0%b8%b3%e0%b8%a2%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%82%e0%b8%ad%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b8%a7%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9a%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%81%e0%b8%a5%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%94%e0%b8%94-%e0%b8%a1%e0%b8%b5%e0%b8%9c%e0%b8%a5%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%b0-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%84%e0%b8%ae%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%94-%e0%b8%84%e0%b8%b7%e0%b8%ad%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%ab%e0%b8%b1%e0%b8%aa%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%ad%e0%b8%87-%e0%b8%a3%e0%b8%96%e0%b8%9a%e0%b8%a3%e0%b8%a3%e0%b8%97%e0%b8%b8%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%82%e0%b8%9a%e0%b8%a3%e0%b8%81%e0%b9%80%e0%b8%81%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87-%e0%b9%84%e0%b8%9f%e0%b9%84%e0%b8%ab%e0%b8%a1%e0%b9%89%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b9%84%e0%b8%ab%e0%b8%99%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b8%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%95%e0%b8%a7%e0%b9%8c%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%87-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b9%88%e0%b8%b2%e0%b8%a3%e0%b8%b9%e0%b9%89-%e0%b8%84%e0%b8%99%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b8%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%b4%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%95%e0%b8%a7%e0%b9%8c%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%87-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b9%88%e0%b8%b2%e0%b8%a3%e0%b8%b9%e0%b9%89-%e0%b8%84%e0%b8%99%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%99%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%97%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%83%e0%b8%9a%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b2%e0%b8%81%e0%b8%a5-%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%ad%e0%b8%81%e0%b8%aa%e0%b8%b2%e0%b8%a3%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%ab%e0%b8%a7%e0%b8%a2-%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b8%a2%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%83%e0%b8%99%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%a2%e0%b8%b7%e0%b8%a1%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%9b%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b9%89%e0%b8%ad%e0%b8%99%e0%b8%a8%e0%b8%a3-%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b8%e0%b8%9a/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-15000-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99-%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99-%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%84%e0%b8%b9/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%84%e0%b8%b9/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81-%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%a3%e0%b8%96-%e0%b8%9a%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b9%86/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-cash-back-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%99%e0%b9%88%e0%b8%b2%e0%b8%aa%e0%b8%99%e0%b9%83%e0%b8%88/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%84%e0%b8%b3%e0%b8%99%e0%b8%a7%e0%b8%93%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b%e0%b8%b563/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-cash-back-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%99%e0%b9%88%e0%b8%b2%e0%b8%aa%e0%b8%99%e0%b9%83%e0%b8%88/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%84%e0%b8%b3%e0%b8%99%e0%b8%a7%e0%b8%93%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%9b%e0%b8%b563/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%84%e0%b8%9b%e0%b8%a0-%e0%b8%84%e0%b8%b7%e0%b8%ad-%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a2%e0%b8%b7%e0%b9%88%e0%b8%99%e0%b8%82%e0%b8%ad%e0%b8%84%e0%b8%b7%e0%b8%99%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b52560/?PurgeAll=1",
//                "/car-care/articles/%e0%b8%a2%e0%b8%b7%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%96%e0%b8%a7%e0%b8%b2%e0%b8%a2%e0%b8%94%e0%b8%ad%e0%b8%81%e0%b9%84%e0%b8%a1%e0%b9%89%e0%b8%88%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%ab%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%81%e0%b8%9e%e0%b8%ad%e0%b9%80%e0%b8%9e%e0%b8%b5%e0%b8%a2%e0%b8%87/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/driving-tips/articles/%e0%b9%80%e0%b8%81%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b9%82%e0%b8%95-%e0%b8%a2%e0%b8%b7%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-ltf/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%96%e0%b9%89%e0%b8%b2%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8/?PurgeAll=1",
//                "/driving-tips/articles/%e0%b9%80%e0%b8%81%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b9%82%e0%b8%95-%e0%b8%a2%e0%b8%b7%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-ltf/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%96%e0%b9%89%e0%b8%b2%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88-%e0%b8%84%e0%b8%99%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81%e0%b8%a3%e0%b8%a7%e0%b8%a2-%e0%b8%97%e0%b8%b3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%ab%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%ad%e0%b8%b9%e0%b9%88-%e0%b9%81%e0%b8%95%e0%b8%81%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81%e0%b8%ab%e0%b8%a5%e0%b8%b8%e0%b8%94%e0%b9%81%e0%b8%9a%e0%b8%a5%e0%b9%87%e0%b8%81%e0%b8%a5%e0%b8%b4%e0%b8%aa%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%97%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%aa%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%a3%e0%b8%a7%e0%b8%a2/?PurgeAll=1",
//                "/driving-tips/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%81%e0%b8%a5-%e0%b8%9b%e0%b8%a5%e0%b8%ad%e0%b8%94%e0%b8%a0%e0%b8%b1%e0%b8%a2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%a1%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%96%e0%b8%b8%e0%b8%87%e0%b8%a5%e0%b8%a1%e0%b8%99%e0%b8%b4%e0%b8%a3%e0%b8%a0%e0%b8%b1%e0%b8%a2-air-bags/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%86/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%81%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%a2%e0%b8%b9%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b9%81%e0%b8%95%e0%b9%88%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b8%ad%e0%b8%a1%e0%b8%a5%e0%b8%b2%e0%b8%ad%e0%b8%ad%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b9%81%e0%b8%95%e0%b9%88%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b8%ad%e0%b8%a1%e0%b8%a5%e0%b8%b2%e0%b8%ad%e0%b8%ad%e0%b8%81/?PurgeAll=1",
//                "/credit-card/articles/visa-%e0%b9%81%e0%b8%a5%e0%b8%b0-mastercard/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b9%8c%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%84%e0%b8%b9%e0%b9%88%e0%b8%aa%e0%b8%a1%e0%b8%a3%e0%b8%aa/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%a8%e0%b8%a3%e0%b8%a9%e0%b8%90%e0%b8%b5%e0%b8%a1%e0%b8%99%e0%b8%b8%e0%b8%a9%e0%b8%a2%e0%b9%8c%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%8e%e0%b8%ab%e0%b8%a1%e0%b8%b2%e0%b8%a2%e0%b8%97%e0%b8%a7%e0%b8%87%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%97%e0%b8%84%e0%b8%99%e0%b8%b4%e0%b8%84%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96-%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%a1-%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%99-3%e0%b8%9e%e0%b8%a5%e0%b8%b1%e0%b8%aa/?PurgeAll=1",
//                "/driving-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b8%b4%e0%b8%97%e0%b8%98%e0%b8%b4%e0%b8%97%e0%b8%b3%e0%b8%9f%e0%b8%b1%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%aa%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%82%e0%b8%88%e0%b8%a3%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%82%e0%b8%88%e0%b8%a3%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b4%e0%b9%89%e0%b8%87%e0%b9%84%e0%b8%a7%e0%b9%89%e0%b8%99%e0%b8%b2%e0%b8%99%e0%b9%86/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%9f%e0%b8%a3%e0%b8%b5-cashback/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%94%e0%b8%b9%e0%b9%81%e0%b8%a5%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a2%e0%b8%b7%e0%b9%88%e0%b8%99%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b8%b2%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%97%e0%b8%b8%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%82%e0%b9%82%e0%b8%a1%e0%b8%a2%e0%b8%97%e0%b8%a3%e0%b8%b1%e0%b8%9e%e0%b8%a2%e0%b9%8c%e0%b8%aa%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%94%e0%b8%b9%e0%b9%81%e0%b8%a5%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a2%e0%b8%b7%e0%b9%88%e0%b8%99%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b8%b2%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%97%e0%b8%b8%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%82%e0%b9%82%e0%b8%a1%e0%b8%a2%e0%b8%97%e0%b8%a3%e0%b8%b1%e0%b8%9e%e0%b8%a2%e0%b9%8c%e0%b8%aa%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%89%e0%b9%89%e0%b8%ad%e0%b9%82%e0%b8%81%e0%b8%87%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b9%81%e0%b8%96%e0%b8%a1%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88%e0%b8%9b%e0%b8%b5-2560/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%a5%e0%b8%a2%e0%b8%b8%e0%b8%97%e0%b8%98%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%95%e0%b8%a5%e0%b8%b2%e0%b8%94/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a2%e0%b8%81%e0%b9%80%e0%b8%a5%e0%b8%b4%e0%b8%81%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9b%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-cash-back/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%af-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%8a%e0%b8%99%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7%e0%b8%ab%e0%b8%99%e0%b8%b5/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%aa%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%ad%e0%b9%80%e0%b8%97%e0%b8%a1%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%b1%e0%b8%94%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b9%80%e0%b8%81%e0%b8%a9%e0%b8%b5%e0%b8%a2%e0%b8%93/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%aa%e0%b8%96%e0%b8%b2%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%81%e0%b8%99%e0%b8%a7%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a5%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a1%e0%b8%99%e0%b8%b8%e0%b8%a9%e0%b8%a2%e0%b9%8c%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b8%b4%e0%b8%aa%e0%b8%b1%e0%b8%a2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%9a%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%95%e0%b9%89%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b8%ad%e0%b8%9b%e0%b8%9b%e0%b8%b4%e0%b8%87%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%87%e0%b8%99%e0%b8%ad%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-2017/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a0%e0%b8%b2%e0%b8%84%e0%b8%9a%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b9%88%e0%b8%b3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%9f%e0%b9%84%e0%b8%ab%e0%b8%a1%e0%b9%89%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%ab%e0%b8%a1%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8-%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84%e0%b8%ab%e0%b8%a1%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8-%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%a0%e0%b8%97%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b9%82%e0%b8%89%e0%b8%a1-%e0%b8%a1%e0%b8%842560/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%8d%e0%b8%8a%e0%b8%b5/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%88%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%94-%e0%b8%84%e0%b8%b7%e0%b8%ad%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%80%e0%b8%94%e0%b9%88%e0%b8%99-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%88%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%b2%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%8a%e0%b8%b5%e0%b8%a7%e0%b8%b4%e0%b8%95%e0%b8%81%e0%b8%b1%e0%b8%9a-ltf/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b9%82%e0%b8%aa%e0%b8%94-gen-y/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%8a%e0%b8%b1%e0%b9%89%e0%b8%99-1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9c%e0%b9%88%e0%b8%ad%e0%b8%99-0-%e0%b9%80%e0%b8%9b%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%80%e0%b8%8b%e0%b9%87%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%9e%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/office-christmas-party/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a1%e0%b8%b2%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b8%ad%e0%b8%99%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b9%83%e0%b8%99%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%9d%e0%b8%b2%e0%b8%81%e0%b9%81%e0%b8%9a%e0%b8%87%e0%b8%81%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%9d%e0%b8%b2%e0%b8%81%e0%b9%81%e0%b8%9a%e0%b8%87%e0%b8%81%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b8%a0%e0%b8%b2%e0%b8%a7%e0%b8%b0%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%9f%e0%b9%89%e0%b8%ad/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%8b%e0%b9%89%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%81%e0%b8%a5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d%e0%b8%9b%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%95%e0%b8%b1%e0%b9%89%e0%b8%87%e0%b9%81%e0%b8%84%e0%b8%a1%e0%b8%9b%e0%b9%8c-%e0%b8%9a%e0%b8%99%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%84%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%a9%e0%b8%b2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%8a%e0%b8%b5%e0%b8%a7%e0%b8%b4%e0%b8%95%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%95%e0%b8%a5%e0%b8%ad%e0%b8%94%e0%b8%8a%e0%b8%b5%e0%b8%9e-%e0%b8%aa/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%94%e0%b8%b5%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b9%80%e0%b8%aa%e0%b8%b5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%87%e0%b8%aa%e0%b8%b1%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%9b%e0%b8%b4%e0%b9%89%e0%b8%87%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%8b%e0%b8%b5%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%9b%e0%b8%b4%e0%b9%89%e0%b8%87%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%8b%e0%b8%b5%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%80%e0%b8%99%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b8%a2-%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%96%e0%b8%b2%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%97%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%99%e0%b9%87%e0%b8%95%e0%b9%84%e0%b8%ad%e0%b8%94%e0%b8%ad%e0%b8%a5%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b8%a5%e0%b8%94%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87-%e0%b8%88%e0%b8%a1%e0%b8%99%e0%b9%89%e0%b8%b3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a1%e0%b8%ad%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%84%e0%b8%8b%e0%b8%84%e0%b9%8c%e0%b8%88%e0%b8%b4%e0%b8%95%e0%b8%ad%e0%b8%b2%e0%b8%aa%e0%b8%b2/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%88%e0%b9%87%e0%b8%84-%e0%b8%9a%e0%b8%a3%e0%b8%b2%e0%b8%a7%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%96%e0%b8%a7%e0%b8%b2%e0%b8%a2%e0%b8%9a%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%a3%e0%b8%a1%e0%b8%a8%e0%b8%9e/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%ad%e0%b8%87%e0%b8%84%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%aa%e0%b8%95%e0%b8%a1%e0%b8%9b%e0%b9%8c%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%a3%e0%b8%a1%e0%b8%89%e0%b8%b2%e0%b8%a2%e0%b8%b2%e0%b8%a5%e0%b8%b1%e0%b8%81%e0%b8%a9%e0%b8%93%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9a%e0%b8%b1%e0%b8%aa-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%aa%e0%b9%88%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%8a%e0%b8%b2%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%81-%e0%b9%83%e0%b8%99%e0%b8%ab%e0%b8%a5%e0%b8%a7%e0%b8%87/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a2%e0%b9%84%e0%b8%a7%e0%b9%89%e0%b8%97%e0%b8%b8%e0%b8%81%e0%b8%82%e0%b9%8c/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%80%e0%b8%aa%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%aa%e0%b8%b5%e0%b8%94%e0%b8%b3-%e0%b9%81%e0%b8%88%e0%b8%81%e0%b8%9b%e0%b8%8a%e0%b8%8a/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%99%e0%b9%87%e0%b8%95%e0%b9%84%e0%b8%ad%e0%b8%94%e0%b8%ad%e0%b8%a5%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%99%e0%b9%87%e0%b8%95%e0%b9%84%e0%b8%ad%e0%b8%94%e0%b8%ad%e0%b8%a5%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87-%e0%b8%88%e0%b8%a1%e0%b8%99%e0%b9%89%e0%b8%b3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a1%e0%b8%ad%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%84%e0%b8%8b%e0%b8%84%e0%b9%8c%e0%b8%88%e0%b8%b4%e0%b8%95%e0%b8%ad%e0%b8%b2%e0%b8%aa%e0%b8%b2/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%88%e0%b9%87%e0%b8%84-%e0%b8%9a%e0%b8%a3%e0%b8%b2%e0%b8%a7%e0%b8%99%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%96%e0%b8%a7%e0%b8%b2%e0%b8%a2%e0%b8%9a%e0%b8%b1%e0%b8%87%e0%b8%84%e0%b8%a1%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%a3%e0%b8%a1%e0%b8%a8%e0%b8%9e/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%ad%e0%b8%87%e0%b8%84%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%aa%e0%b8%95%e0%b8%a1%e0%b8%9b%e0%b9%8c%e0%b8%9e%e0%b8%a3%e0%b8%b0%e0%b8%9a%e0%b8%a3%e0%b8%a1%e0%b8%89%e0%b8%b2%e0%b8%a2%e0%b8%b2%e0%b8%a5%e0%b8%b1%e0%b8%81%e0%b8%a9%e0%b8%93%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9a%e0%b8%b1%e0%b8%aa-%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%aa%e0%b9%88%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%8a%e0%b8%b2%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%81-%e0%b9%83%e0%b8%99%e0%b8%ab%e0%b8%a5%e0%b8%a7%e0%b8%87/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a2%e0%b9%84%e0%b8%a7%e0%b9%89%e0%b8%97%e0%b8%b8%e0%b8%81%e0%b8%82%e0%b9%8c/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%80%e0%b8%aa%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%aa%e0%b8%b5%e0%b8%94%e0%b8%b3-%e0%b9%81%e0%b8%88%e0%b8%81%e0%b8%9b%e0%b8%8a%e0%b8%8a/?PurgeAll=1",
//                "/financial-tips/articles/harry-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%80%e0%b8%84%e0%b8%a2-%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a5%e0%b9%88%e0%b8%b2%e0%b9%81%e0%b8%95%e0%b9%89%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/driving-tips/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9d%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%a5%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%9f%e0%b9%8c%e0%b8%aa%e0%b9%84%e0%b8%95%e0%b8%a5%e0%b9%8c-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%80%e0%b8%97%e0%b8%84%e0%b8%99%e0%b8%b4%e0%b8%84%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-geny/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b8%8a%e0%b8%b2%e0%b8%95%e0%b8%b4-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%81%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%94-vs-%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b9%86/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%94%e0%b8%b5%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%a2%e0%b9%88-%e0%b9%86/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89-%e0%b8%a2%e0%b8%b6%e0%b8%94%e0%b8%97%e0%b8%a3%e0%b8%b1%e0%b8%9e%e0%b8%a2%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%aa%e0%b8%b1%e0%b8%81%e0%b8%97%e0%b8%b5/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b0%e0%b8%aa%e0%b8%b1%e0%b9%89%e0%b8%99-2/?PurgeAll=1",
//                "/credit-card/articles/%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b8%a7%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-6/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ad%e0%b8%87-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%88%e0%b8%a3%e0%b8%b4%e0%b8%87%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%97%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%97%e0%b8%b3%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/credit-card/articles/5%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%87-%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%81%e0%b8%9a%e0%b8%87%e0%b8%81%e0%b9%8c%e0%b8%81%e0%b8%aa%e0%b8%b4%e0%b8%81%e0%b8%a3-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%97%e0%b9%89%e0%b8%a7%e0%b8%87/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%a8%e0%b8%b9%e0%b8%99%e0%b8%a2%e0%b9%8c-%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%ad%e0%b8%b9%e0%b9%88/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%82%e0%b8%88%e0%b8%a3%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b8%b2%e0%b8%a7-gen-y-%e0%b8%a1%e0%b8%b5%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%89%e0%b8%a5%e0%b8%ad%e0%b8%87%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%a1%e0%b9%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/credit-card/articles/%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%af-piggipo-%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b8%af/?PurgeAll=1",
//                "/lifestyle/articles/pokemon-go-%e0%b9%80%e0%b8%81%e0%b8%a1/?PurgeAll=1",
//                "/car-insurance/articles/7-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%9a%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-4/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a7%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%b8%e0%b9%88%e0%b8%99-5-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%ab%e0%b8%8d%e0%b8%b4%e0%b8%87-%e0%b9%80%e0%b8%81%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/7-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/7-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-4/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a7%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%b8%e0%b9%88%e0%b8%99-5-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%ab%e0%b8%8d%e0%b8%b4%e0%b8%87-%e0%b9%80%e0%b8%81%e0%b9%88%e0%b8%87%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-7-%e0%b8%94%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%9a%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%88%e0%b8%b1%e0%b8%94%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%a8%e0%b8%b4%e0%b8%a5%e0%b8%9b%e0%b8%b0-4-%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%ad%e0%b8%b2%e0%b8%88%e0%b8%88%e0%b8%b0%e0%b8%a1%e0%b8%b5/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%aa%e0%b8%b0%e0%b8%aa%e0%b8%a1%e0%b8%84%e0%b8%b0%e0%b9%81%e0%b8%99%e0%b8%99-%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%a5%e0%b8%b0%e0%b8%9b/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b8%e0%b8%9b%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b9%8c%e0%b9%80%e0%b8%a5%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%81%e0%b8%a1-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%94%e0%b8%b5/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%a1%e0%b8%b9%e0%b8%a5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/credit-card/articles/visa-vs-mastercard-%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%b86-%e0%b8%88%e0%b8%b1%e0%b8%94%e0%b8%aa%e0%b8%a3%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%aa%e0%b8%9a%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%aa%e0%b8%b3%e0%b9%80%e0%b8%a3%e0%b9%87%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81%e0%b8%88%e0%b8%99-%e0%b9%83%e0%b8%84%e0%b8%a3-%e0%b9%86-%e0%b8%81%e0%b9%87%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81%e0%b8%88%e0%b8%99-%e0%b9%83%e0%b8%84%e0%b8%a3-%e0%b9%86-%e0%b8%81%e0%b9%87%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%98%e0%b8%99%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%b8%e0%b8%a1%e0%b8%b1%e0%b8%95%e0%b8%b4/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a1%e0%b8%b2%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b9%80%e0%b8%a7%e0%b9%87%e0%b8%9a%e0%b9%84%e0%b8%8b%e0%b8%95%e0%b9%8c%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9b%e0%b8%8a%e0%b8%8a-%e0%b9%80%e0%b8%ae-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%81%e0%b8%b2%e0%b8%a3-promptpay/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ab%e0%b8%a1%e0%b9%87%e0%b8%99%e0%b8%ad%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%81%e0%b8%a3%e0%b8%a1%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%aa%e0%b8%b1%e0%b8%8d%e0%b8%8d%e0%b8%b2%e0%b8%93%e0%b9%83%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3-2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9d%e0%b8%b2%e0%b8%81%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%83%e0%b8%84%e0%b8%a3%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%87/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%81%e0%b8%a3%e0%b8%a1%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3%e0%b8%81%e0%b8%b1%e0%b8%9a-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%99-7-%e0%b8%9b%e0%b8%b5/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%98%e0%b8%b8%e0%b8%a3%e0%b8%81%e0%b8%b4%e0%b8%88-startup/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%a1%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a1%e0%b8%b5-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%8a%e0%b8%b4%e0%b8%9b%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/4-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b9%86-%e0%b9%83%e0%b8%99%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3-2/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3-2/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%81%e0%b8%a3%e0%b8%a1%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3%e0%b8%81%e0%b8%b1%e0%b8%9a-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%99-7-%e0%b8%9b%e0%b8%b5/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%98%e0%b8%b8%e0%b8%a3%e0%b8%81%e0%b8%b4%e0%b8%88-startup/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%a1%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a1%e0%b8%b5-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorized/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b8%8a%e0%b8%b4%e0%b8%9b%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/4-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b9%86-%e0%b9%83%e0%b8%99%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a1%e0%b8%b2%e0%b8%94%e0%b8%b9%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%84%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%81%e0%b8%a3%e0%b8%a1%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%8c%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2-%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-6/?PurgeAll=1",
//                "/lifestyle/articles/7-%e0%b8%a3%e0%b8%b2%e0%b8%a2%e0%b9%84%e0%b8%94%e0%b9%89%e0%b9%80%e0%b8%aa%e0%b8%a3%e0%b8%b4%e0%b8%a1/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%84%e0%b8%a3%e0%b8%ad%e0%b8%87-%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%97%e0%b9%88%e0%b8%a7%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%a3%e0%b8%b9%e0%b9%89-%e0%b9%84%e0%b8%9f%e0%b8%ab%e0%b8%99%e0%b9%89%e0%b8%b2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-5/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-5/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a3%e0%b8%b2%e0%b8%a2%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%b2%e0%b8%a2%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-4/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%ab%e0%b8%a5%e0%b8%b5%e0%b8%81%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%87-%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9b%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b8%a2%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/credit-card/articles/%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-3/?PurgeAll=1",
//                "/car-insurance/articles/3-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b9%86-%e0%b8%97%e0%b8%b3%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%aa%e0%b8%b2%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8-%e0%b8%a3%e0%b8%b9%e0%b8%94%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88-2/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%95%e0%b8%b1%e0%b8%a7-vespa/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%88%e0%b8%a3%e0%b8%b4%e0%b8%87-%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%b1%e0%b8%8d%e0%b8%ab%e0%b8%b2%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%8a%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%9a%e0%b8%b8%e0%b8%84%e0%b8%84%e0%b8%a5-3/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-2-%e0%b8%ab%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/3-%e0%b8%95%e0%b8%b1%e0%b8%a7%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%a2-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2-%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99-%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88/?PurgeAll=1",
//                "/financial-tips/articles/2-%e0%b8%ad%e0%b8%84%e0%b8%95%e0%b8%b4-%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%99%e0%b8%88%e0%b8%b5%e0%b8%ae%e0%b8%a2%e0%b8%ad%e0%b8%99-%e0%b8%aa%e0%b8%a7%e0%b8%a2%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%a1%e0%b8%b2%e0%b8%81/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a1%e0%b8%b5%e0%b8%ad%e0%b8%b3%e0%b8%99%e0%b8%b2%e0%b8%88%e0%b9%80%e0%b8%ab%e0%b8%99%e0%b8%b7%e0%b8%ad-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%88%e0%b8%b3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3-%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%9930/?PurgeAll=1",
//                "/car-insurance/articles/4-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2-%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2-%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/financial-tips/articles/2-%e0%b8%ad%e0%b8%84%e0%b8%95%e0%b8%b4-%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%99%e0%b8%88%e0%b8%b5%e0%b8%ae%e0%b8%a2%e0%b8%ad%e0%b8%99-%e0%b8%aa%e0%b8%a7%e0%b8%a2%e0%b9%81%e0%b8%a5%e0%b8%b0%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%a1%e0%b8%b2%e0%b8%81/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a1%e0%b8%b5%e0%b8%ad%e0%b8%b3%e0%b8%99%e0%b8%b2%e0%b8%88%e0%b9%80%e0%b8%ab%e0%b8%99%e0%b8%b7%e0%b8%ad-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%88%e0%b8%b3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b7%e0%b8%ad%e0%b8%99-%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%81%e0%b8%a7%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%aa%e0%b8%b4%e0%b9%88%e0%b8%87%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3-%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%9930/?PurgeAll=1",
//                "/car-insurance/articles/4-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%84%e0%b8%b0%e0%b9%81%e0%b8%99%e0%b8%99%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%aa%e0%b8%9b%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%95%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%99%e0%b8%a3%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/lifestyle/articles/8-%e0%b9%80%e0%b8%97%e0%b8%84%e0%b9%82%e0%b8%99%e0%b9%82%e0%b8%a5%e0%b8%a2%e0%b8%b5-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%84%e0%b8%b8%e0%b8%93%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a1%e0%b8%b5/?PurgeAll=1",
//                "/car-insurance/articles/4-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b9%80%e0%b8%ad%e0%b8%87-%e0%b8%94%e0%b9%89%e0%b8%a7%e0%b8%a2%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%84%e0%b8%b4/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%83%e0%b8%88/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%80%e0%b8%ab%e0%b8%b2%e0%b8%b0%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b9%80%e0%b8%ab%e0%b8%b2%e0%b8%b0%e0%b9%84%e0%b8%94%e0%b9%89/?PurgeAll=1",
//                "/financial-tips/articles/14-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%aa%e0%b8%b3%e0%b8%ab%e0%b8%a3%e0%b8%b1%e0%b8%9a-14-%e0%b8%81%e0%b8%b8%e0%b8%a1%e0%b8%a0%e0%b8%b2/?PurgeAll=1",
//                "/promotion/articles/5-%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86-2/?PurgeAll=1",
//                "/car-insurance/articles/3-%e0%b8%a5%e0%b8%94%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/4-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b9%82%e0%b8%94%e0%b8%99%e0%b9%81%e0%b8%ae%e0%b9%87%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a-%e0%b9%81%e0%b8%9a%e0%b8%a3%e0%b8%99%e0%b8%94%e0%b9%8c%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%84%e0%b8%9b%e0%b9%80%e0%b8%94%e0%b8%97-socialgiver/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%95%e0%b8%a3%e0%b8%b8%e0%b8%a9%e0%b8%88%e0%b8%b5%e0%b8%99-2559-%e0%b9%80%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%87%e0%b9%80%e0%b8%a2%e0%b8%b2%e0%b8%a7%e0%b8%a3%e0%b8%b2%e0%b8%8a/?PurgeAll=1",
//                "/financial-tips/articles/3-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%a0%e0%b8%97%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%a1%e0%b8%b9%e0%b8%a5%e0%b8%94%e0%b8%b5%e0%b9%84%e0%b8%ab%e0%b8%a1/?PurgeAll=1",
//                "/promotion/articles/5-%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ab%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%a7%e0%b8%a2/?PurgeAll=1",
//                "/financial-tips/articles/3-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%80%e0%b8%99%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%a3%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b9%81%e0%b8%a5%e0%b9%89%e0%b8%a7-%e0%b8%a3%e0%b8%96%e0%b8%95%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9f%e0%b8%b1%e0%b8%87%e0%b8%81%e0%b9%8c%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/banking-finance/articles/6-%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/banking-finance/articles/6-%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%84%e0%b8%b0%e0%b9%81%e0%b8%99%e0%b8%99%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/uncategorised/articles/6-%e0%b8%a5%e0%b8%b1%e0%b8%81%e0%b8%a9%e0%b8%93%e0%b8%b0-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b9%81%e0%b8%aa%e0%b8%94%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a1%e0%b8%ad%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86/?PurgeAll=1",
//                "/banking-finance/articles/4-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b0%e0%b8%aa%e0%b8%b1%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/7-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%ae%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%a7%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/4-%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a7%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%aa/?PurgeAll=1",
//                "/news-current-events/articles/bangkok-international-auto-salon-2016/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a5%e0%b9%88%e0%b8%99%e0%b9%82%e0%b8%97%e0%b8%a3%e0%b8%a8%e0%b8%b1%e0%b8%9e%e0%b8%97%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86/?PurgeAll=1",
//                "/promotion/articles/%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94%e0%b9%86/?PurgeAll=1",
//                "/banking-finance/articles/4-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b0%e0%b8%aa%e0%b8%b1%e0%b9%89/?PurgeAll=1",
//                "/lifestyle/articles/7-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%ae%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%a7%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/promotion/articles/4-%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a7%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%aa/?PurgeAll=1",
//                "/news-current-events/articles/bangkok-international-auto-salon-2016/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%a5%e0%b9%88%e0%b8%99%e0%b9%82%e0%b8%97%e0%b8%a3%e0%b8%a8%e0%b8%b1%e0%b8%9e%e0%b8%97%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%a5%e0%b9%80%e0%b8%a1%e0%b9%87%e0%b8%94%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%aa%e0%b8%95%e0%b9%8c%e0%b8%a1%e0%b8%b2%e0%b8%aa/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b9%81%e0%b8%ad%e0%b8%9e%e0%b9%81%e0%b8%97%e0%b9%87%e0%b8%81%e0%b8%8b%e0%b8%b5%e0%b9%88-%e0%b8%a2%e0%b8%ad%e0%b8%94%e0%b8%99%e0%b8%b4%e0%b8%a2%e0%b8%a1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%99%e0%b8%b1%e0%b9%88%e0%b8%87%e0%b9%83%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%8b%e0%b8%b5%e0%b8%97/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%87%e0%b8%b2%e0%b8%99-motor-expo-2015/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%87%e0%b8%b2%e0%b8%99-motor-expo-2015/?PurgeAll=1",
//                "/promotion/articles/5-%e0%b9%82%e0%b8%9b%e0%b8%a3%e0%b9%82%e0%b8%a1%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%9e%e0%b8%b4%e0%b9%80%e0%b8%a8%e0%b8%a9/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%84%e0%b8%ad%e0%b9%80%e0%b8%94%e0%b8%b5%e0%b8%a2%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d%e0%b8%9b%e0%b8%b5%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d/?PurgeAll=1",
//                "/uncategorised/articles/7-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%ab%e0%b8%b2%e0%b8%a3%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%9b/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2/?PurgeAll=1",
//                "/promotion/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/motor-expo-2015-%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%94-%e0%b9%80%e0%b8%9e%e0%b8%b5%e0%b8%a2%e0%b8%9a/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b9%80%e0%b8%81%e0%b8%a9%e0%b8%b5%e0%b8%a2%e0%b8%93/?PurgeAll=1",
//                "/financial-tips/articles/6-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9c%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b9%86/?PurgeAll=1",
//                "/promotion/articles/frank-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/6-%e0%b8%9a%e0%b8%b4%e0%b9%8a%e0%b8%81%e0%b9%84%e0%b8%9a%e0%b8%84%e0%b9%8c%e0%b9%80%e0%b8%88%e0%b8%ad%e0%b8%8a%e0%b9%89%e0%b8%b2%e0%b8%87/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%ab%e0%b8%b2%e0%b8%a2%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%87%e0%b8%99%e0%b8%ad%e0%b8%81-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%ab%e0%b8%b2%e0%b8%a3%e0%b8%98%e0%b8%b8%e0%b8%a3%e0%b8%81%e0%b8%b4%e0%b8%88/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b8%81%e0%b8%b2%e0%b8%a5/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ad%e0%b8%b9%e0%b9%88%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1%e0%b8%a3%e0%b8%96-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%8b%e0%b9%88%e0%b8%ad%e0%b8%a1/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%a2%e0%b8%b1%e0%b8%87%e0%b8%8a%e0%b8%b5%e0%b8%9e%e0%b8%9c%e0%b8%b9%e0%b9%89%e0%b8%aa%e0%b8%b9%e0%b8%87%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b8%a3%e0%b8%96%e0%b8%95%e0%b8%b4%e0%b8%94/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%98%e0%b8%99%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%84%e0%b8%97%e0%b8%a2-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%98%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b9%80%e0%b8%99%e0%b8%b5%e0%b8%a2%e0%b8%a1/?PurgeAll=1",
//                "/financial-tips/articles/6-%e0%b8%9a%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%94%e0%b9%80%e0%b8%81%e0%b8%a1-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99-%e0%b8%a5%e0%b8%94%e0%b8%ab%e0%b8%a2%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%a0%e0%b8%b2%e0%b8%a9%e0%b8%b5/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%a9%e0%b8%b1%e0%b8%97/?PurgeAll=1",
//                "/driving-tips/articles/7-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96-%e0%b8%82%e0%b8%b6%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%82%e0%b8%b2-%e0%b8%a5%e0%b8%87%e0%b9%80%e0%b8%82%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%87%e0%b8%9a%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%a1%e0%b8%b2%e0%b8%93-%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%95%e0%b8%b2%e0%b8%a1-%e0%b8%ab%e0%b8%99%e0%b8%b5%e0%b9%89-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%81%e0%b8%ab%e0%b9%88%e0%b8%87%e0%b8%8a%e0%b8%b2%e0%b8%95%e0%b8%b4/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9b%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b1%e0%b8%99-hacker/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%81%e0%b8%b5%e0%b8%a2%e0%b8%a3%e0%b9%8c%e0%b8%ad%e0%b8%ad%e0%b9%82%e0%b8%95%e0%b9%89-%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b8%9b%e0%b8%81%e0%b8%95%e0%b8%b4/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%84%e0%b8%82%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b9%83%e0%b8%88-%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%9a%e0%b8%b9%e0%b9%82%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88%e0%b8%9b%e0%b8%a5%e0%b8%ad%e0%b8%94%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%ae%e0%b8%b2%e0%b9%82%e0%b8%a5%e0%b8%a7%e0%b8%b5%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%81%e0%b8%ab%e0%b9%88%e0%b8%87%e0%b8%8a%e0%b8%b2%e0%b8%95%e0%b8%b4/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%96%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%b1%e0%b8%90-%e0%b8%a5%e0%b8%94%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-2558/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%b1%e0%b8%90-%e0%b8%a5%e0%b8%94%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%82%e0%b8%ad%e0%b8%99%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-2558/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b8%aa%e0%b8%a1%e0%b8%b1%e0%b8%84%e0%b8%a3%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b9%80%e0%b8%a5%e0%b9%88%e0%b8%99-%e0%b8%ab%e0%b8%a7%e0%b8%a2-%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%a3%e0%b8%a7%e0%b8%a2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-4-%e0%b8%84%e0%b8%b3%e0%b8%96%e0%b8%b2%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%94%e0%b8%b9%e0%b9%81%e0%b8%a5-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%95%e0%b8%b2%e0%b8%81%e0%b8%9d%e0%b8%99/?PurgeAll=1",
//                "/banking-finance/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%94-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95-%e0%b8%9a%e0%b8%b1%e0%b8%95%e0%b8%a3%e0%b9%80%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%9a%e0%b8%95%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%8e-big-bike-%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b8%b2%e0%b8%a7%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%8e%e0%b8%ab%e0%b8%a1%e0%b8%b2%e0%b8%a2%e0%b8%88%e0%b8%a3%e0%b8%b2%e0%b8%88%e0%b8%a3-%e0%b9%81%e0%b8%9b%e0%b8%a5%e0%b8%81-%e0%b8%97%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%82%e0%b8%a5%e0%b8%81/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-2-3/?PurgeAll=1",
//                "/financial-tips/articles/5-%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87-%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%9a%e0%b8%b9%e0%b9%82%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%b3%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%89%e0%b8%b8%e0%b8%81%e0%b9%80%e0%b8%89%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%b3%e0%b8%a8%e0%b8%b1%e0%b8%9e%e0%b8%97%e0%b9%8c-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%9a%e0%b8%b8%e0%b8%84%e0%b8%84%e0%b8%a5%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a3%e0%b9%88%e0%b8%b3%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b8%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b2%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%ab%e0%b8%b4%e0%b8%99%e0%b8%99%e0%b9%89%e0%b8%b3/?PurgeAll=1",
//                "/financial-tips/articles/6-%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9e%e0%b9%88%e0%b8%ad%e0%b9%81%e0%b8%a1%e0%b9%88%e0%b8%aa%e0%b8%ad%e0%b8%99%e0%b8%a5%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/news-current-events/articles/bangkok-car-free-day-2015/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3/?PurgeAll=1",
//                "/financial-tips/articles/6-%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9e%e0%b9%88%e0%b8%ad%e0%b9%81%e0%b8%a1%e0%b9%88%e0%b8%aa%e0%b8%ad%e0%b8%99%e0%b8%a5%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/financial-tips/articles/6-%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9e%e0%b9%88%e0%b8%ad%e0%b9%81%e0%b8%a1%e0%b9%88%e0%b8%aa%e0%b8%ad%e0%b8%99%e0%b8%a5%e0%b8%b9%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%b2%e0%b8%84%e0%b8%b2%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99-%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%88%e0%b8%a3%e0%b8%b2%e0%b8%88%e0%b8%a3-%e0%b9%80%e0%b8%9e%e0%b8%b4/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%a7%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%a3%e0%b8%96-5-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/gen-y-vs-gen-z/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b8%84%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b5%e0%b8%a2%e0%b8%a7-%e0%b9%84%e0%b8%94%e0%b9%89%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/6-%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88-%e0%b8%ab%e0%b8%99%e0%b9%89%e0%b8%b2%e0%b8%9d%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/10-%e0%b8%82%e0%b9%89%e0%b8%ad-%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%94%e0%b8%b4%e0%b8%95%e0%b8%9a%e0%b8%b9%e0%b9%82%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b9%89%e0%b8%b2-%e0%b9%83%e0%b8%84%e0%b8%a3%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%9b%e0%b8%a5%e0%b8%ad%e0%b8%94%e0%b8%a0%e0%b8%b1%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%81%e0%b8%8e%e0%b9%80%e0%b8%ab%e0%b8%a5%e0%b9%87%e0%b8%81%e0%b8%8a%e0%b8%ad%e0%b8%9b%e0%b8%9b%e0%b8%b4%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%ab%e0%b8%b2%e0%b8%87%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a2%e0%b8%ad%e0%b8%94%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b9%82%e0%b8%95%e0%b9%82%e0%b8%a2%e0%b8%95%e0%b9%89%e0%b8%b2/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%8b%e0%b8%b8%e0%b8%9b%e0%b9%80%e0%b8%9b%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a5%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99%e0%b9%83%e0%b8%99%e0%b8%ab%e0%b8%b8%e0%b9%89%e0%b8%99-%e0%b8%a7%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%b8%e0%b9%88%e0%b8%99/?PurgeAll=1",
//                "/personal-loan/articles/%e0%b8%81%e0%b8%b9%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%9e%e0%b8%b4%e0%b9%88%e0%b8%a1%e0%b9%82%e0%b8%97%e0%b8%a9-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5-%e0%b9%83%e0%b8%9a%e0%b8%82/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%a2%e0%b8%b1%e0%b8%87%e0%b9%84%e0%b8%87%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b9%84%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/financial-tips/articles/9-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%8a%e0%b8%b4%e0%b8%a5%e0%b9%86-%e0%b9%81%e0%b8%95%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b8%b4%e0%b8%88%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%a1%e0%b9%88-bike-for-mom-%e0%b9%81%e0%b8%a5%e0%b8%b0-6-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b9%80/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-15-%e0%b8%84%e0%b8%b3%e0%b8%96%e0%b8%b2%e0%b8%a1%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%81%e0%b8%81%e0%b9%87%e0%b8%94%e0%b9%80%e0%b8%88%e0%b9%87%e0%b8%95-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-10-%e0%b9%81%e0%b8%81%e0%b9%87%e0%b8%94%e0%b9%80%e0%b8%88%e0%b9%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%9e%e0%b8%a3%e0%b8%a3%e0%b8%a9%e0%b8%b2-%e0%b8%99%e0%b8%b5%e0%b9%89-%e0%b8%81%e0%b8%b1%e0%b8%9a-7-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%99%e0%b9%88%e0%b8%b2/?PurgeAll=1",
//                "/lifestyle/articles/15-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%a7%e0%b8%a5%e0%b8%b2-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94-%e0%b8%aa%e0%b8%b8%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/7-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a2%e0%b8%b7%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8-%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/chevrolet-cruze-2015-%e0%b8%9e%e0%b8%a3%e0%b9%89%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%95%e0%b8%b1%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%a2%e0%b8%ad%e0%b8%94-%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-10-%e0%b8%ad/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ab%e0%b8%a5%e0%b8%b2%e0%b8%81%e0%b8%ab%e0%b8%a5%e0%b8%b2%e0%b8%a2%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%94%e0%b8%b5%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%b1%e0%b8%9a-e-claim/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%80%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94-%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b8/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94%e0%b8%aa%e0%b8%b9%e0%b8%9a%e0%b8%9a%e0%b8%b8%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b9%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87-%e0%b8%81%e0%b8%b1%e0%b8%9a-4-%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%88%e0%b9%89%e0%b8%87%e0%b8%82%e0%b9%88%e0%b8%b2%e0%b8%a7-%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%96%e0%b8%99%e0%b8%99-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-2-%e0%b8%aa/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a5%e0%b8%b1%e0%b9%88%e0%b8%99-%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b9%80%e0%b8%a5%e0%b8%b4%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad-%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/15-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%a7%e0%b8%a5%e0%b8%b2-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94-%e0%b8%aa%e0%b8%b8%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/7-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%a2%e0%b8%b7%e0%b8%94%e0%b8%ad%e0%b8%b2%e0%b8%a2%e0%b8%b8-%e0%b8%a2%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/chevrolet-cruze-2015-%e0%b8%9e%e0%b8%a3%e0%b9%89%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%95%e0%b8%b1%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%a2%e0%b8%ad%e0%b8%94-%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-10-%e0%b8%ad/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ab%e0%b8%a5%e0%b8%b2%e0%b8%81%e0%b8%ab%e0%b8%a5%e0%b8%b2%e0%b8%a2%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%94%e0%b8%b5%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%b1%e0%b8%9a-e-claim/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8a%e0%b8%b3%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9c%e0%b9%88%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%80%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94-%e0%b8%a1%e0%b8%b2%e0%b8%81%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%aa%e0%b8%b8/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ab%e0%b8%a2%e0%b8%b8%e0%b8%94%e0%b8%aa%e0%b8%b9%e0%b8%9a%e0%b8%9a%e0%b8%b8%e0%b8%ab%e0%b8%a3%e0%b8%b5%e0%b9%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87-%e0%b8%81%e0%b8%b1%e0%b8%9a-4-%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%84%e0%b8%a7/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%81%e0%b8%88%e0%b9%89%e0%b8%87%e0%b8%82%e0%b9%88%e0%b8%b2%e0%b8%a7-%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%96%e0%b8%99%e0%b8%99-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%97%e0%b8%b5%e0%b9%88-2-%e0%b8%aa/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a5%e0%b8%b1%e0%b9%88%e0%b8%99-%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b9%81%e0%b8%94%e0%b8%87-%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b9%80%e0%b8%a5%e0%b8%b4%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%80%e0%b8%a5%e0%b8%b7%e0%b8%ad%e0%b8%81%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad-%e0%b8%a3%e0%b8%96%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%aa%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a-%e0%b8%8b%e0%b8%b8%e0%b8%9b%e0%b9%80%e0%b8%9b%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%ae%e0%b8%b5%e0%b9%82%e0%b8%a3%e0%b9%88-%e0%b8%a3%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/16-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a-%e0%b9%80%e0%b8%a1%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%95%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%a1%e0%b8%ad%e0%b8%a7%e0%b8%94%e0%b9%82%e0%b8%89%e0%b8%a1-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-honda-br-v/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%9a%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%a2%e0%b8%ad%e0%b8%94-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%ad%e0%b8%b5%e0%b9%82/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a1%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b9%e0%b8%9a%e0%b8%b4%e0%b8%8a%e0%b8%b4-%e0%b8%9e%e0%b8%b1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a1%e0%b8%b4%e0%b8%95%e0%b8%8b%e0%b8%b9%e0%b8%9a%e0%b8%b4%e0%b8%8a%e0%b8%b4-%e0%b8%9e%e0%b8%b1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%99%e0%b8%a3%e0%b8%a7%e0%b8%a2%e0%b9%80%e0%b8%82%e0%b8%b2-%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a2%e0%b8%b1%e0%b8%87%e0%b9%84/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a3%e0%b8%b5%e0%b9%82%e0%b8%a1%e0%b8%97%e0%b8%aa%e0%b8%a1%e0%b8%b2%e0%b8%a3%e0%b9%8c%e0%b8%97%e0%b9%82%e0%b8%9f%e0%b8%99-%e0%b8%82/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b9%82%e0%b8%a3%e0%b8%84%e0%b9%80%e0%b8%a1%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%aa-mers/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b9%81%e0%b8%aa%e0%b8%94%e0%b8%87-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%84%e0%b8%99%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%81%e0%b8%a7%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a3%e0%b8%96%e0%b8%ab%e0%b8%b2%e0%b8%a2-%e0%b8%95%e0%b8%b4%e0%b8%94%e0%b9%84/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%ad%e0%b8%ad%e0%b8%a1%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%80%e0%b8%a3%e0%b8%b4%e0%b9%88/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b8%e0%b8%99%e0%b8%a3%e0%b8%a7%e0%b8%a1-%e0%b8%aa%e0%b8%b3%e0%b8%ab%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%ae%e0%b8%ad%e0%b8%99%e0%b8%94%e0%b9%89%e0%b8%b2-%e0%b8%a2%e0%b8%ad%e0%b8%94%e0%b8%82%e0%b8%b2%e0%b8%a2%e0%b8%9e%e0%b8%b8%e0%b9%88%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b8%89%e0%b8%b9%e0%b8%94/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%b0%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad-%e0%b8%a3%e0%b8%96-%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a7%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%81/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%a2-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b9%80%e0%b8%ab%e0%b8%99%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%a2-%e0%b8%a2%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/3-%e0%b8%95%e0%b9%89%e0%b8%99%e0%b9%80%e0%b8%ab%e0%b8%95%e0%b8%b8-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%a1%e0%b8%b2%e0%b8%aa%e0%b8%b2%e0%b8%a2-%e0%b8%9e%e0%b8%a3%e0%b9%89%e0%b8%ad%e0%b8%a1%e0%b8%a7/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%84%e0%b8%82%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%82%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b9%83%e0%b8%88-%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%84%e0%b8%a3%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/5-%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%a2%e0%b8%ad%e0%b8%94%e0%b9%80%e0%b8%a7%e0%b9%87%e0%b8%9a%e0%b9%84%e0%b8%8b%e0%b8%95%e0%b9%8c-%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%87%e0%b8%9a%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%82/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%94%e0%b8%b9%e0%b9%81%e0%b8%a5-%e0%b9%81%e0%b8%9a%e0%b8%95%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b8%b5%e0%b9%88%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b2%e0%b8%a7%e0%b8%aa%e0%b8%a7%e0%b8%a2-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%95%e0%b8%b1%e0%b8%a7-3-%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%82%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b9%83%e0%b8%81%e0%b8%a5%e0%b9%89%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b2%e0%b8%a7%e0%b8%aa%e0%b8%a7%e0%b8%a2-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%95%e0%b8%b1%e0%b8%a7-3-%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%82%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b2%e0%b8%a7%e0%b8%aa%e0%b8%a7%e0%b8%a2-%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b8%95%e0%b8%b1%e0%b8%a7-3-%e0%b9%81%e0%b8%aa%e0%b8%99%e0%b8%8a%e0%b8%b1%e0%b9%88%e0%b8%a7%e0%b9%82%e0%b8%a1/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b9%81%e0%b8%9a%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%97%e0%b8%b3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b9%88%e0%b8%b2%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b8%88%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%87%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%a5%e0%b8%b8%e0%b8%a2%e0%b8%99%e0%b9%89%e0%b8%b3-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3%e0%b9%83%e0%b8%ab/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%b2%e0%b8%a2%e0%b9%84%e0%b8%94%e0%b9%89%e0%b9%80%e0%b8%aa%e0%b8%a3%e0%b8%b4%e0%b8%a1/?PurgeAll=1",
//                "/uncategorised/articles/happy-hour-%e0%b8%9a%e0%b8%b2%e0%b8%a3%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94-%e0%b8%84%e0%b8%99%e0%b8%a3%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%99%e0%b8%b4%e0%b8%aa%e0%b8%aa%e0%b8%b1%e0%b8%99-%e0%b8%ad%e0%b8%b5%e0%b9%82%e0%b8%84%e0%b8%84%e0%b8%b2%e0%b8%a3%e0%b9%8c/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%aa%e0%b9%81%e0%b8%81%e0%b8%a1-scam-%e0%b8%a3%e0%b8%b9%e0%b9%89%e0%b8%97%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%81%e0%b9%8a%e0%b8%87%e0%b8%a5%e0%b8%a7%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%84%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87-diy/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b4%e0%b8%aa%e0%b8%b2%e0%b8%82%e0%b8%9a%e0%b8%b9%e0%b8%8a%e0%b8%b2-2558-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%95%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b9%84%e0%b8%9b%e0%b8%a7%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/technology/articles/brakepack-%e0%b8%99%e0%b8%b1%e0%b8%81%e0%b8%9b%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%88%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%a2%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/ladies-night-%e0%b9%81%e0%b8%ae%e0%b8%87%e0%b9%80%e0%b8%ad%e0%b9%89%e0%b8%b2%e0%b8%97%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8a%e0%b8%b2%e0%b8%a7-asean-%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%81%e0%b8%a3%e0%b8%96%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%a5%e0%b8%b0%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%a0%e0%b8%97/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a1%e0%b8%ab%e0%b8%b2%e0%b9%80%e0%b8%a8%e0%b8%a3%e0%b8%a9%e0%b8%90%e0%b8%b5-%e0%b8%a3%e0%b8%a7%e0%b8%a2-%e0%b9%82%e0%b8%8b%e0%b9%80%e0%b8%8a%e0%b8%b5%e0%b8%a2%e0%b8%a5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%a3%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%b3%e0%b8%aa%e0%b8%ad%e0%b8%99-%e0%b9%80%e0%b8%a3%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99%e0%b9%86-%e0%b8%97%e0%b8%ad%e0%b8%87%e0%b9%86/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%94%e0%b8%a3%e0%b8%96-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b9%83%e0%b8%ab%e0%b9%89-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%9b%e0%b8%a3%e0%b8%b1%e0%b8%9a/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ad%e0%b8%87/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b9%81%e0%b8%9c%e0%b9%88%e0%b8%99%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b9%84%e0%b8%ab%e0%b8%a7/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%8a%e0%b8%b8%e0%b8%94%e0%b9%80%e0%b8%88%e0%b9%89%e0%b8%b2%e0%b8%aa%e0%b8%b2%e0%b8%a7-%e0%b8%8a%e0%b8%a1%e0%b8%9e%e0%b8%b9%e0%b9%88-%e0%b8%ad%e0%b8%b2%e0%b8%a3%e0%b8%a2%e0%b8%b2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b8%aa%e0%b8%95%e0%b8%b2%e0%b9%81%e0%b8%81%e0%b8%a3%e0%b8%a1-%e0%b8%8a%e0%b9%87%e0%b8%ad%e0%b8%9b%e0%b8%9b%e0%b8%b4%e0%b9%89%e0%b8%87/?PurgeAll=1",
//                "/technology/articles/ubervsgrabcar/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9f%e0%b8%b5%e0%b9%80%e0%b8%88%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%ab%e0%b8%8d%e0%b8%b4%e0%b8%87%e0%b8%8a%e0%b8%ad%e0%b8%9a/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%b8%e0%b8%93%e0%b9%81%e0%b8%a1%e0%b9%88%e0%b8%a2%e0%b8%ad%e0%b8%94%e0%b8%99%e0%b8%b1%e0%b8%81%e0%b8%98%e0%b8%b8%e0%b8%a3%e0%b8%81%e0%b8%b4%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9a%e0%b8%b8%e0%b8%84%e0%b8%84%e0%b8%a5-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%aa%e0%b8%9a%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%aa%e0%b8%b3%e0%b9%80%e0%b8%a3%e0%b9%87%e0%b8%88/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%ad%e0%b8%b8%e0%b8%9b%e0%b8%81%e0%b8%a3%e0%b8%93%e0%b9%8c%e0%b9%80%e0%b8%aa%e0%b8%a3%e0%b8%b4%e0%b8%a1%e0%b9%83%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/money-expo-2015-%e0%b9%80%e0%b8%9b%e0%b8%b4%e0%b8%94%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%80%e0%b8%9b%e0%b9%87%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99%e0%b8%99%e0%b8%b1%e0%b8%81%e0%b8%9b%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%88%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%a2%e0%b8%b2%e0%b8%99-%e0%b8%82%e0%b9%88%e0%b8%b2%e0%b8%a7/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99%e0%b9%81%e0%b8%9b%e0%b8%a5%e0%b8%87-%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b8%aa%e0%b8%a0%e0%b8%b2%e0%b8%9e%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%ab%e0%b8%a5%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%b3%e0%b9%81%e0%b8%99%e0%b8%b0%e0%b8%99%e0%b8%b3%e0%b8%94%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b9%84%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%a3%e0%b8%96%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b8%ab%e0%b8%a3%e0%b8%b9-%e0%b8%aa%e0%b8%a7%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%b1%e0%b8%94%e0%b8%81%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%9b%e0%b9%8b%e0%b8%b2-%e0%b9%84%e0%b8%9b%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b9%80%e0%b8%aa%e0%b8%b2%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2%e0%b8%a5%e0%b9%89%e0%b8%a1%e0%b8%97%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%97%e0%b8%b3%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%88%e0%b8%ad%e0%b8%94%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%97%e0%b8%b3%e0%b8%87%e0%b8%b2%e0%b8%99-%e0%b8%97%e0%b8%b3%e0%b8%ad%e0%b8%a2%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%84%e0%b8%a3%e0%b8%ad%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9e%e0%b8%a4%e0%b8%95%e0%b8%b4%e0%b8%81%e0%b8%a3%e0%b8%a3%e0%b8%a1%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%82%e0%b8%b5%e0%b9%88-%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%aa%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%84%e0%b8%a1%e0%b8%b5%e0%b9%83%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b8%a1%e0%b8%b0%e0%b9%80%e0%b8%a3%e0%b9%87%e0%b8%87/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b9%80%e0%b8%aa%e0%b8%b5%e0%b8%a2%e0%b8%ab%e0%b8%b2%e0%b8%a2%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ad%e0%b8%87-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%a7%e0%b8%a3%e0%b8%97%e0%b8%b3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b9%80%e0%b8%ab%e0%b8%a1%e0%b9%87%e0%b8%99-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b9%81%e0%b8%81%e0%b9%89/?PurgeAll=1",
//                "/news-current-events/articles/7%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b8%ad%e0%b8%b1%e0%b8%99%e0%b8%95%e0%b8%a3%e0%b8%b2%e0%b8%a2-%e0%b8%8a%e0%b9%88%e0%b8%a7%e0%b8%87%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%95%e0%b9%88%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b9%80%e0%b8%97%e0%b8%a8/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%96%e0%b8%b2%e0%b8%a1-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%a9%e0%b8%b1%e0%b8%97%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%81%e0%b8%9b%e0%b8%a5%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%b9%e0%b9%88%e0%b8%a1%e0%b8%b7%e0%b8%ad-%e0%b8%a7%e0%b8%b2%e0%b8%87%e0%b9%81%e0%b8%9c%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%a2%e0%b8%b9%e0%b9%88%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b8%81%e0%b8%b2%e0%b8%a5%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%a7%e0%b8%81%e0%b8%b2%e0%b8%8d%e0%b8%88%e0%b8%99%e0%b9%8c-%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%a3%e0%b8%b5%e0%b8%a1%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%94%e0%b8%94-%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b8%81%e0%b8%b2%e0%b8%a5%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b9%80%e0%b8%97%e0%b8%a8%e0%b8%81%e0%b8%b2%e0%b8%a5%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%84%e0%b8%a3%e0%b8%b5%e0%b8%a1%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%94%e0%b8%94-%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%81%e0%b8%95%e0%b9%88%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9d%e0%b9%88%e0%b8%b2%e0%b8%9e%e0%b8%b2%e0%b8%a2%e0%b8%b8-%e0%b8%a5%e0%b8%b9%e0%b8%81%e0%b9%80%e0%b8%ab%e0%b9%87%e0%b8%9a/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88-%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%a1%e0%b8%ad%e0%b9%80%e0%b8%95%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%82%e0%b8%8a%e0%b8%a7%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/2558-%e0%b8%aa%e0%b8%87%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%80%e0%b8%9b%e0%b8%a5%e0%b8%b5%e0%b9%88%e0%b8%a2%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%88%e0%b8%94%e0%b8%97%e0%b8%b0%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b9%83%e0%b8%ab%e0%b8%a1%e0%b9%88/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a5%e0%b8%94%e0%b8%84%e0%b9%88%e0%b8%b2-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%94%e0%b8%b2%e0%b8%a3%e0%b8%b2%e0%b9%84%e0%b8%97%e0%b8%a2%e0%b8%81%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96-%e0%b8%a3%e0%b8%96%e0%b8%84%e0%b8%99%e0%b8%94%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%b1%e0%b8%87%e0%b8%a2%e0%b8%b1%e0%b8%9a-%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%87%e0%b8%94%e0%b8%b5/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%95%e0%b8%a3%e0%b8%a7%e0%b8%88%e0%b8%aa%e0%b8%a0%e0%b8%b2%e0%b8%9e%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%97%e0%b8%b3%e0%b9%84%e0%b8%a1/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%9b%e0%b9%89%e0%b8%b2%e0%b8%a2%e0%b8%88%e0%b8%a3%e0%b8%b2%e0%b8%88%e0%b8%a3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%a3%e0%b8%96%e0%b8%9a%e0%b8%b4%e0%b8%99%e0%b9%84%e0%b8%94%e0%b9%89-roadster-%e0%b8%82%e0%b8%b2%e0%b8%a2-2017/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b1%e0%b8%a2%e0%b8%a3%e0%b8%b8%e0%b9%88%e0%b8%99-%e0%b8%97%e0%b8%b3%e0%b8%9e%e0%b8%a5%e0%b8%b2%e0%b8%94-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%9b%e0%b9%89%e0%b8%ad%e0%b8%87%e0%b8%81%e0%b8%b1%e0%b8%99-%e0%b9%82%e0%b8%94%e0%b8%99%e0%b8%82%e0%b9%82%e0%b8%a1%e0%b8%a2%e0%b8%a3%e0%b8%96/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%88%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%a2%e0%b8%b2%e0%b8%99-%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%9b%e0%b8%b1%e0%b9%88%e0%b8%99%e0%b8%88%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%a2%e0%b8%b2%e0%b8%99-%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a3%e0%b8%96%e0%b8%aa%e0%b8%b8%e0%b8%94%e0%b9%80%e0%b8%88%e0%b9%8b%e0%b8%87-%e0%b9%83%e0%b8%99%e0%b8%a0%e0%b8%b2%e0%b8%9e%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b8%a3%e0%b9%8c/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b9%88%e0%b8%ad%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96-%e0%b8%9a%e0%b8%a3%e0%b8%b4%e0%b8%a9%e0%b8%b1%e0%b8%97%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%a1/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad-%e0%b8%a3%e0%b8%96%e0%b8%84%e0%b8%b1%e0%b8%99%e0%b9%81%e0%b8%a3%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a7%e0%b8%b1%e0%b8%94-%e0%b9%84%e0%b8%9b%e0%b9%80%e0%b8%a7%e0%b8%b5%e0%b8%a2%e0%b8%99%e0%b9%80%e0%b8%97%e0%b8%b5%e0%b8%a2%e0%b8%99-%e0%b8%a3%e0%b8%96%e0%b9%84%e0%b8%9f%e0%b8%9f%e0%b9%89%e0%b8%b2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5-%e0%b9%80%e0%b8%81%e0%b9%87%e0%b8%9a%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%97%e0%b8%a3%e0%b8%b4%e0%b8%9b%e0%b9%83%e0%b8%99%e0%b8%9d%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b9%89%e0%b8%b2%e0%b8%87%e0%b8%a3%e0%b8%96-%e0%b8%96%e0%b8%b9%e0%b8%81%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5/?PurgeAll=1",
//                "/insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a0%e0%b8%b1%e0%b8%a2-%e0%b8%84%e0%b8%b7%e0%b8%ad%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%a1%e0%b8%b5-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b8%a3%e0%b8%96%e0%b8%8a%e0%b8%99/?PurgeAll=1",
//                "/insurance/articles/%e0%b9%82%e0%b8%a5%e0%b9%88%e0%b8%87%e0%b9%83%e0%b8%88-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/4-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%97%e0%b8%b3%e0%b8%82%e0%b8%99%e0%b8%a1%e0%b9%80%e0%b8%82%e0%b9%88%e0%b8%87%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%a2%e0%b8%b8%e0%b8%81%e0%b8%95%e0%b9%8c/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%ab%e0%b8%a5%e0%b8%a7%e0%b8%87-%e0%b8%a3%e0%b8%b0%e0%b8%a7%e0%b8%b1%e0%b8%87/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%81%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b9%80%e0%b8%94%e0%b8%b4%e0%b8%99%e0%b8%97%e0%b8%b2%e0%b8%87-%e0%b9%80%e0%b8%8a%e0%b9%87%e0%b8%84/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%95%e0%b8%a3%e0%b8%b8%e0%b8%a9%e0%b8%88%e0%b8%b5%e0%b8%99-2558-%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9b%e0%b8%a5%e0%b8%ad%e0%b8%94%e0%b8%a0%e0%b8%b1%e0%b8%a2/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%95%e0%b8%a3%e0%b8%b8%e0%b8%a9%e0%b8%88%e0%b8%b5%e0%b8%99%e0%b8%99%e0%b8%b5%e0%b9%89-%e0%b8%81%e0%b8%a3%e0%b8%b8%e0%b8%87%e0%b9%80%e0%b8%97%e0%b8%9e-%e0%b9%84%e0%b8%9b%e0%b9%84%e0%b8%ab%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%b4%e0%b8%99%e0%b9%82%e0%b8%9f%e0%b8%81%e0%b8%a3%e0%b8%b2%e0%b8%9f%e0%b8%b4%e0%b8%81-%e0%b8%95%e0%b8%a3%e0%b8%b8%e0%b8%a9%e0%b8%88%e0%b8%b5%e0%b8%99-2558/?PurgeAll=1",
//                "/car-insurance/articles/5-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b8%99%e0%b9%89%e0%b8%b3%e0%b8%a1%e0%b8%b1%e0%b8%99-%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%b5%e0%b8%a3%e0%b8%b0%e0%b8%a1%e0%b8%b4%e0%b8%94%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-4-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%9b%e0%b8%b5%e0%b8%a3%e0%b8%b0%e0%b8%a1%e0%b8%b4%e0%b8%94%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-4-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99/?PurgeAll=1",
//                "/insurance/articles/md-shares-car-incident-exp/?PurgeAll=1",
//                "/financial-tips/articles/infographic-cost-of-living-in-asia/?PurgeAll=1",
//                "/financial-tips/articles/financial-traps-to-look-out/?PurgeAll=1",
//                "/car-insurance/articles/%E0%B9%80%E0%B8%9B%E0%B8%A3%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B9%80%E0%B8%97%E0%B8%B5%E0%B8%A2%E0%B8%9A%E0%B8%9B%E0%B8%A3%E0%B8%B0%E0%B8%81%E0%B8%B1%E0%B8%99%E0%B8%A3%E0%B8%96?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%8b%e0%b8%b7%e0%b9%89%e0%b8%ad%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b9%80%e0%b8%82%e0%b9%89%e0%b8%b2%e0%b8%9a%e0%b9%89%e0%b8%b2%e0%b8%99-%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94/?PurgeAll=1",
//                "/car-insurance/articles/7-%e0%b8%a7%e0%b8%b4%e0%b8%98%e0%b8%b5%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%ab%e0%b8%a2%e0%b8%b1%e0%b8%94%e0%b9%80%e0%b8%9a%e0%b8%b5%e0%b9%89%e0%b8%a2%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%82%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%96%e0%b8%9e%e0%b8%b2%e0%b8%a5%e0%b8%b9%e0%b8%81%e0%b9%84%e0%b8%9b%e0%b8%87%e0%b8%b2%e0%b8%99%e0%b8%a7%e0%b8%b1%e0%b8%99%e0%b9%80%e0%b8%94%e0%b9%87%e0%b8%81/?PurgeAll=1",
//                "/lifestyle/articles/10-%e0%b8%97%e0%b9%88%e0%b8%b2%e0%b8%ad%e0%b8%ad%e0%b8%81%e0%b8%81%e0%b8%b3%e0%b8%a5%e0%b8%b1%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a2%e0%b8%87%e0%b9%88%e0%b8%b2%e0%b8%a2%e0%b9%86/?PurgeAll=1",
//                "/lifestyle/articles/9-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99-%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b8%b8%e0%b8%82%e0%b8%a0%e0%b8%b2%e0%b8%9e/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b8%84%e0%b8%a7%e0%b8%b2%e0%b8%a1%e0%b8%9c%e0%b8%b4%e0%b8%94%e0%b8%9e%e0%b8%a5%e0%b8%b2%e0%b8%94%e0%b8%97%e0%b8%b2%e0%b8%87%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/news-current-events/articles/2557-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%a5%e0%b8%94-%e0%b8%ab%e0%b9%89%e0%b8%b2%e0%b8%a1%e0%b8%9e%e0%b8%a5%e0%b8%b2%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%aa%e0%b8%95%e0%b9%8c%e0%b8%a1%e0%b8%b2%e0%b8%aa/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%b5-2014/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%94-%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/9-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99-%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b8%b8%e0%b8%82%e0%b8%a0%e0%b8%b2%e0%b8%9e/?PurgeAll=1",
//                "/lifestyle/articles/9-%e0%b8%82%e0%b8%b1%e0%b9%89%e0%b8%99%e0%b8%95%e0%b8%ad%e0%b8%99-%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%aa%e0%b8%b8%e0%b8%82%e0%b8%a0%e0%b8%b2%e0%b8%9e/?PurgeAll=1",
//                "/news-current-events/articles/2557-%e0%b9%80%e0%b8%81%e0%b8%b4%e0%b8%94%e0%b8%ad%e0%b8%b0%e0%b9%84%e0%b8%a3/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%aa%e0%b9%88%e0%b8%a7%e0%b8%99%e0%b8%a5%e0%b8%94-%e0%b8%ab%e0%b9%89%e0%b8%b2%e0%b8%a1%e0%b8%9e%e0%b8%a5%e0%b8%b2%e0%b8%94/?PurgeAll=1",
//                "/financial-tips/articles/%e0%b9%80%e0%b8%84%e0%b8%a5%e0%b9%87%e0%b8%94%e0%b8%a5%e0%b8%b1%e0%b8%9a-%e0%b8%84%e0%b8%a3%e0%b8%b4%e0%b8%aa%e0%b8%95%e0%b9%8c%e0%b8%a1%e0%b8%b2%e0%b8%aa/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b8%81%e0%b8%b2%e0%b8%a3%e0%b9%83%e0%b8%8a%e0%b9%89%e0%b9%80%e0%b8%87%e0%b8%b4%e0%b8%99-%e0%b8%9b%e0%b8%b5-2014/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%a5%e0%b8%94-%e0%b8%a3%e0%b9%89%e0%b8%b2%e0%b8%99%e0%b8%ad%e0%b8%b2%e0%b8%ab%e0%b8%b2%e0%b8%a3/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%ad%e0%b8%a2%e0%b8%b2%e0%b8%81-%e0%b8%aa%e0%b8%b0%e0%b8%aa%e0%b8%a1%e0%b9%84%e0%b8%a1%e0%b8%a5%e0%b9%8c-%e0%b9%80%e0%b8%a2%e0%b8%ad%e0%b8%b0%e0%b9%86/?PurgeAll=1",
//                "/car-insurance/articles/%e0%b8%9b%e0%b8%a3%e0%b8%b0%e0%b8%81%e0%b8%b1%e0%b8%99%e0%b8%a3%e0%b8%96%e0%b8%a2%e0%b8%99%e0%b8%95%e0%b9%8c-%e0%b9%84%e0%b8%a1%e0%b9%88%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%84%e0%b8%a3%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/12-%e0%b8%97%e0%b8%b5%e0%b9%88%e0%b8%9e%e0%b8%b1%e0%b8%81%e0%b8%a3%e0%b8%b1%e0%b8%9a%e0%b8%a3%e0%b8%ad%e0%b8%87-%e0%b8%aa%e0%b8%99%e0%b8%b2%e0%b8%a1%e0%b8%9a%e0%b8%b4%e0%b8%99/?PurgeAll=1",
//                "/uncategorised/articles/%e0%b9%83%e0%b8%8a%e0%b9%89-%e0%b9%81%e0%b8%ad%e0%b8%a3%e0%b9%8c%e0%b9%84%e0%b8%a1%e0%b8%a5%e0%b9%8c-%e0%b9%83%e0%b8%ab%e0%b9%89%e0%b8%84%e0%b8%b8%e0%b9%89%e0%b8%a1%e0%b8%ad%e0%b8%a2%e0%b9%88/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%97%e0%b8%b4%e0%b8%9b%e0%b8%aa%e0%b9%8c-%e0%b8%a1%e0%b8%b7%e0%b8%ad%e0%b8%96%e0%b8%b7%e0%b8%ad/?PurgeAll=1",
//                "/lifestyle/articles/mobile-payment/?PurgeAll=1",
//                "/news-current-events/articles/%e0%b8%82%e0%b8%ad%e0%b8%87%e0%b8%82%e0%b8%a7%e0%b8%b1%e0%b8%8d-%e0%b9%80%e0%b8%9e%e0%b8%b7%e0%b9%88%e0%b8%ad%e0%b8%99%e0%b8%a3%e0%b9%88%e0%b8%a7%e0%b8%a1%e0%b8%87%e0%b8%b2%e0%b8%99/?PurgeAll=1",
//                "/lifestyle/articles/%e0%b8%8a%e0%b9%89%e0%b8%ad%e0%b8%9b%e0%b8%ad%e0%b8%ad%e0%b8%99%e0%b9%84%e0%b8%a5%e0%b8%99%e0%b9%8c-2014/?PurgeAll=1",
//
//        };
//
//        for (String s: urlBlog) {
////            initDriver();
//            seleniumUtil.removeCache();
//            navigateInto(getBaseUrl() + s);
//            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//div[@class='blogcontent']//a"));
//            List<String> listContentLink = new ArrayList<String>();
//            if(elementBlogLink.size() > 0){
//                for (WebElement we: elementBlogLink){
//                    String linkContent = we.getAttribute("href");
//                    if (checkLastString(linkContent).equals("http:")) {
//                        log.info("list issue Content : " + linkContent);
//                        listContentLink.add(linkContent);
//                    }
//                }
//            }
//            if (listContentLink.size() > 0){
//                log.info("list issue Content Articles HTTPs: " + getDriver().getCurrentUrl());
//                urlHTTPs.add(getDriver().getCurrentUrl());
//            }
////            destroyDriver(true);
//        }
//        log.info("Total correct URL Content Articles: " + urlBlog.length);
//        log.info("Total issue Content Articles HTTPs: " + urlHTTPs.size());
//    }

    @When("user redirect to articles Page")
    public void userRedirectToArticlesPage() throws PendingException {
    }

    @Given("Open Article single page url {string}")
    public void openArticleSinglePageUrl$Link_url_article(String url) throws PendingException {
        navigateInto(getBaseUrl()+ url);
    }

    @When("clear cache browser")
    public void clearCacheBrowser() throws PendingException {
        getDriver().manage().deleteAllCookies();
        getDriver().navigate().refresh();
    }

    @When("user Filter url from Content")
    public void userFilterUrlFromContent() throws PendingException {

    }

//    @Then("Verify trailing slash url")
//    public void verifyTrailingSlashUrl() throws PendingException {
//        List<String> urlNonSlash = new ArrayList<String>();
//        String[] urlNonBlog = {
//                "/",
//                "/car-insurance/",
//                "/car-insurance/new-quote/",
//                "/car-insurance/results/",
//                "/car-insurance/partners/msig-thai/",
//                "/car-insurance/application-success/",
//
//                "/credit-card/",
//                "/credit-card/all/",
//                "/credit-card/airmiles/",
//                "/credit-card/cashcard/",
//                "/credit-card/rewards/",
//                "/credit-card/no-annual-fee/",
//                "/credit-card/partners/citibank/",
//                "/credit-card/partners/kbank/",
//                "/credit-card/product/citibank/citi-cash-back?version=augmented/",
//                "/credit-card/product/citibank/citi-prestige?version=standalone/",
//                "/credit-card/application-success/",
//
//                "/personal-loan/",
//                "/personal-loan/car4cash/",
//                "/personal-loan/car4cash/#carforcash/",
//                "/personal-loan/car4cash/application-success/",
//                "/personal-loan/results/",
//                "/personal-loan/loan-details/",
//                "/personal-loan/partners/citibank/",
//                "/personal-loan/application-success/",
//
//                "/about-us/",
//
//                "/promotion/car-insurance/",
//                "/promotion/credit-card/",
//                "/promotion/personal-loan/",
//
//                "/terms-and-conditions/",
//                "/privacy-policy/"
//        };
//
//        List<String> listContentLink2 = new ArrayList<String>();
//
//        for (String s: urlNonBlog) {
//            navigateInto(getBaseUrl() + s);
//            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//body[1]//a"));
//            List<String> listContentLink = new ArrayList<String>();
//            if(elementBlogLink.size() > 0){
//                for (WebElement we: elementBlogLink){
//                    String linkContent = we.getAttribute("href");
//                    if (!frontBack(linkContent).equals("/") &&
//                            frontBack(linkContent) != null &&
//                            frontBack(linkContent) != "" &&
//                            !we.getAttribute("href").contains("#") &&
//                            !we.getAttribute("href").contains("tel:") &&
//                            !we.getAttribute("href").contains("bit.ly") &&
//                            !we.getAttribute("href").contains("@") &&
//                            !we.getAttribute("href").contains("doubleclick") &&
//                            !we.getAttribute("href").contains("www.citibank.co.th") &&
//                            !we.getAttribute("href").contains("www.kbjcapital.co.th") &&
//                            !we.getAttribute("href").contains("javascript")) {
//                        log.info("issue Content : " + we.getAttribute("outerHTML"));
//                        listContentLink.add(linkContent);
//                        listContentLink2.add(linkContent);
//                    }
//                }
//            }
//            if (listContentLink.size() > 0){
//                log.info("page url: " + getDriver().getCurrentUrl());
//                log.info("\n");
//                urlNonSlash.add(getDriver().getCurrentUrl());
//            }
//        }
//        log.info("total correct URL : " + urlNonBlog.length);
//        log.info("total issue Content: " + listContentLink2.size());
//    }


//    @Then("Verify trailing slash url")
//    public void verifyTrailingSlashUrl() throws PendingException {
//        List<String> urlNonSlash = new ArrayList<String>();
//        String[] urlNonBlog = {
//                "/credit-card/product/kbank/kbank-xpress-cash?version=standalone/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-line-point?version=standalone/",
//                "/credit-card/product/kbank/jcb-kbank?version=standalone/",
//                "/credit-card/product/kbank/jcb-kbank-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink?version=standalone/",
//                "/credit-card/product/kbank/kbank-thammasat-classic?version=standalone/",
//                "/credit-card/product/kbank/kbank-thammasat-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-thammasat-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-amway-classic?version=standalone/",
//                "/credit-card/product/kbank/kbank-amway-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-amway-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-cga-sft-classic?version=standalone/",
//                "/credit-card/product/kbank/kbank-cga-sft-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-cga-sft-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-thai-chamber-of-commerce?version=standalone/",
//                "/credit-card/product/kbank/kbank-bdms-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-bdms-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-king-power-platinum?version=standalone/",
//                "/credit-card/product/kbank/k-home-smiles-club-gold?version=standalone/",
//                "/credit-card/product/kbank/k-home-smiles-club-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-unionpay-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-unionpay-classic?version=standalone/",
//                "/credit-card/product/kbank/kbank-unionpay-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-k-wave-visa?version=standalone/",
//                "/credit-card/product/kbank/kbank-%20the-passion-visa-signature?version=standalone/",
//                "/credit-card/product/kbank/kbank-mastercard-titanium?version=standalone/",
//                "/credit-card/product/kbank/kbank-mastercard-classic?version=standalone/",
//                "/credit-card/product/kbank/kbank-visa-classic?version=standalone/",
//                "/credit-card/product/kbank/jcb-kbank-platinum?version=standalone/",
//                "/credit-card/product/kbank/onesiam-kbank-visa-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-mastercard-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-visa-platinum?version=standalone/",
//                "/credit-card/product/kbank/kbank-ppt-bluecard?version=standalone/",
//                "/credit-card/product/kbank/kbank-shopee?version=standalone/",
//                "/credit-card/product/kbank/kbank-mastercard-gold?version=standalone/",
//                "/credit-card/product/kbank/kbank-visa-gold?version=standalone/",
//
//                "/credit-card/product/citibank/citi-premier?version=standalone/",
//                "/credit-card/product/citibank/citi-cash-back?version=standalone/",
//                "/credit-card/product/citibank/citi-reward?version=standalone/",
//                "/credit-card/product/citibank/citi-prestige?version=standalone/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-preferred?version=standalone/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-select?version=standalone/",
//                "/credit-card/product/citibank/citi-lazada?version=standalone/",
//                "/credit-card/product/citibank/citi-grab?version=standalone/",
//                "/credit-card/product/citibank/citi-makro?version=standalone/",
//                "/credit-card/product/citibank/citi-mercedes-benz?version=standalone/",
//                "/credit-card/product/citibank/citi-ready-credit?version=standalone/",
//
//                "/credit-card/product/aeon/aeon-classic-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-gold-jcb?version=standalone/",
//                "/credit-card/product/aeon/aeon-gold-mastercard?version=standalone/",
//                "/credit-card/product/aeon/aeon-gold-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-jcb-platinum?version=standalone/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-visa-platinum?version=standalone/",
//                "/credit-card/product/aeon/aeon-royal-orchid-world-mastercard?version=standalone/",
//                "/credit-card/product/aeon/aeon-big-c-world-mastercard?version=standalone/",
//                "/credit-card/product/aeon/aeon-union-pay-platinum?version=standalone/",
//                "/credit-card/product/aeon/aeon-digital-your-cash-a?version=standalone/",
//                "/credit-card/product/aeon/aeon-j-premier-platinum?version=standalone/",
//                "/credit-card/product/aeon/aeon-big-c-exclusive?version=standalone/",
//                "/credit-card/product/aeon/aeon-club-thailand-jcb?version=standalone/",
//                "/credit-card/product/aeon/aeon-club-thailand-mastercard?version=standalone/",
//                "/credit-card/product/aeon/aeon-club-thailand-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-b-quik-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-m-gen-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-big-c-platinum-visa?version=standalone/",
//                "/credit-card/product/aeon/aeon-visa-olympic?version=standalone/",
//                "/credit-card/product/aeon/aeon-classic-jcb?version=standalone/",
//                "/credit-card/product/aeon/aeon-classic-mastercard?version=standalone/",
//
//                "/credit-card/product/kkp/kkp-cash-card?version=standalone/",
//
//                "/credit-card/product/ttb/ttb-royal-top-brass?version=standalone/",
//                "/credit-card/product/ttb/ttb-so-smart?version=standalone/",
//                "/credit-card/product/ttb/ttb-so-chill?version=standalone/",
//                "/credit-card/product/ttb/ttb-so-fast?version=standalone/",
//                "/credit-card/product/ttb/ttb-absolute?version=standalone/",
//                "/credit-card/product/ttb/ttb-flash?version=standalone/",
//
//                "/credit-card/product/ktc/ktc-bangchak-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/citi-cashback-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-jcb-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-world-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-jcb-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-cashback-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-toyota-sasa-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-red-cross-nation-blood-centre-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-taweekit-supercenter-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-taweekit-complex-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-subaru-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-ssc-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-snp-2000-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-snp-2000-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-senior-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-senior-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-rev-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-rev-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-mini-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-klang-plaza-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-i-am-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-fico-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-fairy-plaza-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-dhipaya-insurance-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-unionpay-diamond?version=standalone/",
//                "/credit-card/product/ktc/ktc-unionpay-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-big-camera-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-big-camera-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-gmm-grammy-visa?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangchak-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-visa-signature?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-jcb-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-world-rewards-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-world-rewards-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-signature?version=standalone/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-visa-signature?version=standalone/",
//                "/credit-card/product/ktc/ktc-best-western-platinum-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-visa-platinum?version=standalone/",
//                "/credit-card/product/ktc/ktc-visa-signature?version=standalone/",
//                "/credit-card/product/ktc/ktc-x-visa-signature?version=standalone/",
//                "/credit-card/product/ktc/ktc-world-rewards-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-x-world-rewards-mastercard?version=standalone/",
//                "/credit-card/product/ktc/ktc-proud?version=standalone/",
//
//                "/credit-card/product/uob/uob-yolo-platinum?version=standalone/",
//                "/credit-card/product/uob/uob-cash-plus?version=standalone/",
//                "/credit-card/product/uob/uob-ladys?version=standalone/",
//                "/credit-card/product/uob/uob-ladys-solitaire?version=standalone/",
//                "/credit-card/product/uob/uob-preferred-platinum?version=standalone/",
//                "/credit-card/product/uob/uob-privi-miles-card?version=standalone/",
//
//                "/credit-card/product/scb/scb-jcb-platinum?version=standalone/",
//                "/credit-card/product/scb/scb-up2me?version=standalone/",
//                "/credit-card/product/scb/scb-my-travel?version=standalone/",
//                "/credit-card/product/scb/scb-family-plus?version=standalone/",
//                "/credit-card/product/scb/scb-ultra-platinum-visa?version=standalone/",
//                "/credit-card/product/scb/scb-beyond-platinum-mastercard?version=standalone/",
//                "/credit-card/product/bay/krungsri-exclusive-signature?version=standalone/",
//                "/credit-card/product/bay/krungsri-aia-visa?version=standalone/",
//                "/credit-card/product/bay/krungsri-aia-visa-platinum?version=standalone/",
//                "/credit-card/product/bay/krungsri-manchester-united-visa-platinum?version=standalone/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-jcb?version=standalone/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-visa?version=standalone/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-finest?version=standalone/",
//                "/credit-card/product/bay/krungsri-homepro-visa-platinum?version=standalone/",
//                "/credit-card/product/bay/krungsri-lady-titanium?version=standalone/",
//                "/credit-card/product/bay/krungsri-mastercard?version=standalone/",
//                "/credit-card/product/bay/krungsri-visa?version=standalone/",
//                "/credit-card/product/bay/krungsri-platinum-mastercard?version=standalone/",
//                "/credit-card/product/bay/krungsri-platinum?version=standalone/",
//                "/credit-card/product/bay/krungsri-jcb-platinum?version=standalone/",
//                "/credit-card/product/bay/krungsri-signature?version=standalone/",
//
//                "/credit-card/product/kbank/kbank-xpress-cash?version=augmented/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-line-point?version=augmented/",
//                "/credit-card/product/kbank/jcb-kbank?version=augmented/",
//                "/credit-card/product/kbank/jcb-kbank-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink?version=augmented/",
//                "/credit-card/product/kbank/kbank-thammasat-classic?version=augmented/",
//                "/credit-card/product/kbank/kbank-thammasat-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-thammasat-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-amway-classic?version=augmented/",
//                "/credit-card/product/kbank/kbank-amway-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-amway-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-cga-sft-classic?version=augmented/",
//                "/credit-card/product/kbank/kbank-cga-sft-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-cga-sft-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-thai-chamber-of-commerce?version=augmented/",
//                "/credit-card/product/kbank/kbank-bdms-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-bdms-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-king-power-platinum?version=augmented/",
//                "/credit-card/product/kbank/k-home-smiles-club-gold?version=augmented/",
//                "/credit-card/product/kbank/k-home-smiles-club-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-unionpay-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-unionpay-classic?version=augmented/",
//                "/credit-card/product/kbank/kbank-unionpay-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-k-wave-visa?version=augmented/",
//                "/credit-card/product/kbank/kbank-%20the-passion-visa-signature?version=augmented/",
//                "/credit-card/product/kbank/kbank-mastercard-titanium?version=augmented/",
//                "/credit-card/product/kbank/kbank-mastercard-classic?version=augmented/",
//                "/credit-card/product/kbank/kbank-visa-classic?version=augmented/",
//                "/credit-card/product/kbank/jcb-kbank-platinum?version=augmented/",
//                "/credit-card/product/kbank/onesiam-kbank-visa-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-mastercard-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-visa-platinum?version=augmented/",
//                "/credit-card/product/kbank/kbank-ppt-bluecard?version=augmented/",
//                "/credit-card/product/kbank/kbank-shopee?version=augmented/",
//                "/credit-card/product/kbank/kbank-mastercard-gold?version=augmented/",
//                "/credit-card/product/kbank/kbank-visa-gold?version=augmented/",
//
//                "/credit-card/product/citibank/citi-premier?version=augmented/",
//                "/credit-card/product/citibank/citi-cash-back?version=augmented/",
//                "/credit-card/product/citibank/citi-reward?version=augmented/",
//                "/credit-card/product/citibank/citi-prestige?version=augmented/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-preferred?version=augmented/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-select?version=augmented/",
//                "/credit-card/product/citibank/citi-lazada?version=augmented/",
//                "/credit-card/product/citibank/citi-grab?version=augmented/",
//                "/credit-card/product/citibank/citi-makro?version=augmented/",
//                "/credit-card/product/citibank/citi-mercedes-benz?version=augmented/",
//                "/credit-card/product/citibank/citi-ready-credit?version=augmented/",
//
//                "/credit-card/product/aeon/aeon-classic-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-gold-jcb?version=augmented/",
//                "/credit-card/product/aeon/aeon-gold-mastercard?version=augmented/",
//                "/credit-card/product/aeon/aeon-gold-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-jcb-platinum?version=augmented/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-visa-platinum?version=augmented/",
//                "/credit-card/product/aeon/aeon-royal-orchid-world-mastercard?version=augmented/",
//                "/credit-card/product/aeon/aeon-big-c-world-mastercard?version=augmented/",
//                "/credit-card/product/aeon/aeon-union-pay-platinum?version=augmented/",
//                "/credit-card/product/aeon/aeon-digital-your-cash-a?version=augmented/",
//                "/credit-card/product/aeon/aeon-j-premier-platinum?version=augmented/",
//                "/credit-card/product/aeon/aeon-big-c-exclusive?version=augmented/",
//                "/credit-card/product/aeon/aeon-club-thailand-jcb?version=augmented/",
//                "/credit-card/product/aeon/aeon-club-thailand-mastercard?version=augmented/",
//                "/credit-card/product/aeon/aeon-club-thailand-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-b-quik-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-m-gen-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-big-c-platinum-visa?version=augmented/",
//                "/credit-card/product/aeon/aeon-visa-olympic?version=augmented/",
//                "/credit-card/product/aeon/aeon-classic-jcb?version=augmented/",
//                "/credit-card/product/aeon/aeon-classic-mastercard?version=augmented/",
//
//                "/credit-card/product/kkp/kkp-cash-card?version=augmented/",
//
//                "/credit-card/product/ttb/ttb-royal-top-brass?version=augmented/",
//                "/credit-card/product/ttb/ttb-so-smart?version=augmented/",
//                "/credit-card/product/ttb/ttb-so-chill?version=augmented/",
//                "/credit-card/product/ttb/ttb-so-fast?version=augmented/",
//                "/credit-card/product/ttb/ttb-absolute?version=augmented/",
//                "/credit-card/product/ttb/ttb-flash?version=augmented/",
//
//                "/credit-card/product/ktc/ktc-bangchak-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/citi-cashback-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-jcb-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-world-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-jcb-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-cashback-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-toyota-sasa-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-red-cross-nation-blood-centre-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-taweekit-supercenter-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-taweekit-complex-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-subaru-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-ssc-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-snp-2000-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-snp-2000-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-senior-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-senior-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-rev-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-rev-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-mini-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-klang-plaza-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-i-am-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-fico-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-fairy-plaza-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-dhipaya-insurance-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-unionpay-diamond?version=augmented/",
//                "/credit-card/product/ktc/ktc-unionpay-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-big-camera-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-big-camera-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-gmm-grammy-visa?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangchak-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-visa-signature?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-jcb-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-world-rewards-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-world-rewards-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-signature?version=augmented/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-visa-signature?version=augmented/",
//                "/credit-card/product/ktc/ktc-best-western-platinum-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-visa-platinum?version=augmented/",
//                "/credit-card/product/ktc/ktc-visa-signature?version=augmented/",
//                "/credit-card/product/ktc/ktc-x-visa-signature?version=augmented/",
//                "/credit-card/product/ktc/ktc-world-rewards-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-x-world-rewards-mastercard?version=augmented/",
//                "/credit-card/product/ktc/ktc-proud?version=augmented/",
//
//                "/credit-card/product/uob/uob-yolo-platinum?version=augmented/",
//                "/credit-card/product/uob/uob-cash-plus?version=augmented/",
//                "/credit-card/product/uob/uob-ladys?version=augmented/",
//                "/credit-card/product/uob/uob-ladys-solitaire?version=augmented/",
//                "/credit-card/product/uob/uob-preferred-platinum?version=augmented/",
//                "/credit-card/product/uob/uob-privi-miles-card?version=augmented/",
//
//                "/credit-card/product/scb/scb-jcb-platinum?version=augmented/",
//                "/credit-card/product/scb/scb-up2me?version=augmented/",
//                "/credit-card/product/scb/scb-my-travel?version=augmented/",
//                "/credit-card/product/scb/scb-family-plus?version=augmented/",
//                "/credit-card/product/scb/scb-ultra-platinum-visa?version=augmented/",
//                "/credit-card/product/scb/scb-beyond-platinum-mastercard?version=augmented/",
//                "/credit-card/product/bay/krungsri-exclusive-signature?version=augmented/",
//                "/credit-card/product/bay/krungsri-aia-visa?version=augmented/",
//                "/credit-card/product/bay/krungsri-aia-visa-platinum?version=augmented/",
//                "/credit-card/product/bay/krungsri-manchester-united-visa-platinum?version=augmented/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-jcb?version=augmented/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-visa?version=augmented/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-finest?version=augmented/",
//                "/credit-card/product/bay/krungsri-homepro-visa-platinum?version=augmented/",
//                "/credit-card/product/bay/krungsri-lady-titanium?version=augmented/",
//                "/credit-card/product/bay/krungsri-mastercard?version=augmented/",
//                "/credit-card/product/bay/krungsri-visa?version=augmented/",
//                "/credit-card/product/bay/krungsri-platinum-mastercard?version=augmented/",
//                "/credit-card/product/bay/krungsri-platinum?version=augmented/",
//                "/credit-card/product/bay/krungsri-jcb-platinum?version=augmented/",
//                "/credit-card/product/bay/krungsri-signature?version=augmented/",
//
//                "/credit-card/product/kbank/kbank-xpress-cash/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink-gold/",
//                "/credit-card/product/kbank/kbank-line-point/",
//                "/credit-card/product/kbank/jcb-kbank/",
//                "/credit-card/product/kbank/jcb-kbank-gold/",
//                "/credit-card/product/kbank/kbank-muang-thai-smile-pink/",
//                "/credit-card/product/kbank/kbank-thammasat-classic/",
//                "/credit-card/product/kbank/kbank-thammasat-gold/",
//                "/credit-card/product/kbank/kbank-thammasat-platinum/",
//                "/credit-card/product/kbank/kbank-amway-classic/",
//                "/credit-card/product/kbank/kbank-amway-gold/",
//                "/credit-card/product/kbank/kbank-amway-platinum/",
//                "/credit-card/product/kbank/kbank-cga-sft-classic/",
//                "/credit-card/product/kbank/kbank-cga-sft-gold/",
//                "/credit-card/product/kbank/kbank-cga-sft-platinum/",
//                "/credit-card/product/kbank/kbank-thai-chamber-of-commerce/",
//                "/credit-card/product/kbank/kbank-bdms-platinum/",
//                "/credit-card/product/kbank/kbank-bdms-gold/",
//                "/credit-card/product/kbank/kbank-king-power-platinum/",
//                "/credit-card/product/kbank/k-home-smiles-club-gold/",
//                "/credit-card/product/kbank/k-home-smiles-club-platinum/",
//                "/credit-card/product/kbank/kbank-unionpay-gold/",
//                "/credit-card/product/kbank/kbank-unionpay-classic/",
//                "/credit-card/product/kbank/kbank-unionpay-platinum/",
//                "/credit-card/product/kbank/kbank-k-wave-visa/",
//                "/credit-card/product/kbank/kbank-%20the-passion-visa-signature/",
//                "/credit-card/product/kbank/kbank-mastercard-titanium/",
//                "/credit-card/product/kbank/kbank-mastercard-classic/",
//                "/credit-card/product/kbank/kbank-visa-classic/",
//                "/credit-card/product/kbank/jcb-kbank-platinum/",
//                "/credit-card/product/kbank/onesiam-kbank-visa-platinum/",
//                "/credit-card/product/kbank/kbank-mastercard-platinum/",
//                "/credit-card/product/kbank/kbank-visa-platinum/",
//                "/credit-card/product/kbank/kbank-ppt-bluecard/",
//                "/credit-card/product/kbank/kbank-shopee/",
//                "/credit-card/product/kbank/kbank-mastercard-gold/",
//                "/credit-card/product/kbank/kbank-visa-gold/",
//
//
//                "/credit-card/product/citibank/citi-premier/",
//                "/credit-card/product/citibank/citi-cash-back/",
//                "/credit-card/product/citibank/citi-reward/",
//                "/credit-card/product/citibank/citi-prestige/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-preferred/",
//                "/credit-card/product/citibank/citi-royal-orchid-plus-select/",
//                "/credit-card/product/citibank/citi-lazada/",
//                "/credit-card/product/citibank/citi-grab/",
//                "/credit-card/product/citibank/citi-makro/",
//                "/credit-card/product/citibank/citi-mercedes-benz/",
//                "/credit-card/product/citibank/citi-ready-credit/",
//
//                "/credit-card/product/aeon/aeon-classic-visa/",
//                "/credit-card/product/aeon/aeon-gold-jcb/",
//                "/credit-card/product/aeon/aeon-gold-mastercard/",
//                "/credit-card/product/aeon/aeon-gold-visa/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-jcb-platinum/",
//                "/credit-card/product/aeon/aeon-royal-orchid-plus-visa-platinum/",
//                "/credit-card/product/aeon/aeon-royal-orchid-world-mastercard/",
//                "/credit-card/product/aeon/aeon-big-c-world-mastercard/",
//                "/credit-card/product/aeon/aeon-union-pay-platinum/",
//                "/credit-card/product/aeon/aeon-digital-your-cash-a/",
//                "/credit-card/product/aeon/aeon-j-premier-platinum/",
//                "/credit-card/product/aeon/aeon-big-c-exclusive/",
//                "/credit-card/product/aeon/aeon-club-thailand-jcb/",
//                "/credit-card/product/aeon/aeon-club-thailand-mastercard/",
//                "/credit-card/product/aeon/aeon-club-thailand-visa/",
//                "/credit-card/product/aeon/aeon-b-quik-visa/",
//                "/credit-card/product/aeon/aeon-m-gen-visa/",
//                "/credit-card/product/aeon/aeon-big-c-platinum-visa/",
//                "/credit-card/product/aeon/aeon-visa-olympic/",
//                "/credit-card/product/aeon/aeon-classic-jcb/",
//                "/credit-card/product/aeon/aeon-classic-mastercard/",
//
//                "/credit-card/product/kkp/kkp-cash-card/",
//
//                "/credit-card/product/ttb/ttb-royal-top-brass/",
//                "/credit-card/product/ttb/ttb-so-smart/",
//                "/credit-card/product/ttb/ttb-so-chill/",
//                "/credit-card/product/ttb/ttb-so-fast/",
//                "/credit-card/product/ttb/ttb-absolute/",
//                "/credit-card/product/ttb/ttb-flash/",
//
//                "/credit-card/product/ktc/ktc-bangchak-visa-platinum/",
//                "/credit-card/product/ktc/citi-cashback-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-jcb-platinum/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-world-mastercard/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-visa-platinum/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-jcb-platinum/",
//                "/credit-card/product/ktc/ktc-cashback-visa-platinum/",
//                "/credit-card/product/ktc/ktc-toyota-sasa-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-thonburi-auto-visa-platinum/",
//                "/credit-card/product/ktc/ktc-red-cross-nation-blood-centre-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-taweekit-supercenter-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-taweekit-complex-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-subaru-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-ssc-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-snp-2000-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-snp-2000-visa-platinum/",
//                "/credit-card/product/ktc/ktc-senior-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-senior-visa-platinum/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-samitivej-hospital-visa-platinum/",
//                "/credit-card/product/ktc/ktc-royal-orchid-plus-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-rev-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-rev-visa-platinum/",
//                "/credit-card/product/ktc/ktc-mini-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-klang-plaza-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-i-am-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-fico-visa-platinum/",
//                "/credit-card/product/ktc/ktc-fairy-plaza-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-dhipaya-insurance-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-unionpay-diamond/",
//                "/credit-card/product/ktc/ktc-unionpay-platinum/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-bnh-hospital-visa-platinum/",
//                "/credit-card/product/ktc/ktc-big-camera-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-big-camera-visa-platinum/",
//                "/credit-card/product/ktc/ktc-gmm-grammy-visa/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-bangkok-hospital-group-visa-platinum/",
//                "/credit-card/product/ktc/ktc-bangchak-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-vejthani-hospital-visa-signature/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-jcb-platinum/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-platinum/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-world-rewards-mastercard/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-world-rewards-mastercard/",
//                "/credit-card/product/ktc/ktc-bangkok-airways-visa-signature/",
//                "/credit-card/product/ktc/ktc-x-bangkok-airways-visa-signature/",
//                "/credit-card/product/ktc/ktc-best-western-platinum-mastercard/",
//                "/credit-card/product/ktc/ktc-visa-platinum/",
//                "/credit-card/product/ktc/ktc-visa-signature/",
//                "/credit-card/product/ktc/ktc-x-visa-signature/",
//                "/credit-card/product/ktc/ktc-world-rewards-mastercard/",
//                "/credit-card/product/ktc/ktc-x-world-rewards-mastercard/",
//                "/credit-card/product/ktc/ktc-proud/",
//
//                "/credit-card/product/uob/uob-yolo-platinum/",
//                "/credit-card/product/uob/uob-cash-plus/",
//                "/credit-card/product/uob/uob-ladys/",
//                "/credit-card/product/uob/uob-ladys-solitaire/",
//                "/credit-card/product/uob/uob-preferred-platinum/",
//                "/credit-card/product/uob/uob-privi-miles-card/",
//
//                "/credit-card/product/scb/scb-jcb-platinum/",
//                "/credit-card/product/scb/scb-up2me/",
//                "/credit-card/product/scb/scb-my-travel/",
//                "/credit-card/product/scb/scb-family-plus/",
//                "/credit-card/product/scb/scb-ultra-platinum-visa/",
//                "/credit-card/product/scb/scb-beyond-platinum-mastercard/",
//                "/credit-card/product/bay/krungsri-exclusive-signature/",
//                "/credit-card/product/bay/krungsri-aia-visa/",
//                "/credit-card/product/bay/krungsri-aia-visa-platinum/",
//                "/credit-card/product/bay/krungsri-manchester-united-visa-platinum/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-jcb/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-visa/",
//                "/credit-card/product/bay/krungsri-siam-takashimaya-finest/",
//                "/credit-card/product/bay/krungsri-homepro-visa-platinum/",
//                "/credit-card/product/bay/krungsri-lady-titanium/",
//                "/credit-card/product/bay/krungsri-mastercard/",
//                "/credit-card/product/bay/krungsri-visa/",
//                "/credit-card/product/bay/krungsri-platinum-mastercard/",
//                "/credit-card/product/bay/krungsri-platinum/",
//                "/credit-card/product/bay/krungsri-jcb-platinum/",
//                "/credit-card/product/bay/krungsri-signature/"
//        };
//
//        List<String> listContentLink2 = new ArrayList<String>();
//
//        for (String s: urlNonBlog) {
//            navigateInto(getBaseUrl() + s);
//            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//div[@id='related-product-cc-desktop']//a"));//body[1]//a
//            List<String> listContentLink = new ArrayList<String>();
//            if(elementBlogLink.size() > 0){
//                for (WebElement we: elementBlogLink){
//                    String linkContent = we.getAttribute("href");
//                    if (!frontBack(linkContent).equals("%2F/") &&
//                            frontBack(linkContent) != null &&
//                            frontBack(linkContent) != "" &&
//                            !we.getAttribute("href").contains("#") &&
//                            !we.getAttribute("href").contains("tel:") &&
//                            !we.getAttribute("href").contains("bit.ly") &&
//                            !we.getAttribute("href").contains("@") &&
//                            !we.getAttribute("href").contains("doubleclick") &&
//                            !we.getAttribute("href").contains("www.citibank.co.th") &&
//                            !we.getAttribute("href").contains("www.kbjcapital.co.th") &&
//                            !we.getAttribute("href").contains("javascript")) {
//                        log.info("issue Content : " + we.getAttribute("outerHTML"));
//                        listContentLink.add(linkContent);
//                        listContentLink2.add(linkContent);
//                    }
//                }
//            }
//            if (listContentLink.size() > 0){
//                log.info("page url: " + getDriver().getCurrentUrl());
//                log.info("\n");
//                urlNonSlash.add(getDriver().getCurrentUrl());
//            }
//        }
//        log.info("total correct URL : " + urlNonBlog.length);
//        log.info("total issue Content: " + listContentLink2.size());
//    }

    @Then("Verify trailing slash url")
    public void verifyTrailingSlashUrl() throws PendingException {
        List<String> urlNonSlash = new ArrayList<String>();
        String[] urlNonBlog = {
                "/guide/คุณสมบัติของผู้กู้สินเ/",
                "/guide/ประกันภัยรถยนต์มีกี่ปร/",
                "/guide/พรบ-กับ-ประกันภัยรถยนต์/",
                "/guide/คุณสมบัติของผู้สมัครบั/",
                "/guide/สินเชื่อบุคคลคืออะไร/",
                "/guide/สิ่งที่คุณต้องรู้ก่อนส/",
                "/guide/บัตรเครดิตคืออะไร/",
                "/guide/เคลมประกันอย่างไร/",
                "/guide/ขั้นตอนในการ-สมัครบัตรเ/",
                "/faq/ช่องทางในการชำระหนี้-มี/",
                "/faq/ระยะเวลาปลอดดอกเบี้ย-คื/",
                "/faq/ไม่มีเงินเดือนประจำ-ทำบ/",
                "/faq/มีเฉพาะ-พรบ-ได้ไหม/",
                "/faq/deductible-ต่างจาก-excess-อย่างไร/",
                "/faq/บัตรเครดิตหายต้องทำอย่/",
                "/faq/ถ้าสมัครบัตรเครดิตจะได/",
                "/faq/ใช้บัตรเครดิตเกินวงเงิ/",
                "/faq/สามารถซื้อ-พรบ-กับ-ประกั/",
                "/guide/ความแตกต่างระหว่างสินเชื่อเงินสดกับบัตรกดเงินสด/",
                "/car-insurance/promotion/แจกบัตรเติมน้ำมันฟรี",
                "/car-insurance/promotion/march2020",
        };

        List<String> listContentLink2 = new ArrayList<String>();

        for (String s: urlNonBlog) {
            navigateInto(getBaseUrl() + s);
            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath("//nav[@class='navbar navbar-default navbar-fixed-top']//a"));//body[1]//a
//            List<WebElement> elementBlogLink = getDriver().findElements(By.xpath(isMobile() ? "//div[@id='related-product-cc-mobile']//a" : "//div[@id='related-product-cc-desktop']//a"));//body[1]//a
            List<String> listContentLink = new ArrayList<String>();
            if(elementBlogLink.size() > 0){
                for (WebElement we: elementBlogLink){
                    String linkContent = we.getAttribute("href");
                    if (frontBack(linkContent).equals("//") &&
                            frontBack(linkContent) != null &&
                            frontBack(linkContent) != "" &&
                            !we.getAttribute("href").contains("#") &&
                            !we.getAttribute("href").contains("tel:") &&
                            !we.getAttribute("href").contains("bit.ly") &&
                            !we.getAttribute("href").contains("@") &&
                            !we.getAttribute("href").contains("doubleclick") &&
                            !we.getAttribute("href").contains("www.citibank.co.th") &&
                            !we.getAttribute("href").contains("www.kbjcapital.co.th") &&
                            !we.getAttribute("href").contains("javascript")) {
                        log.info("issue Content : " + we.getAttribute("outerHTML"));
                        listContentLink.add(linkContent);
                        listContentLink2.add(linkContent);
                    }
                }
            }
            if (listContentLink.size() > 0){
                log.info("page url: " + getDriver().getCurrentUrl());
                log.info("\n");
                urlNonSlash.add(getDriver().getCurrentUrl());
            }
        }
        log.info("total correct URL : " + urlNonBlog.length);
        log.info("total issue Content: " + listContentLink2.size());
    }

    @Given("user redirect to TH URl")
    public void userRedirectToTHURl() throws PendingException {
//        setModHeaderExtension();
    }

    @Then("Verify Some of the dates are missing in article Snippets")
    public void verifySomeOfTheDatesAreMissingInArticleSnippets() throws PendingException {
        List<WebElement> lastElement;
        List<String> checkURL = new ArrayList<String>();
        int k =0;
        if (isDesktop()) {
            int pagination = seleniumUtil.getElements(By.xpath("//ul[@class='pagination']/li[1]/a")).size();
            int CountPagination = (pagination < 4) ? pagination : Integer.parseInt(seleniumUtil.getElement(By.xpath("//ul[@class='pagination']/li[1]/a[3]")).getText());
            for (int j = 1; j <= CountPagination; j++) { //CountPagination
                if (j != 1) {
                    clickElement(seleniumUtil.getElement(By.xpath("//a[.='" + j + "']")));
                    waitUntilFinishRedirectToURLContains("articles");
                }
                lastElement = seleniumUtil.getElements(By.xpath("//div[@class='media blog']//li[2]"));
                for (int i = 1; i <= lastElement.size(); i++) { //
                    String attributeURL = seleniumUtil.getElement(By.xpath("//div[@class='col-sm-8 col-md-9 left-side']/div[" + i + "]//ul[@class='list-unstyled list-inline']/li[2]")).getText();
                    k++;
                    if (attributeURL.equals("")) {
                        log.info("page number [" + j + "] row to [" + i + "]");
                        checkURL.add(attributeURL);
                    }

                }
            }
        }
        else{
            int CountPagination = Integer.parseInt(seleniumUtil.getElement(By.xpath("//div[@class='total-pages-pagination']/b[4]/span")).getText());
            for (int j = 1; j < CountPagination; j++) { //CountPagination
                lastElement = seleniumUtil.getElements(By.xpath("//div[@class='media blog']//li[2]"));
                for (int i = 1; i <= lastElement.size(); i++) { //
                    String attributeURL = seleniumUtil.getElement(By.xpath("//div[@class='col-sm-8 col-md-9 left-side']/div[" + i + "]//ul[@class='list-unstyled list-inline']/li[2]")).getText();
                    k++;
                    if (attributeURL.equals("")) {
                        log.info("page number [" + j + "] row to [" + i + "]");
                        checkURL.add(attributeURL);
                    }

                }

                clickElement(seleniumUtil.getElement(By.xpath("//a[.='หน้าถัดไป']")));
                waitUntilFinishRedirectToURLContains("articles");
            }
        }
        log.info("total issue date on articles: " + checkURL.size());
    }

    @When("user redirect to TH URl wp admin")
    public void userRedirectToTHURlWpAdmin() throws PendingException {
        navigateInto(getBaseUrl() + "/wp-admin");
        enterInputWithTextByLocator("imam", By.xpath("//input[@id='user_login']"));
        enterInputWithTextByLocator("9%ARmdtOJw7&S!9DuApDxIE2", By.xpath("//input[@id='user_pass']"));
        clickElementByLocator(By.xpath("//input[@id='wp-submit']"));
    }

    @And("user click menu post")
    public void userClickMenuPost() throws PendingException {
        clickElementByLocator(By.xpath("//a[.='Posts']"));
    }

    @Then("user add trailing slash premilnk url")
    public void userAddTrailingSlashPremilnkUrl() throws PendingException {
        List<String> urlNonSlash = new ArrayList<String>();
        String[] urlNonBlog = {
                "ตรวจสอบสถานะเงินเยียวยาเกษตรกร 5,000 บาท รอบ3  ",
                "ตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกร 5,000 บาท วันที่ 19 กรกฎาคม 2563 ",
                "วิธีแจ้งเลขบัญชี  ธ.ก.ส. เพื่อรับเงินเยียวยาเกษตรกร รอบ 3",
                "ตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกร 5,000 บาท วันที่ 18 กรกฎาคม 2563 ",
                "วิธีเก็บเงินแสน ฉบับมนุษย์เงินเดือนสำหรับคนอายุ 30 ปี ที่เงินเดือนไม่เยอะ",
                "วิธีการเติมเงินเข้าแอปเป๋าตัง เพื่อใช้จ่ายโครงการ คนละครึ่ง ทุกช่องทาง",
                "วันหยุดชดเชยสงกรานต์ 4 และ 7กันยายน นี้ ",
                "มาตรการจ้างงานเด็กจบใหม่จำนวน 260,000 ตำแหน่งงาน ",
                "วิธีตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกร 5,000 บาท วันที่ 15-22 กรกฎาคม 2563 ",
                

        };

        List<String> listContentLink2 = new ArrayList<String>();

        for (String s: urlNonBlog) {
            getDriver().findElement(By.xpath("//input[@id='post-search-input']")).clear();
            enterInputWithTextByLocator(s, By.xpath("//input[@id='post-search-input']"));
            clickElementByLocator(By.xpath("//input[@id='search-submit']"));
            By locatorPostFast = By.xpath("//tbody[@id='the-list']/tr[1]/td[1]//a[@class='row-title']");
            String textFash = (elementExist(locatorPostFast)) ? getElement(locatorPostFast).getText() : "";
            if (textFash.equals(s)){
                clickElementByLocator(By.xpath("//tbody[@id='the-list']/tr[1]/td[1]//a[@class='row-title']"));
                String urlSlug = getElement(By.xpath("//input[@id='custom-permalinks-post-slug']")).getAttribute("value");
                if (elementExist(By.xpath("//button[@class='components-button has-icon' and @aria-label='Close dialog']")))
                    clickElementByLocator(By.xpath("//button[@class='components-button has-icon' and @aria-label='Close dialog']"));
                System.out.println("url trailing slash " + frontBack(urlSlug));
                if (frontBack(urlSlug).equals("/")){
                    String removeSlash = urlSlug.substring(0, urlSlug.length() - 1);
                    String afterSubstringTitles = removeSlash.substring(removeSlash.lastIndexOf("/") + 1);
                    System.out.println("url title articles " + afterSubstringTitles);
                    System.out.println("url before " + getElement(By.xpath("//input[@id='yoast-google-preview-slug-metabox']")).getAttribute("value"));
                    getDriver().findElement(By.xpath("//input[@id='yoast-google-preview-slug-metabox']")).sendKeys(Keys.chord(Keys.COMMAND,"a"));
                    getDriver().findElement(By.xpath("//input[@id='yoast-google-preview-slug-metabox']")).sendKeys(afterSubstringTitles);
//                    enterInputWithTextByLocator(afterSubstringTitles, By.xpath("//input[@id='yoast-google-preview-slug-metabox']"));
//                    enterInputWithTextUsingJavaScriptByLocator(afterSubstringTitles, By.xpath("//input[@id='yoast-google-preview-slug-metabox']"));
                    String urlSlug2 = getElement(By.xpath("//input[@id='yoast-google-preview-slug-metabox']")).getAttribute("value");
                    System.out.println("url after " + urlSlug2);
                    clickElementByLocator(By.xpath("//button[@class='components-button editor-post-publish-button editor-post-publish-button__button is-primary']"));
                    waitUntilAttributeElementContains(By.xpath("//button[@class='components-button editor-post-publish-button editor-post-publish-button__button is-primary']"), "aria-disabled", "false");
//                    scrollElementToMiddle(getDriver().findElement(By.xpath("//span[@id='view-post-btn']/a[.='View Post']")));
//                    clickElementByLocator(By.xpath("//span[@id='view-post-btn']/a[.='View Post']"));
//                    swithToWindow(1);
//                    if (frontBack(getDriver().getCurrentUrl()).equals("/")){
//                        if (getDriver().getTitle().contains("Page Not Found | MoneyGuru.co.th"))
//                            System.out.println("page 404");
//                        else if (elementExist(By.xpath("//main[@class='single-post-section']")))
//                            System.out.println("articles showing");
//                        else System.out.println("url issue");
//                    } else {
//                        System.out.println("not trailing slash");
//                    }
//                    getDriver().close();
//                    swithToWindow(0);
                    String urlSlug3 = getElement(By.xpath("//input[@id='yoast-google-preview-slug-metabox']")).getAttribute("value");
                    System.out.println("url after check tab " + urlSlug3);
                    getDriver().navigate().back();
                } else {
                    System.out.println("there is not ready a slash " + s);
                    getDriver().navigate().back();
                }

//                if (!frontBack(urlSlug).equals("/")){
//                    enterInputWithTextByLocator("/", By.xpath("//input[@id='custom-permalinks-post-slug']"));
//                    String urlSlug2 = getElement(By.xpath("//input[@id='custom-permalinks-post-slug']")).getAttribute("value");
//                    System.out.println("url after " + urlSlug2);
//                    clickElementByLocator(By.xpath("//button[@class='components-button editor-post-publish-button editor-post-publish-button__button is-primary']"));
//                    waitUntilAttributeElementContains(By.xpath("//button[@class='components-button editor-post-publish-button editor-post-publish-button__button is-primary']"), "aria-disabled", "false");
//                    getDriver().navigate().back();
//                } else {
//                    System.out.println("there is already a slash " + s);
//                    getDriver().navigate().back();
//                }
            } else System.out.println("filter noting " + s);
            System.out.println(" ");
        }
    }


    @When("user redirect to articles old")
    public void userRedirectToArticlesOld() throws PendingException {

    }

    @Then("user check trailing slash and error {int}")
    public void userCheckTrailingSlashAndError(int arg0) throws PendingException {
        List<String> urlNonSlash = new ArrayList<String>();
        String[] urlNonBlog = {

                "/personal-loan/articles/คู่รักLGBTกู้เงินร่วมกันได้หรือไม่/",
                "/personal-loan/articles/วิธีลงทะเบียนสินเชื่อเงินกู้ฉุกเฉินจากธนาคารออมสิน",
                "/lifestyle/articles/หลักเกณฑ์ในการขึ้นทะเบียนเกษตรกร+",
                "/personal-loan/articles/วิธีสมัครสินเชื่อบัวหลวงสุขใจวงเงินสูง+",
                "/personal-loan/articles/ธอสพักหนี้เฟส2/",
                "/personal-loan/articles/เมื่อไหร่ที่ควรขอสินเชื่อส่วนบุคคล/",
                "/lifestyle/articles/หยุดยาวไปไหนดี7ที่เที่ยวน่าไปเยือนในวันหยุดยาว/",
                "/credit-car/articles/โปรโมชั่นGrabFoodตอนนี้มีอะไรน่าสนใจบ้าง/",
                "/credit-card/articles/เรื่องลับบัตรเครดิตที่คุณอาจยังไม่รู้/",
                "/personal-loan/articles/ก่อนสมัครบัตรกดเงินสดต้องรู้อะไรบ้าง/",
                "/personal-loan/articles/เช็คสิทธิ์มาตรการช่วยเหลือลูกค้ารายย่อยระยะที่2ธนาคารกสิกรไทย+",
                "/uncategorized/articles/วิธีสมัครสินเชื่อตั้งหลักดอกเบี้ยต่ำ+",
                "/credit-card/articles/หยุดจ่ายบัตรเครดิตจะมีผลอะไรตามมาบ้าง/",
                "/lifestyle/articles/ร้านอาหารฟิวชั่นฟู้ดในกรุงเทพ/",
                "/lifestyle/articles/รวมร้านกาแฟในกรุงเทพฯ/",
                "/credit-card/articles/รีวิวบัตรเครดิตซิตี้เมอร์เซเดสกับสิทธิพิเศษที่ไม่ธรรมดา/",
                "/credit-card/articles/รวมร้านอร่อยระดับหรู/",
                "/credit-card/articles/มาทำความรู้จักกับบัตรBlackcardกัน/",
                "/lifestyle/articles/ออมสินรับสมัครงาน/",
                "/credit-card/articles/ส่องโปรโมชั่นสินค้าแฟชั่นสายแฟต้องเข้ามา/",
                "/credit-card/articles/ผ่อนทองด้วยบัตรเครดิตดีหรือไม่ /",
                "/credit-card/articles/อัพเดท+โปรโมชั่นบัตรเครดิตซิตี้ประจำเดือนสิงหาคม/",
                "/credit-card/articles/วางแผนการเงินเที่ยววันหยุดยาวด้วยบัตรเครดิตใบเดียว/",
                "/credit-card/articles/รวมร้านมิชลินสตาร์/",
                "/credit-card/articles/ใช้บัตรเครดิตเที่ยวในยุคNewNormal/",
                "/lifestyle/articles/วิธีลงทะเบียนรับเยียวยา+3%2C000+บาท",
                "/credit-card/articles/รวมดีลAgodaBookingสมาชิกบัตรเครดิตซิตี้/",
                "/personal-loan/articles/เตือนภัยกู้สินเชื่อเงินด่วน",
                "/lifestyle/articles/วิธีตรวจสอบสถานะรับเงิน5พันบาท/",
                "/credit-card/articles/มีธุรกิจส่วนตัวสมัครบัตรเครดิตอย่างไรดี/",
                "/credit-card/articles/ส่องโปรโมชั่นวันแม่วันสำคัญนี้ต้อพาแม่ช้อปปิ้งแล้ว/",
                "/credit-card/articles/คู่มือช้อปออนไลน์ด้วยบัตรเครดิตอย่างมืออาชีพ/",
                "/lifestyle/articles/โปรโมชั่นCommartรอบนี้มีอะไรน่าสนใจบ้าง/",
                "/credit-card/articles/ส่องโปรห้างหรูดูสิมีอะไรน่าช้อปบ้าง/",
                "/lifestyle/articles/ผ่านมาตรการคลายล็อกดาวน์+",
                "/personal-loan/articles/วิธีสมัครสินเชื่อหมุนเวียนเอ็กซ์ตร้าแคช",
                "/credit-card/articles/บัตรเครดิตใบไหนเหมาะกับขาเที่ยวในช่วงนี้/",
                "/lifestyle/articles/คนว่างงานจ่ายเบี้ยประกันไม่ไหว/",
                "/lifestyle/articles/ค่าใช้จ่ายรับปริญญามีอะไรบ้างเปิดลิสต์สิ่งที่ต้องเปย์เมื่อเข้ารับปริญญา/",
                "/lifestyle/articles/หน้าฝนแล้วระวัง3โรคชวนเบื่อในฤดูฝน/",
                "/credit-card/articles/มาทำความรู้จักกับบัตรเครดิตแต่ละประเภทกัน/",
                "/credit-card/articles/5พฤติกรรมใช้บัตรเครดิตที่อาจฆ่าคุณไม่รู้ตัว/",
                "/credit-card/articles/เว็บออนไลน์ใช้บัตรเครดิตช้อปยังไงก็คุ้ม/",
                "/credit-card/articles/บัตรเครดิตสะสมไมล์ซิตี้ยังคุ้มมั้ยกับช่วงนี้/",
                "/lifestyle/articles/ช้อปแบบไหนให้มีเงินเหลือ/",
                "/lifestyle/articles/อัพเดทดวงการเงินครึ่งเดือนหลังสิงหาคม/",
                "/credit-card/articles/เทคนิคใช้บัตรเครดิตผ่อนสินค้า/",
                "/credit-card/articles/เลือกบัตรเครดิตเสริมดวงตามวันเกิด/",
                "/credit-card/articles/รวมสิทธิพิเศษบัตรเครดิต/",
                "/lifestyle/articles/เลือกแอร์อินเวอร์เตอร์2020ยี่ห้อไหนดีแค่มีบัตรเครดิตก็ช้อปได้/",
                "/lifestyle/articles/รวมแอพพลิเคชั่นฝึกภาษาที่3/",
                "/credit-card/articles/คำนวณดอกเบี้ยบัตรเครดิตเมื่อคิดจะจ่ายขั้นต่ำ/",
                "/credit-card/articles/9เทคนิคบริหารบัตรเครดิตอย่างโปร/",
                "/credit-card/articles/ใช้บัตรเครดิตอย่างคนมีGrowthMindset/",
                "/lifestyle/articles/เทคนิคการหางานหลังวิกฤติการณ์โควิด/",
                "/credit-card/articles/รวมไอเทมNewNormalสำหรับชาวออฟฟิศ/",
                "/credit-card/articles/แต่งบ้านกันมั้ยรวมโปรโมชั่นบัตรเครดิตซิตี้สำหรับคนรักบ้าน/",
                "/financial-tips/articles/เป็นโสดอย่างเป็นสุขเก็บเงินให้พร้อมถ้าไม่คิดมีครอบครัว/",
                "/credit-card/articles/5วิธีหักห้ามใจไม่รูดช้อปชวงปลายเดือน/",
                "/credit-card/articles/มีบัตรเครดิตหลายใบส่งผลกระทบต่อประวัติเครดิตบูโรหรือเปล่า/",
                "/credit-card/articles/โปรโมชั่นบัตรเครดิตสำหรับสายแฟชั่นเดือนกรกฎาคม/",
                "/credit-card/articles/รวมโปรโมชั่นนร้านอาหารบัตรซิตี้อยากเปิดตี้ต้องจัดแล้ว/",
                "/credit-card/articles/ใช้บัตรเครดิตยังไงให้กู้บ้านผ่านง่าย/",
                "/lifestyle/articles/ลงทะเบียนรับเงิน3พันคนละครึ่ง",
                "/credit-card/articles/4บัตรเครดิตที่เหมาะกับนักศึกษา/",
                "/credit-card/articles/รวมโปรเที่ยวไทยเดือนกคหยุดยาวรอบนี้ต้องจัดแล้ว/",
                "/credit-card/articles/เคล็ดลับการเงินติ่งเกาหลี/",
                "/credit-card/articles/รวมโปรโมชั่นบัตรเครดิตซิตี้สำหรับสายแฟชั่นและขาช้อป/",
                "/credit-card/articles/รวมความเชื่อผิดๆสำหรับคนใช้บัตรเครดิต/",
                "/credit-card/articles/บัตรเครดิตกับวิถีชีวิตแบบNewNormal/",
                "/lifestyle/articles/ตรวจโควิดฟรีกลุ่มประกันสังคม/",
                "/lifestyle/articles/4+กลุ่มใหม่ที่รัฐเตรียมเพิ่มสถานะรับเยียวยา",
                "/lifestyle/articles/ตรวจสถานะรับเงินเยียวยาหัวหน้าครัวเรือนเกษตรกร/",
                "/lifestyle/articles/บอร์ดประกันสังคมคัดค้านจ่ายเงินทดแทนกรณีว่างงาน/",
                "/lifestyle/articles/รัฐบาลพร้อมจ่ายเงินเยียวยาคนพิการ+1พันบาท",
                "/lifestyle/articles/วิธีตรวจสอบสถานะเงินเยียวยาเกษตรกร+",
                "/lifestyle/articles/เพราะอะไรการบินไทยถึงเจ๊งไม่ได้/",
                "/lifestyle/articles/รีวิว5ทะเลภาคตะวันออกเที่ยวสบายใกล้กรุง/",
                "/lifestyle/articles/อัพสกิลภาษาจากการดูNetflix/",
                "/lifestyle/articles/อัพเดตดวงการเงิน12ราศี20ถึง31กค2563/",
                "/lifestyle/articles/ทำบุญช่วงเข้าพรรษาในแบบสมาร์ท/",
                "/lifestyle/articles/ใช้Netflixยังไงให้คุ้ม/",
                "/lifestyle/articles/เกิดวันไหนใช้เงินเก่งทำนายนิสัยการใช้เงินจากวันเกิด/",
                "/lifestyle/articles/อัพเดตดวงการเงิน12ราศีประจำเดือนสิงหาคม/",
                "/lifestyle/articles/เที่ยวทะเลแบบเซฟ/",
                "/lifestyle/articles/ทายนิสัยการใช้เงินจากกรุ๊ปเลือด/",
                "/lifestyle/articles/ม.33เรารักกันงวด2",
                "/lifestyle/articles/ลงทะเบียนม.33ไม่มีมือถือ",
                "/lifestyle/articles/อุ้มเศรษฐกิจรากหญ้า+4+แสนล้าน",
                "/lifestyle/articles/วิธีทบทวนสิทธิม.33",
                "/lifestyle/articles/วิธีตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกรรอบ15มิถุนายน/",
                "/lifestyle/articles/วิธีตรวจสอบสถานะรับเงิน5พันบาทรอบใหม่",
                "/lifestyle/articles/ขั้นตอนการจองรับสิทธิเที่ยวปันสุข/",
                "/lifestyle/articles/ธกสโอนเงินเยียวยาเกษตรกรงวด+3+วันไหน",
                "/lifestyle/articles/วิธีตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกรรอบ22มิถุนายน/",
                "/lifestyle/articles/เงินกู้1.6ล้านล้านฟื้นฟูเศรษฐกิจ",
                "/lifestyle/articles/วิธีเช็คสิทธิ์สวัสดิการสังคม+",
                "/lifestyle/articles/วิธีตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกรรอบ15กรกฎาคม/",
                "/lifestyle/articles/ดูดวงการเงินวันนี้วันเสาร์ที่4กค63+",
                "/lifestyle/articles/ขั้นตอนเช็กสถานะยืนยันทบทวนสิทธิ์เยียวยาเกษตรกร/",
                "/lifestyle/articles/อัพเดทเงินประกันรายได้งวดที่5+",
                "/lifestyle/articles/วิธีตรวจรับเงินประกันรายได้ข้าวงวด5",
                "/lifestyle/articles/ลงทะเบียนห้องพักราคาถูก",
                "/lifestyle/articles/ลงทะเบียนคนละครึ่งเฟส2ธค",
                "/lifestyle/articles/มาตรการเงินประกันรายได้3กลุ่ม",
                "/lifestyle/articles/เงินประกันรายได้ข้าววันที่+9",
                "/lifestyle/articles/เงินประกันรายได้ข้าว9ธค",
                "/lifestyle/articles/เช็กสิทธิ์บัตรคนจนวันที่18พย+",
                "/lifestyle/articles/วิธีตรวจรับเงินประกันรายได้ข้าวงวด3",
                "/lifestyle/articles/บ้านเช่าราคา999บาทต่อเดือน",
                "/lifestyle/articles/ตรวจสอบสถานะเงินเยียวยาเกษตรกรรอบ3/",
                "/lifestyle/articles/รับเงินประกันรายได้ข้าวรอบ2",
                "/lifestyle/articles/ตรวจสอบสิทธิ์รับเงินเราไม่ทิ้งกันกลุ่มตกหลุ่น",
                "/lifestyle/articles/เงินอุดหนุนบุตรเบี้ยผู้สูงอายุและเบี้ยคนพิการ",
                "/lifestyle/articles/สิทธิ์บัตรคนจนวันที่22พย+",
                "/lifestyle/articles/ตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกร19กค63/",
                "/lifestyle/articles/เช็กสิทธิ์เงินเยียวยาเกษตรกร+รอบ3",
                "/lifestyle/articles/วิธีแจ้งเลขบัญชีธกสรับเงินเยียวยาเกษตรกร/",
                "/lifestyle/articles/วิธีตรวจรับเงินประกันรายได้ข้าว",
                "/lifestyle/articles/ตรวจสอบสิทธิ์รับเงินเยียวยาเกษตรกรวันที่18กค/",
                "/lifestyle/articles/ลงทะเบียนรับเงิน3000รอบ2+",
                "/lifestyle/articles/เงินอุดหนุนบุตรวันที่10พย",
                "/lifestyle/articles/บัตรทองสำหรับคนกรุงเทพ",
                "/lifestyle/articles/วิธีเก็บเงินแสนฉบับมนุษย์เงินเดือน",
                "/lifestyle/articles/ต่อยอดเราไม่ทิ้งกันเยียวยาเกษตรกร",
                "/lifestyle/articles/วิธีเติมเงินเข้าแอปเป๋าตัง",
                "/lifestyle/articles/โค้งสุดท้ายเช็คสิทธิ์รับเงินเยียวยาเกษตรกร",
                "/lifestyle/articles/เช็คสิทธิ์รับเงินเยียวยางวดสุดท้ายรอบ4",
                "/lifestyle/articles/วันสุดท้ายเช็คสิทธิ์รับเงินเยียวยาเราไม่ทิ้งกัน",
                "/lifestyle/articles/เช็คสิทธิผู้สมัครประกันสังคมมาตรา+40",
                "/lifestyle/articles/กรมการจัดหางานเตรียมเปิดรับสมัครงาน",
                "/lifestyle/articles/เช็คสิทธิ์รับเงินเยียวยางวดสุดท้ายรอบสอง",
                "/lifestyle/articles/เช็คสิทธิ์รับเยียวยาเกษตรกร+ธ.ก.ส.ขยายระยะเวลาจ่ายเงิน",
                "/lifestyle/articles/กลุ่มตกหล่นตรวจสอบสิทธิ์เงินเยียวยาเกษตรกร",
                "/lifestyle/articles/เช็คสิทธิ์รับเงินบัตรคนจนวันที่18สิงหาคม+",
                "/lifestyle/articles/ผู้มีสิทธิ์รับเงินเยียวยา15000บาท+",
                "/lifestyle/articles/ไม่ชำระภาษีที่ดินและสิ่งปลูกสร้าง",
                "/lifestyle/articles/วิธีสมัครใช้งานไทยมีงานทำ",
                "/lifestyle/articles/เช็คสิทธิ์รับเงินเยียวยางวดสุดท้ายรอบสาม",
                "/lifestyle/articles/วันหยุดชดเชยสงกรานต์/",
                "/lifestyle/articles/เช็คสิทธิ์เงินเยียวยาประกันสังคมคนละ15000บาทเลื่อนจ่าย",
                "/lifestyle/articles/อัพเดทสิทธิบัตรทองรักษาทุกโรค",
                "/lifestyle/articles/เลื่อนจ่ายเบี้ยเงินยังชีพ+",
                "/uncategorized/articles/วิธีตรวจสอบสิทธิ์ลงทะเบียนรับเงินเยียวยาเกษตรกรสวนยาง",
                "/lifestyle/articles/จ้างงานเด็กจบใหม่/",
                "/lifestyle/articles/เช็คสิทธิ์เงินอุดหนุนบุตรเบี้ยผู้สูงอายุคนพิการ+",
                "/lifestyle/articles/กระทรวงแรงงานเตรียมจ้างงาน",
                "/lifestyle/articles/มาตรการกระตุ้นเศรษฐกิจแจกเงิน",
                "/lifestyle/articles/รัฐหวั่นโควิดระบาดรอบสอง",
                "/lifestyle/articles/หลักเกณฑ์วิธีการลดการจ่ายเงินสมทบประกันสังคม",
                "/lifestyle/articles/วิธีเช็คสิทธิ์ตรวจสอบผลการโอนเงินเยียวยาเกษตรกร",
                "/lifestyle/articles/ตรวจสอบสถานะรับเงินเยียวยาเกษตรกร4กลุ่ม",
                "/lifestyle/articles/เงินภาษีที่รัฐไปซื้อเรือดำน้ำราคา2หมื่นล้าน",
                "/lifestyle/articles/เช็กสิทธิ์โอนเงินเยียวยาประกันสังคม31สิงหาคม",
                "/lifestyle/articles/ลูกจ้างที่ไม่ได้หยุดชดเชยวันสงกรานต์",
                "/lifestyle/articles/ภาษีที่ดินสิ่งปลูกสร้างคิดยังไงและใครไม่ได้ใบเรียกเก็บ+",
                "/lifestyle/articles/เช็คสิทธิ์เงินเยียวยาประกันสังคมชดเชยว่างงาน",
                "/lifestyle/articles/ตรวจสอบสิทธิ์เงินเยียวยาเกษตรกรวันที่15กค/",
                "/personal-loan/articles/วิธีสมัครสินเชื่อพอเพียงธกส",


        };

        List<String> listContentLink2 = new ArrayList<String>();
        int index = 2;
        for (String s: urlNonBlog) {
            navigateInto(getBaseUrl() + s);
            if (frontBack(getDriver().getCurrentUrl()).equals("/")){
                if (getDriver().getTitle().contains("Page Not Found | MoneyGuru.co.th"))
                    System.out.println("page 404");
                else if (elementExist(By.xpath("//main[@class='single-post-section']")) ||
                        elementExist(By.xpath("//div[@class='col-sm-8 col-md-9 blog-detail']/h1")))
                    System.out.println("articles showing");
                else System.out.println("url issue");
            } else {
                System.out.println("not trailing slash");
            }
            index++;
        }

    }

    @When("user redirect to articles from list")
    public void userRedirectToArticlesFromList() throws PendingException {
        setModHeaderExtension();
    }

    @Then("user check trailing slash and error {int} from list")
    public void userCheckTrailingSlashAndErrorFromList(int arg0) throws PendingException {
        List<String> urlNonSlash = new ArrayList<String>();
        String[] urlNonBlog = {
                "/lifestyle/articles/ทำไมช่วงนี้กู้ซื้อรถยนต์ยากขึ้น-มันเกิดจากสาเหตุอะไร/",
                "/lifestyle/articles/ข่าวดีลดค่าตรวจโควิดแบบ-rt-pcr-เหลือ-1300-บาท/",
                "/financial-tips/articles/ใบกำกับภาษีมูลค่าเพิ่ม/",
                "/financial-tips/articles/แนวทางช่วยเหลือลูกหนี้นอกระบบตามกฎหมาย/",
                "/lifestyle/articles/ข่าวดีน้ำมันดีเซลไม่ขึ้นราคาเกิน-30-บาท-นาน-4-เดือน/",
                "/lifestyle/articles/ค่ายรถช่วยเหลือลูกค้าในพื้นที่น้ำท่วม-มอบค่าส่วนลดค่าแรงอะไหล่-30/",
                "/financial-tips/articles/เช็กสิทธิร่วมมาตรการช่วยเหลือลูกหนี้รายย่อยระยะที่-3/",
                "/financial-tips/articles/​รวมเบอร์-call-center-ของสถาบันการเงิน-และ-non-bank-ทุกเจ้าในประเทศไทย/",
                "/financial-tips/articles/เช็กเงินในบัญชีด่วน-หลังประชาชนหลายรายถูกหักเงินจากบัญชีจำนวนมาก/",
                "/financial-tips/articles/อยากขอสินเชื่อต้องเตรียมตัวอย่างไร/",
                "/financial-tips/articles/วิธีเก็บเงินแสน-ไว้ปลดห/",
                "/financial-tips/articles/เคล็ดลับลงทุนssfและrmfเพื่อทำการลดหย่อนภาษี/",
                "/financial-tips/articles/วัยเริ่มทำงาน-วางแผนเกษียณอย่างไรให้สำเร็จ/",
                "/financial-tips/articles/วิธีจัดสรรปันส่วนเงินใ/",
                "/financial-tips/articles/วิธีสมัครพักหนี้ธนาคารออมสิน-นาน-6-เดือนผ่านมือถือ/",
                "/financial-tips/articles/รู้จักแอพเงินกู้ถูกกฎหมาย-เมื่อเงินขาดมือ/",
                "/financial-tips/articles/วิธีสมัครโครงการบ้านเช่าราคาถูก-1400-บาทต่อเดือน-จากการเคหะแห่งชาติ/",
                "/financial-tips/articles/ระวังสินเชื่อเงินกู้ง่ายผ่านแอปพลิเคชั่นมือถือ/",
                "/financial-tips/articles/จุดจบสายเปย์/",
                "/financial-tips/articles/ค่าใช้จ่าค่าใช้จ่ายของ/",
                "/financial-tips/articles/ผ่อนรถไม่ไหวเพราะ-โดนพักงานหรือตกงาน-จะแก้ปัญหานี้อย่างไรดี/",
                "/financial-tips/articles/ราคาทองพุ่งขายออกบาทละ-2/",
                "/financial-tips/articles/คนละครึ่งเฟส-3-เราชนะ-ม-33-งบ/",
                "/financial-tips/articles/ช่องทางแจ้งร้องเรียน-หากได้รับ-sms-กู้เงิน-สินเชื่อออนไลน์-หลอกลวง/",
                "/financial-tips/articles/การลดหย่อนภาษี/",
                "/credit-card/articles/5-ปัจจัยสำคัญทำบัตรเครดิตยังไงก็ผ่านฉลุย/",
                "/financial-tips/articles/การรวมหนี้เป็นก้อนเดียว-มีข้อดี-ข้อเสียอย่างไร/",
                "/credit-card/articles/6-ขั้นตอนปลดหนี้นอกระบบ/",
                "/credit-card/articles/ใช้บัตรเครดิตก็รวยได้/",
                "/credit-card/articles/แก้หนี้อย่างไรให้ยั่งย/",
                "/credit-card/articles/ใครจ่ายหนี้ไม่ไหวมาทาง/",
                "/credit-card/articles/แนวทางใช้บัตรเครดิตซื้อสินค้าออนไลน์อย่างปลอดภัย/",
                "/credit-card/articles/แก้ปัญหาหนี้บัตร-ขยายเว/",
                "/credit-card/articles/เป็นหนี้บัตรเครดิต-ทำไง/",
                "/credit-card/articles/เทคนิคการใช้บัตรเครดิต/",
                "/credit-card/articles/เครดิตบูโร42-คืออะไร/",
                "/credit-card/articles/ออมสินรับ-รีไฟแนนซ์บัตร/",
                "/credit-card/articles/อธิบายขั้นตอนการโจรกรรมข้อมูลบัตรเดบิต-บัตรเครดิต/",
                "/credit-card/articles/หนี้ที่ขาดอายุความไปแล/",
                "/credit-card/articles/สมัครบัตรเครดิตใบแรก/",
                "/credit-card/articles/วิธีซื้อเกมด้วยบัตรเครดิตบน-playstationstore/",
                "/credit-card/articles/วิธีแก้ปัญหาเงินในบัญชีหาย-เงินในบัญชีโดนแฮก/",
                "/credit-card/articles/วิธีแก้หนี้บัตรเครดิตเ/",
                "/credit-card/articles/รูดบัตรเครดิตครั้งแรก/",
                "/credit-card/articles/รักษาเครดิตให้ดี/",
                "/credit-card/articles/ปรับนิสัยการใช้บัตรเคร/",
                "/credit-card/articles/ประกันโควิด/",
                "/credit-card/articles/บัตรเครดิตซื้อแอร์/",
                "/credit-card/articles/บัตรเครดิตกับบัตรกดเงิ/",
                "/credit-card/articles/ติดหนี้บัตรและสินเชื่อเป็นล้าน-ผ่อนต่อไม่ไหวต้องทำไงดี/",
                "/credit-card/articles/ข้อดีข้อเสียบัตรเครดิต/",
                "/credit-card/articles/การแก้หนี้เสีย-จากแบงก์/",
                "/car-insurance/articles/ใบขับขี่ที่หมดอายุไม่ต้องต่อยังใช้ได้ถึงสิ้นปี64/",
                "/car-insurance/articles/โตโยต้าเปิดตัวรถ-ev-ตัวแร/",
                "/car-insurance/articles/แนวทางใช้-gps-บนรถให้ปลอดภัย-ห่างไกลอุบัติเหตุ/",
                "/car-insurance/articles/เช็กราคาน้ำมันวันที่-4-พ-ย-64/",
                "/car-insurance/articles/วิธีดูแลรถยนต์ให้อายุการใช้งานได้หลาย-10-ปี/",
                "/car-insurance/articles/วิธีแก้ไขหนี้เช่าซื้อรถยนต์และรถมอเตอร์ไซค์/",
                "/car-insurance/articles/รวมมาตรการพักชำระหนี้รถยนต์/",
                "/car-insurance/articles/วิธีขับรถลุยน้ำท่วมยังไงให้รถไม่ดับเครื่องไม่พัง/",
                "/credit-card/articles/การจัดการค่าใช้จ่ายบัต/",
                "/car-insurance/articles/ประกันรถยนต์ผู้สูงอายุ/",
                "/car-insurance/articles/ทำความรู้จัก-m-flow-ระบบเก็บเงินผ่านทางมอเตอร์เวย์/",
                "/car-insurance/articles/วิธีลงทะเบียนมาตรการคืนรถจบหนี้-ที่ไม่เสียประวัติการเงิน-ไม่มีหนี้ผูกมัด/",
                "/car-insurance/articles/ยอดรถราคาถูกหดตัวหนัก-ส่วนทางรถหรูโตสวนกระแสตลาดในประเทศ/",
                "/car-for-cash/articles/ฤกษ์ออกรถเดือนพฤศจิกาย-2/",
                "/car-for-cash/articles/ขึ้นทางด่วนฟรีวันที่-13-ต-ค-นี้/",
                "/car-insurance/articles/นิสสันใจดียืดเวลารับประกันรถเข้าเซอร์วิส/",
                "/car-and-insurance-tips/articles/วิธีจ่ายค่าปรับใบสั่งท/",
                "/car-and-insurance-tips/articles/รถหายจากการถูกโจรกรรม-ไ/",
                "/car-for-cash/articles/ทำสัญญาสินเชื่อจำนำทะเบียนรถยนต์-แบบโอนลอยมีความเสี่ยงต่อการโกงขนาดไหน/",

        };

        List<String> listContentLink2 = new ArrayList<String>();
        int index = 1;
        for (String s: urlNonBlog) {
            navigateInto(getBaseUrl() + s);
            if (getDriver().getTitle().contains("Page Not Found | MoneyGuru.co.th"))
                System.out.println("the article is not appears for " + getBaseUrl() + s);
            else if (elementExist(By.xpath("//h1[@class='post-title']"))) {
                System.out.println("the article is appears for " + getBaseUrl() + s);
            } else System.out.println("this is another issue " + getBaseUrl() + s);
            index++;
        }
    }

    @Given("Open landing Homepage")
    public void openLandingHomepage() throws PendingException {
        setModHeaderExtension();
        navigateInto(getBaseUrl());
    }

    @And("Verify Scammer popup is Appears")
    public void verifyScammerPopupIsAppears() throws PendingException {
        waitUntilElementVisible(homePage.bodyPopup);
        assertTrue(homePage.bodyPopup.isDisplayed());

    }

    @And("Click Facebook Image on Scammer popup")
    public void clickFacebookImageOnScammerPopup() throws PendingException {
        clickElement(homePage.facebookImagePopup);
    }

    @Then("verify redirect to facebook site")
    public void verifyRedirectToFacebookSite() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        swithToWindow(1);
        log.info("redirect URL actual: " + getDriver().getCurrentUrl());
        assertTrue(getDriver().getCurrentUrl().contains("facebook"));
    }

    @And("Click Line Image on Scammer popup")
    public void clickLineImageOnScammerPopup() throws PendingException {
        clickElement(homePage.lineImagePopup);
    }

    @Then("verify redirect to Line site")
    public void verifyRedirectToLineSite() throws PendingException {
        seleniumUtil.waitFor(ExpectedConditions.numberOfWindowsToBe(2));
        swithToWindow(1);
        log.info("redirect URL actual: " + getDriver().getCurrentUrl());
    }

    @Then("verify redirect to Email editor")
    public void verifyRedirectToEmailEditor() throws PendingException {
        assertTrue(homePage.emailImagePopup.getAttribute("href").contains("info@moneyguru.co.th"));
    }

    @And("Click phone Image on Scammer popup")
    public void clickPhoneImageOnScammerPopup() throws PendingException {
        clickElement(homePage.phoneImagePopup);
    }

    @Then("verify redirect to phone caller")
    public void verifyRedirectToPhoneCaller() throws PendingException {
        log.info("redirect URL actual: " + getDriver().getCurrentUrl());
    }

    @And("Click close on Scammer popup")
    public void clickCloseOnScammerPopup() throws PendingException {
        clickElement(homePage.closePopup);
    }

    @And("Refresh the Page")
    public void refreshThePage() throws PendingException {
        waitUntilElementVisible(homePage.CCCTABtnNew);
        getDriver().navigate().refresh();
    }

    @Then("verify Scammer popup is not appears")
    public void verifyScammerPopupIsNotAppears() throws PendingException {
        assertEquals(0, homePage.listBodyPopup.size());
    }
}
