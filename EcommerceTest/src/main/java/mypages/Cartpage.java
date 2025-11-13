package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Cartpage {
    private WebDriver driver;

    private By termsCheckbox = By.id("termsofservice");
    private By checkoutBtn = By.id("checkout");

    public Cartpage(WebDriver driver) {
        this.driver = driver;
    }

    public void agreeTerms() {
        if (!driver.findElement(termsCheckbox).isSelected()) {
            driver.findElement(termsCheckbox).click();
        }
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
