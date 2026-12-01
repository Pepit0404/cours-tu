package fr.kevin.moment_jeux.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseTestOld {
    protected static final String BASE_URL = "http://localhost:8081";
    protected WebDriver driver;
    protected WebDriverWait wait;

    // @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebElement waiUntil(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void login(String username, String password, Boolean connect) {
        driver.get(BASE_URL + "/login");

        WebElement pseudoInput = driver.findElement(By.name("username"));
        WebElement passwordInput = driver.findElement(By.name("password"));

        pseudoInput.sendKeys(username);
        passwordInput.sendKeys(password);

        if (connect) {
            passwordInput.sendKeys(Keys.ENTER);
        }
    }

    protected void login(String username, String password) {
        this.login(username, password, true);
    }
}