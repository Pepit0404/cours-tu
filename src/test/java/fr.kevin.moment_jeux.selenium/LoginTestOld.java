package fr.kevin.moment_jeux.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTestOld extends BaseTestOld {
    // @Test
    public void testLoginPageDisplayed() {
        driver.get(BASE_URL + "/login");

        assertEquals("Se connecter", driver.getTitle());
    }

    // @Test
    public void testGamesPageRedirectsToLogin() {
        driver.get(BASE_URL + "/jeu");

        assertEquals(BASE_URL + "/login", driver.getCurrentUrl());
    }

    // @Test
    public void testNavigateBackToLogin() {
        driver.get(BASE_URL + "/login");

        WebElement link = this.waiUntil(By.linkText("S'inscrire"));
        link.click();

        driver.navigate().back();
        assertEquals(BASE_URL + "/login", driver.getCurrentUrl());

        driver.navigate().forward();
        assertEquals(BASE_URL + "/inscription", driver.getCurrentUrl());
    }

    // @Test
    public void testLoginFormElements() {
        driver.get(BASE_URL + "/login");

        WebElement pseudo = this.waiUntil(By.name("username"));
        assertEquals("Pseudo ou email", pseudo.getAttribute("placeholder"));

        WebElement password = this.waiUntil(By.name("password"));
        assertEquals("password", password.getAttribute("type"));

        WebElement head = this.waiUntil(By.className("form-heading"));
        assertEquals("h1", head.getTagName());

        WebElement register = this.waiUntil(By.cssSelector("form h4 a"));
        assertEquals("S'inscrire", register.getText());
    }

    // @Test
    public void testLoginAsGamer() {
        this.login("jacklynhyde", "123");

        assertEquals("Avis", driver.getTitle());
    }

    // @Test
    public void testLoginWithEmail() {
        driver.get(BASE_URL + "/login");

        this.login("admin@gmail.com", "123", true);

        assertEquals("Avis", driver.getTitle());
    }

    // @Test
    public void testLoginWithWrongPassword() {
        driver.get(BASE_URL + "/login");

        this.login("admin", "nope", false);
        this.waiUntil(By.cssSelector("form button[type='submit']")).click();
        WebElement errorMsg = this.waiUntil(By.cssSelector("form p.invalid-feedback"));

        assertEquals("Identifiants sont incorrects !", errorMsg.getText());
    }

    // @Test
    void testLoginEnter() {
        this.login("admin", "123", false);

        WebElement password = this.waiUntil(By.name("password"));
        password.sendKeys(Keys.ENTER);

        assertEquals("Avis", driver.getTitle());
    }

    // @Test
    void testLoginButton() {
        this.login("admin", "123", false);

        WebElement connect = this.waiUntil(By.cssSelector("form button[type='submit']"));
        connect.click();

        assertEquals("Avis", driver.getTitle());
    }
}
