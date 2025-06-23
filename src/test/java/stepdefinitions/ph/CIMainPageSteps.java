package stepdefinitions.ph;

import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import utils.SeleniumUtil;

@Slf4j
public class CIMainPageSteps extends CICommonStep {

    @Then("Claims page is displayed")
    public void claimsPageIsDisplayed() throws PendingException {
        verifyPageUrl(URLSlugs.CI_Claims, SeleniumUtil.VerifyMethod.HARD);
        log.info("curl: " + getDriver().getCurrentUrl());
        waitUntilElementVisible(By.xpath("//div[@class='header-page claim-page-text']"));
        waitUntilElementVisible(By.xpath("//div[@class='header-page claim-page-text']"));
        waitUntilElementVisible(By.xpath("//b[.='Follow-Up Assistance']"));
        waitUntilElementVisible(By.xpath("//b[.='Document Verification']"));
        waitUntilElementVisible(By.xpath("//b[.='Vehicle Repair']"));
    }
}
