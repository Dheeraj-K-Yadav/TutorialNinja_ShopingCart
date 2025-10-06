package TestCase_Execute;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPageClass;

import java.time.Duration;

public class dami {


    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/");


        LoginPageClass login = new LoginPageClass(driver);
        login.MyAccountButton().click();
        login.loginAccountButton().click();
        login.UserField().sendKeys("dheerajyadav2050@gmail.com");
        login.PasswordField().sendKeys("1234567");
        login.submitButton().click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[text()=\"Modify your address book entries\"]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[text()=\"New Address\"]")).click();
        driver.findElement(By.id("input-firstname")).sendKeys("sonu");
        driver.findElement(By.xpath("//input[@id=\"input-lastname\"]")).sendKeys("yadav");
        driver.findElement(By.id("input-company")).sendKeys("sonu compny");
        driver.findElement(By.id("input-address-1")).sendKeys("gourakpur");
        driver.findElement(By.id("input-address-2")).sendKeys("gourakpur");
        driver.findElement(By.id("input-city")).sendKeys("gourakpur");
        driver.findElement(By.id("input-postcode")).sendKeys("123456");
        // driver.findElement(By.id("input-country"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Select select = new Select(driver.findElement(By.id("input-country")));
        select.selectByVisibleText("India");


        // driver.findElement(By.id("input-zone"));
        Select select1 = new Select(driver.findElement(By.id("input-zone")));
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        select1.selectByVisibleText("Madhya Pradesh");
        driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
        String msg = driver.findElement(By.xpath("//*[@class=\"alert alert-success alert-dismissible\"]")).getText();
        System.out.println(msg);


    }

}
