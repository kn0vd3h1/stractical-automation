package pageobjects.my;

import enums.DeploymentType;
import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;
import static org.testng.Assert.assertTrue;

@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CIEntryPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//h1[@class='ci-banner-title']")
    public WebElement bannerTitle;

    @FindBy(how = How.XPATH, using = "//div[@class='display-f justify-content-c align-items-c banner-provider-logo-container-outer']/div[4]")
    public WebElement ciProviderResultSectionAllianz;

    @FindBy(how = How.XPATH, using = "//div[@class='display-f justify-content-c align-items-c banner-provider-logo-container-outer']/div[3]")
    public WebElement ciProviderResultSectionZurich;

    @FindBy(how = How.XPATH, using = "//div[@id='allianz-apply-now']")
    private WebElement allianceInsuranceApplyBtn;
    @FindBy(how = How.XPATH, using = "//div[@id='allianz-apply-now-mobile']")
    private WebElement allianceInsuranceApplyBtnMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//img[@src='https://images.contentstack.io/v3/assets/bltcf46bbde1704bd18/bltbb15ec0adb9b3992/6081309212dc9d3c683572d8/allianz-logo-new.png']") // new CI
    public WebElement allianceInsuranceLogo;
    @FindBy(how = How.XPATH, using = "//div[@id='result-tab-mobile-one']//div/img")
    private WebElement allianceInsuranceLogoMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//b[1]")
    public WebElement allianceInsuranceTitle;

    //Allianz
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[2]/div[1]/div[contains(.,'Additional Free Driver')]") // CI new
    private WebElement ciCriteriaDriverAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[3]/div[1]/div[contains(.,'Additional Free Driver')]")
    private WebElement ciCriteriaDriverAllianzMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[@class='item-main-container']/div[2]/div[2]/div[contains(.,'Unlimited Towing')]")
    private WebElement ciCriteriaTowingAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[3]/div[2]/div[contains(.,'Unlimited Towing')]")
    private WebElement ciCriteriaTowingAllianzMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[@class='item-main-container']/div[2]/div[3]/div[contains(.,'Why Allianz')]")
    private WebElement ciCriteriaPayoutAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[3]/div[3]/div[contains(.,'Why Allianz')]")
    private WebElement ciCriteriaPayoutAllianzMobile;

    //Zurich
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[2]/div[1]/div[contains(.,'Unlimited')]") // CI new
    private WebElement ciCriteriaDriverZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[3]/div[1]/div[contains(.,'Unlimited')]")
    private WebElement ciCriteriaDriverZurichMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[contains(@class,'item-feature-title-container')]/div[contains(.,'Up to 150km')]")
    private WebElement ciCriteriaTowingZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[contains(@class,'col-xs-12')]/div[contains(@class,'item-feature-title-container')]/div[contains(.,'Up to 150km')]")
    private WebElement ciCriteriaTowingZurichMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']//div[contains(@class,'item-feature-title-container')]/div[contains(.,'Free 24 hour Claim Assistance')]")
    private WebElement ciCriteriaPayoutZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[@class='item-main-container']/div[3]/div[3]/div[contains(.,'Free 24 hour Claim Assistance')]")
    private WebElement ciCriteriaPayoutZurichMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='elementor-text-editor elementor-clearfix']/div[not(@class = 'ci-banner')]//p[contains(.,'Details')]")
    private WebElement ciDetails;
    @FindBy(how = How.XPATH, using = "//div[@id='result-tab-mobile-one']//b[contains(.,'Details')]")
    private WebElement ciDetailsMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='elementor-text-editor elementor-clearfix']/div[not(@class = 'ci-banner')]//p[contains(.,'Add Ons')]")
    private WebElement ciAddons;
    @FindBy(how = How.XPATH, using = "//div[@id='result-tab-mobile-one']//b[contains(.,'Add Ons')]")
    private WebElement ciAddonsMobile;

    //Allianz
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//a[contains(.,'Policy details')]")
    public WebElement policyDetailsLabelAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//a[contains(.,'Product disclosure')]")
    public WebElement productDisclosureLabelAllianz;

    //Zurich
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//a[contains(.,'Private car certification')]")
    public WebElement policyDetailsLabelZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//a[contains(.,'Product disclosure')]")
    public WebElement productDisclosureLabelZurich;

    @FindBy(how = How.XPATH, using = "//div[@class='ci-contact-us-main-container']")
    public WebElement contactUsView;

    @FindBy(how = How.CLASS_NAME, using = "ci-call-btn")
    public WebElement callUsBtn;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//li[@id='indentifyfaq']/a"),
            @FindBy(how = How.XPATH, using = "//div[contains(@class,'product-page-title')]//h3[.='FAQs']")
    })
    private WebElement faqLabel;
    @FindBy(how = How.XPATH, using = "//h2[@class='hidden-sm hidden-lg -hidden-xl ci-main-title']")
    private WebElement faqLabelMobile;
    
    @FindAll({
            @FindBy(how = How.XPATH, using = "//div[@id='accordion-faq']"),
            @FindBy(how = How.XPATH, using = "//div[contains(@class,'product-faqs')]")
    })
    public List<WebElement> productFaqs;

    @FindBy(how = How.XPATH, using = "//div[@class='triangle-label']")
    public WebElement iconNewCTAButtonCI;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//button[@class='accordion-btn']")
    public WebElement buttonViewMoreAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//button[@class='accordion-btn-mobile']")
    public WebElement buttonViewMoreAllianzMobile;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]/div[@class='accordion-content']")
    public WebElement detailViewMoreAllianzCI;

    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//button[@class='accordion-btn']")
    public WebElement buttonViewMoreZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//button[@class='accordion-btn-mobile']")
    public WebElement buttonViewMoreZurichMobile;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]/div[@class='accordion-content']")
    public WebElement detailViewMoreZurichCI;

    //text Ads On Allianz
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]/div[@class='accordion-content']/div[1]//span[@class='content-point-title']")
    public WebElement txtAdsOnAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[.='E-Hailing cover (1 year coverage for e-hailing activities such as Grab).']")
    public WebElement txtHailingCoverAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[.='Flood.']")
    public WebElement txtFloodAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[.='Windscreen damage.']")
    public WebElement txtWindscreenAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[.='Enhanced Road Warrior (covers extra PA, unlimited towing, compassionate cover).']")
    public WebElement txtEnhancedRoadAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[.='Compensation for Assessed Repair Time (covers loss of use of the vehicle).']")
    public WebElement txtCompensationAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[contains(.,'Legal liabilities to passengers (covers against legal liabilities sought by pass')]")
    public WebElement txtLegalCoversAllianz;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Allianz Motor Comprehensive')]//li[contains(.,'Legal liabilities of passengers (protects against third party claims against you')]")
    public WebElement txtLegalProtectsAllianz;

    //text Ads On Zurich
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]/div[@class='accordion-content']/div[1]//span[@class='content-point-title']")
    public WebElement txtAdsOnZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Windscreen damage.']")
    public WebElement txtWindscreenZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Passenger Liability Cover.']")
    public WebElement txtPassengerZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Damage arising from flood and landslide.']")
    public WebElement txtDamageFloodZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Damage arising from strike, riot and civil commotion.']")
    public WebElement txtDamageStrikeZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Key replacement.']")
    public WebElement txtKeyReplacementZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Temporary courtesy car cover.']")
    public WebElement txtTemporaryZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//li[.='Waiver of betterment.']")
    public WebElement txtWaiverZurich;
    @FindBy(how = How.XPATH, using = "//div[@id='car-provider-list']/div[contains(.,'Zurich Motor Comprehensive')]//b[contains(.,'This list is non-exhaustive. Please refer to the certificate contract for full l')]")
    public WebElement txtThisListZurich;


    public CIEntryPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getAllianceInsuranceApplyBtn() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                allianceInsuranceApplyBtn : allianceInsuranceApplyBtnMobile;
    }

    public WebElement getCiCriteriaDriverAllianz() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaDriverAllianz : ciCriteriaDriverAllianzMobile;
    }

    public WebElement getCiCriteriaDriverZurich() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaDriverZurich : ciCriteriaDriverZurichMobile;
    }

    public WebElement getCiCriteriaTowingAllianz() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaTowingAllianz : ciCriteriaTowingAllianzMobile;
    }

    public WebElement getCiCriteriaTowingZurich() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaTowingZurich : ciCriteriaTowingZurichMobile;
    }

    public WebElement getCiCriteriaPayoutAllianz() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaPayoutAllianz : ciCriteriaPayoutAllianzMobile;
    }

    public WebElement getCiCriteriaPayoutZurich() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciCriteriaPayoutZurich : ciCriteriaPayoutZurichMobile;
    }

    public WebElement getCiDetails() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciDetails : ciDetailsMobile;
    }

    public WebElement getCiAddons() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                ciAddons : ciAddonsMobile;
    }

    public WebElement getFaqLabel() {
        return globalManager.display ==  DisplayType.DESKTOP ?
                faqLabel : faqLabelMobile;
    }

    public WebElement getFirstFaq() {
        assertTrue(productFaqs.size()>0);
        return productFaqs.get(0);
    }

    public WebElement getFirstFaqContent() {
        if(globalManager.deployEnvironment == DeploymentType.PROD)
            return getFirstFaq().findElement(By.xpath("//div[@id='accordion-faq']//div[@class='panel-collapse collapse in']"));
        else return getFirstFaq().findElement(By.xpath("following-sibling::div[1]"));

    }

    public WebElement getViewMoreAllianz() {
        return (isDesktop() ? buttonViewMoreAllianz : buttonViewMoreAllianzMobile);
    }

    public WebElement getViewMoreZurich() {
        return (isDesktop() ? buttonViewMoreZurich : buttonViewMoreZurichMobile);
    }
}
