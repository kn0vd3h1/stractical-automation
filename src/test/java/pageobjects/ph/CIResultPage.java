package pageobjects.ph;

import globalmanagers.GlobalManager;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import pageobjects.base.AbstractPageFactory;

import java.util.List;

import static io.cucumber.spring.CucumberTestContext.SCOPE_CUCUMBER_GLUE;

@Slf4j
@Component
@Scope(SCOPE_CUCUMBER_GLUE)
public class CIResultPage extends AbstractPageFactory {
    @FindBy(how = How.ID, using = "list-data")
    public WebElement listContainer;

    @FindBy(how = How.XPATH, using = "//div[@id='list-data']/child::*")
    public List<WebElement> listItems;

    @FindBy(how = How.XPATH, using = "//i[@class='fa fa-filter']")
    public WebElement mobileFilterIcon;

    @FindBy(how = How.XPATH, using = "//div[@id='filter']//div[@class='modal-body']")
    public WebElement mobileFilterView;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-warning btn-main btn-lg detail_filter_btn']")
    public WebElement mobileFilterViewFilterBtn;

    @FindBy(how = How.XPATH, using = "//button[@class='btn btn-warning btn-lg btn-apply-notfound-ci']")
    public WebElement emptyResultApplyBtn;

    public CIResultPage(GlobalManager globalManager) {
        super(globalManager);
    }
}
