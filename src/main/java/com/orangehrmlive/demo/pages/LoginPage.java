package com.orangehrmlive.demo.pages;

import com.aventstack.extentreports.Status;
import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Utility {
    @CacheLookup
    @FindBy(name = "username")
    WebElement usernameField;

    @CacheLookup
    @FindBy(name = "password")
    WebElement passwordField;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton;

    @CacheLookup
    @FindBy(id = "logInPanelHeading")
    WebElement loginPanelText;

    @CacheLookup
    @FindBy(id = "welcome")
    WebElement welcomeMessage;



    //    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
    public void enterUsername(String userName) {
        sendTextToElement(usernameField, userName);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
        //CustomListeners.test.log(Status.PASS, "Enter Password " + password);
    }

    public void clickLoginButton() {
        clickOnElement(loginButton);
        //CustomListeners.test.log(Status.PASS, "Click on loginButton");

    }

    public String getLoginPanelText() {
        String message = getTextFromElement(loginPanelText);
        // CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }


    public String isWelcomeMessageDisplayed() {
        String message = getTextFromElement(welcomeMessage);
        //CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }
}
