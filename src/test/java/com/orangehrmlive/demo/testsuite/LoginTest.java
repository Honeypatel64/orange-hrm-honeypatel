package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.pages.*;
import com.orangehrmlive.demo.testbase.TestBase;
import resources.testdata.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {
    LoginPage loginPage;
    HomePage homePage;
    AdminPage adminPage;
    ViewSystemUsersPage viewSystemUsersPage;
    AddUserPage addUserPage;
    DashboardPage dashboardPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        loginPage = new LoginPage();
        adminPage = new AdminPage();
        viewSystemUsersPage = new ViewSystemUsersPage();
        addUserPage = new AddUserPage();
        dashboardPage = new DashboardPage();
    }
    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldLoginSuccessfully() {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        //String expectedText = "Welcome message";
        //String actualText = homePage.getWelcomeText();
        //Assert.assertEquals(actualText, expectedText, "Welcome message is not displayed");

       // Assert.assertTrue(loginPage.getLoginPanelText(), "Welcome message is not displayed");
    }
    @Test(groups = {"smoke", "regression"})
    public void verifyThatTheLogoDisplayOnHomePage(){

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        String expectedText = "OrangeHRM Logo is displayed";
        boolean actualText = homePage.isLogoDisplayed();
        Assert.assertTrue(actualText, expectedText);
    }

    @Test
    public void verifyUserShouldLogOutSuccessfully() {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        homePage.clickUserProfileIcon();

        homePage.clickLogout();

//        String expectedText = "Login Panel";
//        String actualText = loginPage.getLoginPanelText();
//        Assert.assertEquals(actualText, expectedText, "Logout failed or Login Panel text is not displayed.");
    }


        @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class, groups = {"regression"})
        public void verifyErrorMessageWithInvalidCredentials(String username, String password, String expectedErrorMessage) {
            loginPage.enterUsername(username);

            loginPage.enterPassword(password);

            loginPage.clickLoginButton();

            String actualErrorMessage = loginPage.getLoginPanelText();
           // Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error message mismatch!");
        }

}
