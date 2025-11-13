package mytests;

import mypages.Cartpage;
import mypages.CheckoutPage;
import mypages.HomePage;
import mypages.RegisterPage;
import mypages.LoginPage;
import myutils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ECommerceUITest extends BaseClass {

    private static String firstUserEmail;
    private static String firstUserPassword;

    @DataProvider(name = "userData")
    public Object[][] userData() {
        long ts = System.currentTimeMillis();
        String e1 = "usera" + ts + "@mail.com";
        String e2 = "userb" + ts + "2@mail.com";
        String pass = "Test@1234";
        return new Object[][]{
                {"male", "John", "Doe", "10", "May", "1995", e1, pass},
                {"female", "Anna", "Smith", "12", "June", "1990", e2, pass}
        };
    }

    @Test(dataProvider = "userData", groups = "UI", priority = 1)
    public void testRegistration(String gender, String fName, String lName, String day, String month, String year, String email, String pass) {
        HomePage home = new HomePage(driver);
        home.goToRegister();

        RegisterPage reg = new RegisterPage(driver);
        reg.selectGender(gender);
        reg.enterName(fName, lName);
        reg.selectDOB(day, month, year);
        reg.enterCredentials(email, pass);
        reg.clickRegister();

        String msg = reg.getSuccessMessage();
        Assert.assertEquals(msg, "Your registration completed");

        if (firstUserEmail == null) {
            firstUserEmail = email;
            firstUserPassword = pass;
        }
    }

    @Test(groups = "UI", priority = 2)
    public void testLoginSearchAndCheckout() {

        HomePage home = new HomePage(driver);
        home.goToLogin();

        LoginPage login = new LoginPage(driver);
        login.login(firstUserEmail, firstUserPassword);
        Assert.assertTrue(login.isLogoutVisible());

        home.searchProduct("Apple MacBook");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-item")));

        driver.get("https://demo.nopcommerce.com/");

        home.hoverComputersAndClickNotebooks();
        wait.until(ExpectedConditions.titleContains("Notebooks"));

        driver.findElement(By.cssSelector(".product-item .product-title a")).click();

        driver.findElement(By.id("add-to-cart-button-4")).click();

        driver.findElement(By.cssSelector("a[href='/cart'] .cart-label")).click();

        Cartpage cart = new Cartpage(driver);
        cart.agreeTerms();
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("BillingNewAddress_FirstName")));
        checkout.fillBilling("John", "Doe", firstUserEmail);

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".shipping-method-next-step-button"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".payment-method-next-step-button"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".payment-info-next-step-button"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".confirm-order-next-step-button"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".section.order-completed .title")
        ));

        String finalMsg = checkout.getOrderSuccessMessage();
        Assert.assertEquals(finalMsg, "Your order has been successfully processed!");
    }
}
