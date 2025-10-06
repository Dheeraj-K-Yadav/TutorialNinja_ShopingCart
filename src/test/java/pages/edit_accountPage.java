package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class edit_accountPage {
    WebDriver driver;
    private By clickEdit = By.xpath("//a[text()=\"Edit your account information\"]");
    private By firstname = By.xpath("//input[@name=\"firstname\"]");
    private By lastName = By.xpath("//input[@name=\"lastname\"]");
    private By submit = By.xpath("//input[@type=\"submit\"]");
    private By configMsg = By.xpath("//div[@class=\"alert alert-success alert-dismissible\"]");
    public edit_accountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void editAccount(String fName, String sname) {
        driver.findElement(clickEdit).click();
        driver.findElement(firstname).clear();
        driver.findElement(firstname).sendKeys(fName);
        driver.findElement(lastName).click();
        driver.findElement(lastName).sendKeys(sname);
        driver.findElement(submit).click();

    }

    public String configMsg() {
        return driver.findElement(configMsg).getText();

    }


}
