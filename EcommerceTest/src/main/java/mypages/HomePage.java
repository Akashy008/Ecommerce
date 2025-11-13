package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    private WebDriver driver;

    private By registerLink = By.linkText("Register");
    private By loginLink = By.linkText("Log in");
    private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("button.search-box-button");
    private By computersMenu = By.xpath("//ul[@class='top-menu notmobile']//a[normalize-space()='Computers']");
    private By notebooksSubmenu = By.xpath("//ul[@class='top-menu notmobile']//a[normalize-space()='Notebooks']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToRegister() {
        driver.findElement(registerLink).click();
    }

    public void goToLogin() {
        driver.findElement(loginLink).click();
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public void hoverComputersAndClickNotebooks() {
        Actions actions = new Actions(driver);
        WebElement comp = driver.findElement(computersMenu);
        actions.moveToElement(comp).perform();
        driver.findElement(notebooksSubmenu).click();
    }
}
