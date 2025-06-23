package pageobjects.base;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.openqa.selenium.support.PageFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class AbstractPageFactory {

    protected GlobalManager globalManager;

    @Autowired
    public AbstractPageFactory(GlobalManager globalManager) {
        this.globalManager = globalManager;
        PageFactory.initElements(globalManager.driver, this);
    }

    protected boolean isDesktop() {
        return globalManager.display == DisplayType.DESKTOP;
    }

    protected boolean isMobile() {
        return globalManager.display == DisplayType.MOBILE;
    }

    public void reload() {
        PageFactory.initElements(globalManager.driver, this);
    }
}
