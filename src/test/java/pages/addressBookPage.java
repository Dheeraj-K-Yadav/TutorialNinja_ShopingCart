package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class addressBookPage {
    WebDriver driver;
    ///add new address_______________________________________________________________________________________
    By addAddressButton = By.xpath("//a[text()=\"New Address\"]");
    By firstNameAB = By.id("input-firstname");
    By lastNameAB = By.xpath("//input[@id=\"input-lastname\"]");
    By compnyNameAB = By.id("input-company");
    By address1AB = By.id("input-address-1");
    By address2AB = By.id("input-address-2");
    By cityAB = By.id("input-city");
    By postalCodeAB = By.id("input-postcode");
    By contryAB = By.id("input-country");
    By stateAB = By.id("input-zone");
    By submitButtonAB = By.xpath("//input[@type=\"submit\"]");
    private By navigateToBookPag = By.xpath("//a[text()=\"Modify your address book entries\"]");
    private By addresss = By.xpath("//div[@class=\"table-responsive\"]");
    public addressBookPage(WebDriver driver) {
        this.driver = driver;
    }


//method____________________________________________________________________________

    public void navigate() {
        driver.findElement(navigateToBookPag).click();
    }

    public void findAddresss(String msg) {
        boolean addressFound = false;
        List<WebElement> addresses = driver.findElements(addresss);
        for (WebElement addr : addresses) {

            if (addr.getText().contains(msg)) {
                addressFound = true;
                break;

            }
        }
        if (addressFound) {
            System.out.println("found....\n" + msg);
        } else {
            System.out.println("not found");
        }

    }


    //add new address method______________________________________________________________

    public void addNewAddress(String firstName, String lastName, String compnyName, String address1, String address2, String city, String postalCode, String contryName, String stateName) {

        driver.findElement(addAddressButton).click();
        driver.findElement(firstNameAB).sendKeys(firstName);
        driver.findElement(lastNameAB).sendKeys(lastName);
        driver.findElement(compnyNameAB).sendKeys(compnyName);
        driver.findElement(address1AB).sendKeys(address1);
        driver.findElement(address2AB).sendKeys(address2);
        driver.findElement(cityAB).sendKeys(city);
        driver.findElement(postalCodeAB).sendKeys(postalCode);
        //
        driver.findElement(contryAB).sendKeys(contryName);
        driver.findElement(stateAB).sendKeys(stateName);
        driver.findElement(submitButtonAB).click();
    }
}
