package globalmanagers;

public class URLSlugs {
    public final static String CI = "/car-insurance";
    public final static String CC = "/credit-card";
    public final static String PL = "/personal-loan";
    public final static String GDP = "/gadget-protect";
    public final static String TI = "/travel-insurance";
    public final static String PARTNER = "/partners";
    public final static String PROVIDER = "/providers";
    public final static String ORCR_LOAN_PARTNER = "/orcr-sangla/partners/asialink";
    public final static String APPLICATION_SUCCESS = "/application-success";
    public final static String PARTNER_PRODUCT_REDIRECT = "page-redirect?redirect_url=";
    public final static String BARIATRIC = "/bariatric";
    public final static String FINANCIAL_HEALTH = "/financial-health-check";
    public final static String FINANCIAL_HEALTH_RESULT = FINANCIAL_HEALTH + "/results";

    public final static String PRIVACY_POLICY = "/privacy-policy";
    public final static String TERM_AND_CONDITION = "/terms-and-conditions";
    public final static String ABOUTUS = "/about-us";

    public static final String ALL_ARTICLE = "/articles";
    public static final String ARTICLE_CI = "/articles/car-insurance";
    public static final String ARTICLE_CC = "/articles/credit-card";
    public static final String ARTICLE_PL = "/articles/personal-loan";
    public static final String ARTICLE_PERSONAL_FINANCE = "/articles/personal-finance";
    public static final String LOANS = "/articles/loans";
    public static final String ARTICLE_GOV_SERVICE = "/articles/government-services";
    public static final String ARTICLE_LIFESTYLE = "/articles/lifestyle";
    public final static String ARTICLE_CI_SINGLE_PAGE = CI + ALL_ARTICLE +"/รวมมาตรการพักชำระหนี้ร-2";

    public final static String CC_BEST_DEAL = CC+"/card-information";
    public final static String CC_FUNNEL_PARTNER = CC+"/card-information?productId=";
    public final static String CC_RESULT = CC+"/results/all";
    public final static String CC_SUCCESS = CC+APPLICATION_SUCCESS;
    public final static String CC_PRODUCT = CC+"/product";
    public final static String CC_ALL = CC+"/all";
    public final static String CC_PROMOTIONS = "/promotion/credit-card";
    public final static String CC_CASHCARD = CC+"/cashcard";
    public final static String CC_AIRMILES = CC+"/airmiles";
    public final static String CC_REWARDS = CC+"/rewards";
    public final static String CC_NO_ANNUAL_FEE = CC+"/no-annual-fee";
    public final static String CC_SHOW_ALL = CC+"/all";
    public final static String CC_AFFILIATE_JOURNEY = CC_ALL+"?utm_source=shopback&utm_medium=affiliate";
    public final static String CC_JOURNEY_ID = CC_ALL+"?journey_id=";

    public final static String CI_NEW_QUOTE = "/car-insurance/new-quote";
    public final static String CI_SUCCESS = "/car-insurance"+APPLICATION_SUCCESS;
    public final static String CI_PARTNER = "/car-insurance/partners";
    public final static String CI_APPLICATION = "/car-insurance/application";
    public final static String CI_Promotions = "/promotion/car-insurance";
    public final static String CI_Claims = "/car-insurance/claim";

    public final static String PL_DETAILS = PL+"/loan-details";
    public final static String PL_INFO = PL+"/loan-information";
    public final static String PL_RESULT = PL+"/results";
    public final static String PL_DETAILS_PRODUCT = PL+"/loan-details?productId=";
    public final static String PL_SUCCESS = PL+APPLICATION_SUCCESS;
    public final static String PL_PRODUCT = PL+"/product/alliance-cash-vantage-personal-financing-i?version=augmented";
    public final static String PL_Promotions = "/promotion/personal-loan";
    public final static String PL_CAR4CASH = PL+"/car4cash";
    public final static String PL_CAR4CASH_SUCCESS = PL+ "/car4cash" + APPLICATION_SUCCESS;
    public final static String PL_LEAD_FORM = PL+"/loan-information?productId=";
    public final static String PL_JOURNEY_ID = PL + PARTNER +"/citibank?journey_id=";



    public final static String TI_RESULT = "/travel-insurance/result";
    public final static String TI_SUCCESS = "/travel-insurance"+APPLICATION_SUCCESS+"?provider_link";

    public final static String GDP_PAYGATE_DEV = "https://testpti.payserv.net/webpayment/default.aspx";
    public final static String GDP_PAYGATE_STAGING = "https://testpti.payserv.net/webpayment/default.aspx";
    public final static String GDP_PAYGATE_PROD = "https://ptiapps.paynamics.net/webpayment/Default.aspx";
}
