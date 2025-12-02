package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-topbar-header-title']")
    WebElement dashboardText;

    public String getDashboardText(){
        return getTextFromElement(dashboardText);
    }

}
