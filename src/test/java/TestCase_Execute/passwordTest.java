package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPageClass;
import pages.Password;

public class passwordTest extends BaseTestSetUp {
    @Test
    public void changePassword() {

        //Navigate to the login page
        LoginPageClass login = new LoginPageClass(driver);
        login.MyAccountButton().click();
        login.loginAccountButton().click();
        login.UserField().sendKeys("dheerajyadav2050@gmail.com");
        login.PasswordField().sendKeys("1234567");
        login.submitButton().click();

        //change password
        Password password = new Password(driver);
        password.navigteToChangePassword();
        password.changePasswordField("1234567");
        password.ConformchangePasswordField("1234567");
        password.clickOk();
        String conformationMsg = password.conformation();
        String expectedMsg = "Success: Your password has been successfully updated.";

        System.out.println(conformationMsg);
        Assert.assertEquals(conformationMsg, expectedMsg);


    }

}
