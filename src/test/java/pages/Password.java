package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Password {
    WebDriver driver;
    private By navigateToChangePassord = By.linkText("Change your password");
    private By changePassword = By.xpath("//input[@id=\"input-password\"]");
    private By conformChangePassword = By.xpath("//input[@name='confirm']");
    private By clickOK = By.xpath("//input[@value=\"Continue\"]");
    private By conformation = By.xpath("//div[contains(text(),'Success: Your password has been successfully updat')]");
    public Password(WebDriver driver) {
        this.driver = driver;
    }

    public void navigteToChangePassword() {
        driver.findElement(navigateToChangePassord).click();
    }

    public void changePasswordField(String passord) {
        driver.findElement(changePassword).sendKeys(passord);
    }

    public void ConformchangePasswordField(String passord) {
        driver.findElement(conformChangePassword).sendKeys(passord);
    }

    public void clickOk() {
        driver.findElement(clickOK).click();
    }

    public String conformation() {
        return driver.findElement(conformation).getText();
    }


}
