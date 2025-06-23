package stepdefinitions.ph;

import enums.DisplayType;
import globalmanagers.URLSlugs;
import io.cucumber.java.PendingException;
import org.openqa.selenium.By;
import stepdefinitions.base.AbstractSteps;

public class CICommonStep extends AbstractSteps {

    protected void setNewQuotePrimaryUse(String primaryUse) throws PendingException {
        clickElementByLocator(By.xpath(globalManager.display == DisplayType.DESKTOP ?
                "//div[contains(@class, 'row') and contains(@class, 'car')]//label[contains(text(), '" + primaryUse + "')]" :
                "//label[.='" + primaryUse + "']"));
    }

    protected void setNewQuotePayingLoan(String payingLoan) throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP)
            clickElementByLocator(By.xpath("//div[@id = 'loan']//label[contains(text(), '" + payingLoan + "')]"));
        else
            clickElementByLocatorUsingScript(By.xpath("//div[@id='loan']//label[.='" + payingLoan + "']"));
    }

    protected void setNewQuoteIncludeCoverage(String includeCoverage) throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP)
            clickElementByLocator(By.xpath("//div[contains(@class, 'row') and contains(@class, 'frame-coverage')]//label[contains(text(), '" + includeCoverage + "')]"));
        else
            clickElementByLocatorUsingScript(By.xpath("//div[@class='row left-detail frame-coverage hidden-mobile']/descendant::label[.='" + includeCoverage + "']"));
    }

    protected void setNewQuoteHaveCarInsurance(String haveCarInsurance) throws PendingException {
        if (globalManager.display == DisplayType.DESKTOP)
            clickElementByLocator(By.xpath("//div[@id = 'car_insurance']//label[contains(text(), '" + haveCarInsurance + "')]"));
        else
            clickElementByLocatorUsingScript(By.xpath("//div[@id='car_insurance']/descendant::label[.='" + haveCarInsurance + "']"));
    }

    protected void waitForNewQuotePage() throws PendingException {
        waitUntilFinishRedirectToURL(getBaseUrl() + URLSlugs.CI_NEW_QUOTE);
    }

    public void newQuoteClickOnGetResultBtn() throws PendingException {
        clickElementByLocatorUsingScript(By.xpath("//button[@id = 'button-submit-ci']"));
    }
}
