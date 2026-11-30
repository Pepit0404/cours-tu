package fr.kevin.moment_jeux.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest {
    @Test
    public void testLoginPageDisplayed() {
        driver.get(BASE_URL + "/login");

        assertEquals("Se connecter", driver.getTitle());
    }

    @Test
    public void testGamesPageRedirectsToLogin() {
        driver.get(BASE_URL + "/jeu");

        assertEquals(BASE_URL + "/login", driver.getCurrentUrl());
    }

    @Test
    public void testNavigateBackToLogin() {
        driver.get(BASE_URL + "/login");

        WebElement link = driver.findElement(By.linkText("S'inscrire"));
        link.click();

        driver.navigate().back();
        assertEquals(BASE_URL + "/login", driver.getCurrentUrl());

        driver.navigate().forward();
        assertEquals(BASE_URL + "/inscription", driver.getCurrentUrl());
    }

    @Test
    public void testLoginFormElements() {
        driver.get(BASE_URL + "/login");

        WebElement pseudo = driver.findElement(By.name("username"));
        assertEquals("Pseudo ou email", pseudo.getAttribute("placeholder"));

        WebElement password = driver.findElement(By.name("password"));
        assertEquals("password", password.getAttribute("type"));

        WebElement head = driver.findElement(By.className("form-heading"));
        assertEquals("h1", head.getTagName());

        WebElement register = driver.findElement(By.cssSelector("form h4 a"));
        assertEquals("S'inscrire", register.getText());
    }
}
