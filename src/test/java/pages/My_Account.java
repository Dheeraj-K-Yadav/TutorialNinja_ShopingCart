package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class My_Account {
    WebDriver driver;
    private By my_Account = By.xpath("//a[text()=\"Account\"]");
    private By edit_Account = By.xpath("//a[normalize-space()='Edit your account information']");
    private By changePassword = By.xpath("//a[text()=\"Change your password\"]");
    private By modifyAddressBook = By.xpath("//a[text()=\"Modify your address book entries\"]");
    private By modifyWishList = By.xpath("//a[text()=\"Modify your wish list\"]");
    private By logout = By.xpath("//a[@class=\"list-group-item\"][text()=\"Logout\"]");
    public My_Account(WebDriver driver) {
        this.driver = driver;
    }

    public boolean my_Account() {
        return driver.findElement(my_Account).isDisplayed();
    }

    public boolean edit_Account() {
        return driver.findElement(edit_Account).isDisplayed();
    }

    public boolean changePassword() {
        return driver.findElement(changePassword).isDisplayed();
    }

    public boolean ModifyAddressBook() {
        return driver.findElement(modifyAddressBook).isDisplayed();
    }

    public boolean ModifyWishList() {
        return driver.findElement(modifyWishList).isDisplayed();
    }

    public boolean Logout() {
        return driver.findElement(logout).isDisplayed();
    }


}