package pageobjects.base;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.springframework.beans.factory.annotation.Autowired;
import stepdefinitions.base.BaseSteps;
import utils.SeleniumUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.Assert.assertNotNull;

public abstract class HomePageView {
    @Autowired
    protected SeleniumUtil seleniumUtil;
    @Autowired
    protected GlobalManager globalManager;

    public void setSeleniumUtil(SeleniumUtil seleniumUtil) {
        this.seleniumUtil = seleniumUtil;
    }

    public void setGlobalManager(GlobalManager globalManager) {
        this.globalManager = globalManager;
    }

    public abstract void clickOnCtaBtn(BaseSteps.CTAType ctaType, WebDriver driver);

    public abstract void hoverNavBarMenu(String navbarMenu);

    //general implementation of click CTA button
    protected void clickCtaBtn(WebElement ctaBtn, WebDriver driver) {
        assertNotNull(ctaBtn);
        seleniumUtil.waitUntilElementVisible(ctaBtn);

        if (globalManager.display == DisplayType.MOBILE) {
//            String scrollElementIntoMiddle = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
//                    + "var elementTop = arguments[0].getBoundingClientRect().top;"
//                    + "window.scrollBy(0, elementTop-(viewPortHeight/2));";
//            JavascriptExecutor jse2 = (JavascriptExecutor)driver;
//            jse2.executeScript(scrollElementIntoMiddle, ctaBtn);
//            if (seleniumUtil.elementExist(By.xpath("//nav[1]/div[@class='container-fluid']/a[1]/img[1]")))
//                seleniumUtil.scrollElementToBelowElement(ctaBtn,
//                        globalManager.driver.findElement(By.xpath("//nav[1]/div[@class='container-fluid']/a[1]/img[1]")));
//            else
//                seleniumUtil.scrollElementToBelowElement(ctaBtn,
//                    globalManager.driver.findElement(By.className("navbar-header")));
            seleniumUtil.scrollIntoElement(ctaBtn);
        }
        seleniumUtil.clickElement(ctaBtn);
    }
}
