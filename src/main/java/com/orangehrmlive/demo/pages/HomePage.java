package com.orangehrmlive.demo.pages;

import com.aventstack.extentreports.Status;
import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//img[@alt='client brand banner']")
    WebElement orangeHRMLogo;

    @CacheLookup
    @FindBy(xpath = "//li[1]//a[1]//span[1]")
    WebElement adminTab;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='PIM']")
    WebElement pimTab;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='Leave']")
    WebElement leaveTab;

    @CacheLookup
    @FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
    WebElement dashboardTab;

    @CacheLookup
    @FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
    WebElement welcomeText;

    public void clickUserProfileIcon() {
        driver.findElement(By.id("welcome")).click();  // Replace with actual locator
    }

    // Hover over Logout and click
    public void clickLogout() {
        WebElement logout = driver.findElement(By.xpath("//a[text()='Logout']")); // Replace if needed
        Actions actions = new Actions(driver);
        actions.moveToElement(logout).click().perform();
    }

    public void clickAdminTab() {
        clickOnElement(adminTab);
    }

    public void clickPIMTab() {
        clickOnElement(pimTab);
    }
    public void clickLeaveTab() {
        clickOnElement(leaveTab);
    }
    public void clickDashboardTab() {
        clickOnElement(dashboardTab);
    }
    public String getWelcomeText() {
        return getTextFromElement(welcomeText);
    }
    public boolean isLogoDisplayed() {
        return orangeHRMLogo.isDisplayed();
    }



}
