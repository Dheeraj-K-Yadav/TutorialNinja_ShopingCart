package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPageClass;
import pages.My_Account;

public class AccountTest extends BaseTestSetUp {

    //private static final Logger log = LoggerFactory.getLogger(AccountTest.class);

    @Test
    public void validateMy_Account() throws InterruptedException {
        //login

        LoginPageClass login = new LoginPageClass(driver);
        login.MyAccountButton().click();
        login.loginAccountButton().click();
        login.UserField().sendKeys("dheerajyadav2050@gmail.com");
        login.PasswordField().sendKeys("123456");
        login.submitButton().click();


        Thread.sleep(5000);


//accountPage Cheack

        My_Account account = new My_Account(driver);
        Assert.assertTrue(account.my_Account(), "Account link not displayed");
        Assert.assertTrue(account.edit_Account(), "EditAccount link not displayed");
        Assert.assertTrue(account.changePassword(), " Change Account link not displayed");
        Assert.assertTrue(account.ModifyAddressBook(), " My address link not displayed");
        Assert.assertTrue(account.ModifyWishList(), " ModifyWishList link not displayed");
        Assert.assertTrue(account.Logout(), " Account logout link not displayed");
        ;


    }


}
