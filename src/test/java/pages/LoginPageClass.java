package pages;

import baseClass.BaseTestSetUp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPageClass extends BaseTestSetUp {
    private WebDriver driver;
    private By myAccountField = By.xpath("//span[text()=\"My Account\"]");
    private By OpenLoginAccount = By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']");
    private By userName = By.id("input-email");
    private By Password = By.id("input-password");
    private By loginButton = By.xpath("//input[@value=\"Login\"]");
    private By conformation = By.xpath("//a[text()=\"Account\"]");

    //constructor
    public LoginPageClass(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement MyAccountButton() {
        return driver.findElement(myAccountField);
    }

    public WebElement loginAccountButton() {
        return driver.findElement(OpenLoginAccount);
    }

    public WebElement UserField() {
        return driver.findElement(userName);
    }

    public WebElement PasswordField() {
        return driver.findElement(Password);
    }

    public WebElement submitButton() {
        return driver.findElement(loginButton);
    }


    public WebElement actuialResult() {
        return driver.findElement(conformation);
    }


}
