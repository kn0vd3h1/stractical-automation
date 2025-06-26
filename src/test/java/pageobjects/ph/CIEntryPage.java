package pageobjects.ph;

import globalmanagers.GlobalManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;
import utils.SeleniumUtil;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;
import static org.testng.Assert.assertNotEquals;

@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CIEntryPage extends AbstractPageFactory {

    @FindBy(how = How.XPATH, using = "//div[@id='partners-dynamic-car-insurance']")
    private WebElement topInsuranceCompaniesWrapper;

    @FindBy(how = How.XPATH, using = "//div[@id='partners-dynamic-car-insurance']//div[@class='owl-item']")
    private List<WebElement> topInsuranceCompanies;

    @Autowired
    private SeleniumUtil seleniumUtil;

    public CIEntryPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getAnyTopInsuranceCompanies() {
        seleniumUtil.waitUntilChildElementVisible(topInsuranceCompaniesWrapper, By.xpath(".//div[@class='owl-item']"));
        assertNotEquals(0, topInsuranceCompanies.size());
        return topInsuranceCompanies.get(0).findElement(By.tagName("a"));
    }
}
