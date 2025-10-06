package pages;

import baseClass.BaseTestSetUp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class registerPageClass extends BaseTestSetUp {
    By actuialResult = By.xpath("//*[text()=\"Account\"]");
    private WebDriver driver;
    private By myAccountField = By.xpath("//span[text()=\"My Account\"]");
    private By clickTheRegisterButtonField = By.xpath("//*[text()=\"Register\"]");
    private By firstNameField = By.id("input-firstname");
    private By lastNameField = By.id("input-lastname");
    private By emailFieldPlace = By.id("input-email");
    private By numberField = By.id("input-telephone");
    private By PasswordFied = By.id("input-password");
    private By ConformPasswordField = By.id("input-confirm");
    private By PrivatePaliesy = By.name("agree");
    private By ClickRegistration = By.xpath("//input[@type=\"submit\"]");

    public registerPageClass(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement myAccount() {
        return driver.findElement(myAccountField);

    }

    public WebElement clickRegisterBtton() {
        return driver.findElement(clickTheRegisterButtonField);
    }

    public WebElement firstName() {
        return driver.findElement(firstNameField);
    }

    public WebElement lastNAme() {
        return driver.findElement(lastNameField);
    }

    public WebElement email() {
        return driver.findElement(emailFieldPlace);
    }

    public WebElement number() {
        return driver.findElement(numberField);
    }

    public WebElement password() {
        return driver.findElement(PasswordFied);
    }

    public WebElement conformPassword() {
        return driver.findElement(ConformPasswordField);
    }

    public WebElement privatePOlicy() {
        return driver.findElement(PrivatePaliesy);
    }

    public WebElement clickRegistration() {
        return driver.findElement(ClickRegistration);
    }

    public WebElement result() {
        return driver.findElement(actuialResult);
    }


}

