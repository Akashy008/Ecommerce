package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By email = By.id("Email");
    private By password = By.id("Password");
    private By loginBtn = By.cssSelector("button.login-button");
    private By logoutLink = By.linkText("Log out");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String mail, String pass) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);

        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public boolean isLogoutVisible() {
        return driver.findElements(logoutLink).size() > 0;
    }
}
