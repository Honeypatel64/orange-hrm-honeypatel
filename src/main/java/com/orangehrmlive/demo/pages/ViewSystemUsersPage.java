package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class ViewSystemUsersPage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//h5[normalize-space()='System Users']")
    WebElement systemUserTag;

    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']")
    WebElement enterUsername;

    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-table-filter-area']//div[2]//div[1]//div[2]//div[1]//div[1]//div[1]")
    WebElement userRoleDropdown;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    WebElement employeeNameField;

    @CacheLookup
    @FindBy(xpath = "//div[4]//div[1]//div[2]//div[1]//div[1]//div[1]")
    WebElement statusDropdown;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Search']")
    WebElement searchButton;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Reset']")
    WebElement resetButton;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Add']")
    WebElement addButton;

    @CacheLookup
    @FindBy(id = "btnDelete")
    private WebElement deleteButton;

    @CacheLookup
    @FindBy(id = "checkBox")
    private WebElement checkBox;


    public void enterUsername(String username) {
        sendTextToElement(enterUsername, username);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }

    //    public void selectUserRole(String role) {
//        Select select = new Select(userRoleDropdown);
//        select.selectByVisibleText(role);
//    }
    public void selectUserRole(String role) {
        driver.findElement(By.xpath("//label[text()='User Role']/following::div[1]")).click();
        driver.findElement(By.xpath("//span[text()='" + role + "']")).click();
    }


    public void enterEmployeeName(String employeeName) {
        employeeNameField.clear();
        employeeNameField.sendKeys(employeeName);
    }

    //    public void selectStatus(String status) {
//        Select select = new Select(statusDropdown);
//        select.selectByVisibleText(status);
//    }
    public void selectStatus(String status) {
        driver.findElement(By.xpath("//label[text()='Status']/following::div[1]")).click();
        driver.findElement(By.xpath("//span[text()='" + status + "']")).click();
    }


    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickResetButton() {
        resetButton.click();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void clickDeleteButton() {
        deleteButton.click();
    }
    public void clickOnElement() {
        checkBox.click();
    }

    public String verifyUserInSearchResult() {
        String message = getTextFromElement(systemUserTag);
        //CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }

    public String verifyTextElement() {
        String message = getTextFromElement(systemUserTag);
        //CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }


}



