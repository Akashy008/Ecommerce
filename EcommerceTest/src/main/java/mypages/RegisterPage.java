package mypages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

    private WebDriver driver;

    private By genderMale = By.id("gender-male");
    private By genderFemale = By.id("gender-female");
    private By firstName = By.id("FirstName");
    private By lastName = By.id("LastName");
    private By day = By.name("DateOfBirthDay");
    private By month = By.name("DateOfBirthMonth");
    private By year = By.name("DateOfBirthYear");
    private By email = By.id("Email");
    private By password = By.id("Password");
    private By confirmPassword = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");
    private By successMsg = By.cssSelector(".result");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) driver.findElement(genderMale).click();
        else driver.findElement(genderFemale).click();
    }

    public void enterName(String fName, String lName) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
    }

    public void selectDOB(String d, String m, String y) {
        new Select(driver.findElement(day)).selectByVisibleText(d);
        new Select(driver.findElement(month)).selectByVisibleText(m);
        new Select(driver.findElement(year)).selectByVisibleText(y);
    }

    public void enterCredentials(String mail, String pass) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText().trim();
    }
}
