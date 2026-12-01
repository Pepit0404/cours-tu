package fr.kevin.moment_jeux.selenium.pages;

import fr.kevin.moment_jeux.correction.pages.RegisterPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    protected final By login = By.name("username");
    protected final By password = By.name("password");
    protected final By loginButton = By.cssSelector("form button[type='submit']");
    protected final By signInButton = By.linkText("S'inscrire");
    protected final By errorMessage = By.cssSelector("form p.invalid-feedback");
    protected final By head = By.cssSelector("h1");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        goTo("/login");
        return this;
    }

    public HomePage loginAs(String username, String pwd) {
        type(login, username);
        type(password, pwd);
        click(loginButton);
        return new HomePage(driver);
    }

    public HomePage loginWithEnter(String username, String pwd) {
        type(login, username);
        type(password, pwd);
        type(password, Keys.ENTER);
        return new HomePage(driver);
    }

    public LoginPage loginExpectingError(String username, String pwd) {
        type(login, username);
        type(password, pwd);
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        WebElement field = waitVisible(errorMessage);
        return field.getText();
    }

    public String getHeading() {
        WebElement field = waitVisible(head);
        return field.getText();
    }

    // TODO
    public Boolean hasRegisterLink() {
        return true;
    }

    public RegisterPage register() {
        click(signInButton);
        return new RegisterPage(driver);
    }

    public Boolean isDisplayed() {
        return getPageTitle().equals("Se connecter");
    }
}
