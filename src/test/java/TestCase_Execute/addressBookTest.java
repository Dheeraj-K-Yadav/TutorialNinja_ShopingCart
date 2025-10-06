package TestCase_Execute;

import baseClass.BaseTestSetUp;
import org.testng.annotations.Test;
import pages.LoginPageClass;
import pages.addressBookPage;


/// I'm checking the address book based of right address and wrong address and also print

public class addressBookTest extends BaseTestSetUp {
    @Test
    public void checkAddress() throws InterruptedException {
        LoginPageClass login = new LoginPageClass(driver);
        login.MyAccountButton().click();
        login.loginAccountButton().click();
        login.UserField().sendKeys("dheerajyadav2050@gmail.com");
        login.PasswordField().sendKeys("1234567");
        login.submitButton().click();

        //address method
        addressBookPage addressBookTest = new addressBookPage(driver);
        addressBookTest.navigate();
        Thread.sleep(4000);
        addressBookTest.findAddresss("neeraj yadav\n" +
                "neerajneeraj comny\n" +
                "maihar\n" +
                "maihar\n" +
                "maihar 123456\n" +
                "Madhya Pradesh\n" +
                "India");

    }
}
