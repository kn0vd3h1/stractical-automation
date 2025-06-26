package pageobjects.base;

import enums.DisplayType;
import globalmanagers.GlobalManager;
import org.springframework.beans.factory.annotation.Autowired;
import stepdefinitions.base.BaseSteps;
import utils.SeleniumUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// =================================================================
// PERUBAHAN UTAMA: Mengganti import JUnit ke TestNG Assertions
// Hapus import JUnit:
// import static org.testng.Assert.assertNotNull;

// Tambahkan import TestNG:
import static org.testng.Assert.assertNotNull;
// =================================================================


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
        // Pemanggilan assertNotNull sekarang menggunakan versi TestNG
        assertNotNull(ctaBtn);
        seleniumUtil.waitUntilElementVisible(ctaBtn);

        if (globalManager.display == DisplayType.MOBILE) {
            // Kode scroll yang sudah ada bisa dipertahankan
            seleniumUtil.scrollIntoElement(ctaBtn);
        }
        seleniumUtil.clickElement(ctaBtn);
    }
}
