package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPageClass;
import pages.edit_accountPage;

public class edit_AccountTest extends BaseTestSetUp {

    private static final Logger log = LoggerFactory.getLogger(edit_AccountTest.class);

    @Test
    public void editAccount() {
        LoginPageClass login = new LoginPageClass(driver);
        login.MyAccountButton().click();
        login.loginAccountButton().click();
        login.UserField().sendKeys("dheerajyadav2050@gmail.com");
        login.PasswordField().sendKeys("123456");
        login.submitButton().click();


        edit_accountPage accountTest = new edit_accountPage(driver);
        accountTest.editAccount("neeraj", "Raj");
        String msg = accountTest.configMsg();
        Assert.assertTrue(msg.contains("success"), "edit Account faild");
        System.out.println(msg);


    }
}
