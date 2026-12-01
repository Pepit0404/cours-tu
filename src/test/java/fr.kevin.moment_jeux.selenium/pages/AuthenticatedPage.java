package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class AuthenticatedPage extends BasePage{
    protected final By name = By.className("nav .col4 a.logged-user");
    protected final By logout = By.className("nav form button[type='submit']");

    public AuthenticatedPage(WebDriver driver) {
        super(driver);
    }

    protected String getLoggedUserName() {
        return driver.findElement(name).getText();
    }

    protected LoginPage logout() {
        driver.findElement(logout).click();
        return new LoginPage(driver);
    }

    protected ProfilePage openProfile() {
        driver.findElement(name).click();
        return new ProfilePage(driver);
    }
}
