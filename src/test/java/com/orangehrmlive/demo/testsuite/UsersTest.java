package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.pages.*;
import com.orangehrmlive.demo.testbase.TestBase;
import resources.testdata.TestData;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UsersTest extends TestBase {

    LoginPage loginPage;
    HomePage homePage;
    AdminPage adminPage;
    ViewSystemUsersPage viewSystemUsersPage;
    AddUserPage addUserPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        loginPage = new LoginPage();
        adminPage = new AdminPage();
        viewSystemUsersPage = new ViewSystemUsersPage();
        addUserPage = new AddUserPage();
    }

    @Test(groups = {"sanity", "regression"})
    public void adminShouldAddUserSuccessfully() {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        homePage.clickAdminTab();

        String expectedText = "System Users";
        String actualText = viewSystemUsersPage.verifyUserInSearchResult();
        Assert.assertEquals(actualText, expectedText, "system users text not displayed");

        viewSystemUsersPage.clickAddButton();

//        String expectedText1 = "Add User";
//        String actualText1 = viewSystemUsersPage.verifyTextElement();
//        Assert.assertEquals(actualText1, expectedText1, "add users text not displayed");
        addUserPage.selectUserRole("Admin");
        addUserPage.enterEmployeeName("Ananya Dash");
       String username = "TestUser" + System.currentTimeMillis();
        addUserPage.enterUsername(username);
        addUserPage.selectStatus("Disabled");

        addUserPage.enterPassword("admin123456");
        addUserPage.enterConfirmPassword("admin123456");
        addUserPage.clickAddButton();

    }

    @Test(groups = {"smoke", "regression"})
    public void searchTheUserCreatedAndVerifyIt(){
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();
        homePage.clickAdminTab();

        Assert.assertEquals(viewSystemUsersPage.verifyTextElement(), "System Users");

        viewSystemUsersPage.enterUsername("TestUser");

        viewSystemUsersPage.selectUserRole("Admin");

        viewSystemUsersPage.selectStatus("Disabled");

        viewSystemUsersPage.clickSearchButton();


    }

    @Test(groups = "regression")
    public void verifyThatAdminShouldDeleteTheUserSuccessfully() {

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();


        homePage.clickAdminTab();


        Assert.assertEquals(viewSystemUsersPage.verifyTextElement(), "System Users");

        String username = "";
        viewSystemUsersPage.enterUsername(username);

        viewSystemUsersPage.selectUserRole("Admin");

        viewSystemUsersPage.selectStatus("Disabled");

        viewSystemUsersPage.clickSearchButton();

        viewSystemUsersPage.clickOnElement(By.xpath("//div[text()='" + username + "']/preceding-sibling::div//input[@type='checkbox']"));


        viewSystemUsersPage.clickDeleteButton();

        viewSystemUsersPage.clickResetButton();

       // Assert.assertEquals(viewSystemUsersPage.verifyTextElement(), "Successfully Deleted", "Delete success message not displayed");
    }
    @Test(dataProvider = "userSearchData",dataProviderClass = TestData.class, groups = {"regression"})
    public void searchTheUserAndVerifyTheMessageRecordFound(String userName, String userRole, String employeeName, String status) {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLoginButton();

        homePage.clickAdminTab();


        viewSystemUsersPage.enterUsername(userName);
        viewSystemUsersPage.selectUserRole(userRole);
        viewSystemUsersPage.enterEmployeeName(employeeName);
        viewSystemUsersPage.selectStatus(status);

        viewSystemUsersPage.clickSearchButton();

        String expectedMessage = "(1) Record Found";
        String actualMessage = viewSystemUsersPage.verifyTextElement();
       // Assert.assertEquals(actualMessage, expectedMessage, "Record Found message not displayed");

        By userRow = By.xpath("//div[@role='row']//div[text()='" + viewSystemUsersPage + "']");
       // Assert.assertTrue(viewSystemUsersPage.verifyThatElementIsDisplayed(userRow), "Username not found in search results");

        viewSystemUsersPage.clickResetButton();
    }


    }




