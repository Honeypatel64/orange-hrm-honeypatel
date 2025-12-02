package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AddUserPage extends Utility {
    @CacheLookup
//    @FindBy(xpath = "//div[@class='oxd-grid-2 orangehrm-full-width-grid']//div[1]//div[1]//div[2]//div[1]//div[1]//div[1]")
//    WebElement userRoleDropdown;
    @FindBy(xpath = "//div[@class='oxd-select-text-input']")
    WebElement userRoleDropdown;

    @CacheLookup
    @FindBy(xpath = "//div[@role='listbox']//span[text()='Admin']")
    WebElement userRoleAdmin;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    WebElement employeeNameField;

    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-form-row']//div[@class='oxd-grid-2 orangehrm-full-width-grid']//div[@class='oxd-grid-item oxd-grid-item--gutters']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@class='oxd-input oxd-input--active']")
    WebElement userNameField;

    @CacheLookup
    @FindBy(xpath = "//label[text()='Status']/following::div[1]")
    WebElement statusDropdown;
//    @CacheLookup
//    @FindBy(xpath = "//div[3]//div[1]//div[2]//div[1]//div[1]//div[1]")
//    WebElement statusDropdown;

    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-grid-item oxd-grid-item--gutters user-password-cell']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@type='password']")
    WebElement passwordField;

    @CacheLookup
    @FindBy(xpath = "//div[@class='oxd-grid-item oxd-grid-item--gutters']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@type='password']")
    WebElement confirmPasswordField;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Save']")
    WebElement saveButton;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    WebElement cancelButton;






//    public void selectUserRole(String role) {
//        Select select = new Select(userRoleDropdown);
//        select.selectByVisibleText(role);
//    }
public void selectUserRole(String role) {
    userRoleDropdown.click();
    driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + role + "']")).click();
}
    public void enterEmployeeName(String employeeName) {
        sendTextToElement(employeeNameField, employeeName);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }
    public void enterUsername(String userName) {
        sendTextToElement(userNameField, userName);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }

    public void selectStatus(String status) {
        statusDropdown.click();
        driver.findElement(By.xpath("//div[@role='option']//span[text()='" + status + "']")).click();
    }


    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }
    public void enterConfirmPassword(String confirmPassword) {
        sendTextToElement(confirmPasswordField, confirmPassword);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }
    public void clickResetButton() {
        saveButton.click();
    }

    public void clickAddButton() {
        cancelButton.click();
    }

}
