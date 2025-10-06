package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.registerPageClass;

public class RegisterTest extends BaseTestSetUp {

    @Test(priority = 1)
    public void userRegistrationValidCredeancial() {
        registerPageClass pageRegister = new registerPageClass(driver);
        pageRegister.myAccount().click();
        pageRegister.clickRegisterBtton().click();
        pageRegister.firstName().sendKeys("Dheeraj");
        pageRegister.lastNAme().sendKeys("Yadav");
        pageRegister.email().sendKeys("Dheerajyadav2050@gmail.com");
        pageRegister.password().sendKeys("12345");
        pageRegister.conformPassword().sendKeys("12345");
        pageRegister.privatePOlicy().click();
        pageRegister.clickRegistration();
        String auctualText = pageRegister.result().getText();
        String axpectedText = "Account";
        Assert.assertEquals(auctualText, axpectedText);
    }

    //    @Test(priority = 2)
    public void userRegistrationInValidCredincial() {

        registerPageClass pageRegister = new registerPageClass(driver);
        pageRegister.myAccount().click();
        pageRegister.clickRegisterBtton().click();
        pageRegister.firstName().sendKeys("Dheeraj");
        pageRegister.lastNAme().sendKeys("Yadav");
        pageRegister.email().sendKeys("");
        pageRegister.password().sendKeys("12345");
        pageRegister.conformPassword().sendKeys("12345");
        pageRegister.privatePOlicy().click();
        pageRegister.clickRegistration();
        String auctualText = pageRegister.result().getText();
        String axpectedText = "Account";
        Assert.assertEquals(auctualText, axpectedText);
    }

}


