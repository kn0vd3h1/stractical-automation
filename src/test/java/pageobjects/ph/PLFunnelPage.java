package pageobjects.ph;

import globalmanagers.GlobalManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Slf4j
@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class PLFunnelPage extends AbstractPageFactory {

    @FindBy(how = How.ID, using = "button-submit-loan")
    public WebElement plFunnelSubmitButton;

    @FindBy(how = How.ID, using = "loan-amount")
    public WebElement plFunnelLoanAmountField;

    @FindBy(how = How.XPATH, using = "//div[@class='panel-body']//a[.='Edit Your Details']")
    public WebElement plEditYourDetailLink;

    @FindBy(how = How.XPATH, using = "//div[@class='breadcrumb-header']//a[contains(.,'Filter')]")
    public WebElement plFilterIconMobile;

    @FindBy(how = How.XPATH, using = "//div[@id='filter']//a[.='Edit Your Details']")
    public WebElement plEditDetailsLinkMobile;


    public PLFunnelPage(GlobalManager globalManager) {super(globalManager);}
}
