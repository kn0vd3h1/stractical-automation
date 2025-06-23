package pageobjects.my;

import enums.DisplayType;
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
public class CCProductPage extends AbstractPageFactory {
    private static final String APPLY_BTN_XPATH = "//div[@id='btn-apply-desktop']";
    private static final String APPLY_BTN_MOBILE_XPATH = "//div[@id='btn-apply-mobile']";

    @FindBy(how = How.XPATH, using = APPLY_BTN_XPATH)
    private WebElement applyNowBtn;
    @FindBy(how = How.XPATH, using = APPLY_BTN_MOBILE_XPATH)
    private WebElement applyNowBtnMobile;

    @FindBy(how = How.XPATH, using = APPLY_BTN_XPATH+"/a")
    private WebElement applyNowBtnLink;
    @FindBy(how = How.XPATH, using = APPLY_BTN_MOBILE_XPATH+"/a")
    private WebElement applyNowBtnLinkMobile;

    @FindBy(how = How.XPATH, using = "//div[@class='product-sticky-right']/a")
    public WebElement stickyApplyBtn;

    public CCProductPage(GlobalManager globalManager) {
        super(globalManager);
    }

    public WebElement getApplyNowBtn() {
        return globalManager.display == DisplayType.DESKTOP ? applyNowBtn : applyNowBtnMobile;
    }

    public WebElement getApplyNowBtnLink() {
        return globalManager.display == DisplayType.DESKTOP ? applyNowBtnLink : applyNowBtnLinkMobile;
    }
}
