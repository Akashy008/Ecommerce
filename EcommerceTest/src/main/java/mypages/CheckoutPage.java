package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {

    private WebDriver driver;

    private By firstName = By.id("BillingNewAddress_FirstName");
    private By lastName = By.id("BillingNewAddress_LastName");
    private By email = By.id("BillingNewAddress_Email");
    private By country = By.id("BillingNewAddress_CountryId");
    private By city = By.id("BillingNewAddress_City");
    private By address1 = By.id("BillingNewAddress_Address1");
    private By zip = By.id("BillingNewAddress_ZipPostalCode");
    private By phone = By.id("BillingNewAddress_PhoneNumber");
    private By continueBilling = By.cssSelector("#billing-buttons-container .new-address-next-step-button");

    private By continueShipping = By.cssSelector(".shipping-method-next-step-button");
    private By continuePaymentMethod = By.cssSelector(".payment-method-next-step-button");
    private By continuePaymentInfo = By.cssSelector(".payment-info-next-step-button");
    private By confirmOrder = By.cssSelector(".confirm-order-next-step-button");

    private By orderSuccessMsg = By.cssSelector(".section.order-completed .title");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillBilling(String fName, String lName, String mail) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(fName);

        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(lName);

        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);

        new Select(driver.findElement(country)).selectByVisibleText("India");

        driver.findElement(city).sendKeys("Delhi");
        driver.findElement(address1).sendKeys("House 101");
        driver.findElement(zip).sendKeys("110001");
        driver.findElement(phone).sendKeys("9999999999");

        driver.findElement(continueBilling).click();
    }

    public String getOrderSuccessMessage() {
        return driver.findElement(orderSuccessMsg).getText().trim();
    }
}
