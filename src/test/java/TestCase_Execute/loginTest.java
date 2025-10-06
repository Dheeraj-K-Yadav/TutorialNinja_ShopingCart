package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPageClass;

public class loginTest extends BaseTestSetUp {
    @Test
    public void ValidLoginTest() throws InterruptedException {
        LoginPageClass getlogin = new LoginPageClass(driver);
        getlogin.MyAccountButton().click();
        getlogin.loginAccountButton().click();
        getlogin.UserField().clear();
        getlogin.PasswordField().clear();
        Thread.sleep(5000);
        getlogin.UserField().sendKeys("dheerajyadav2050@gmail.com");
        getlogin.PasswordField().sendKeys("123456");

        Thread.sleep(5000);

        getlogin.submitButton().click();
        String AcutialResult = getlogin.actuialResult().getText();
        String axcpetedResult = "Account";
        Assert.assertEquals(AcutialResult, axcpetedResult);
    }

}
