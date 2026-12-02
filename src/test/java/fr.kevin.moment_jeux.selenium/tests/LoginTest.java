package fr.kevin.moment_jeux.selenium.tests;

import fr.kevin.moment_jeux.correction.pages.GameListPage;
import fr.kevin.moment_jeux.correction.pages.GamePage;
import fr.kevin.moment_jeux.correction.pages.LoginPage;
import fr.kevin.moment_jeux.correction.pages.RegisterPage;
import fr.kevin.moment_jeux.correction.tests.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Authentification")
@ExtendWith(AllureJunit5.class)
public class LoginTest extends BaseTest {

    @Test // 1.2
    @Story("Consulter la page de connexion")
    @Description("Affiche la page de connexion")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginPageIsDisplayed() {
        String title = new LoginPage(driver)
                .open()
                .getPageTitle();

        assertEquals("Se connecter", title);
    }

    @Test // 1.3
    @Story("Accéder aux jeux après authentification")
    @Description("Redirige vers la connexion lorsqu'un visiteur ouvre la liste des jeux")
    @Severity(SeverityLevel.NORMAL)
    public void testGamesPageRedirectsToLogin() {
        new GameListPage(driver).open();

        assertTrue(new LoginPage(driver).isDisplayed());
    }

    @Test // 1.4
    @Story("Naviguer entre connexion et inscription")
    @Description("Permet de naviguer entre les pages connexion et inscription avec l'historique du navigateur")
    @Severity(SeverityLevel.MINOR)
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.isExpectedUrl("login"));

        rp.forward();
        assertTrue(rp.isExpectedUrl("inscription"));
    }

    @Test // 2.1
    @Story("Consulter les éléments du formulaire de connexion")
    @Description("Vérifie les champs et les éléments de navigation du formulaire de connexion")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginFormElements() {
        LoginPage loginPage = Allure.step("Ouvrir la page de connexion",
                () -> new LoginPage(driver).open());

        Allure.step("Vérifier les éléments du formulaire", () -> {
            assertEquals("Pseudo ou email", loginPage.getUsernamePlaceholder());
            assertEquals("password", loginPage.getPasswordFieldType());
            assertEquals("Se connecter", loginPage.getHeading());
            assertTrue(loginPage.hasRegisterLink());
        });
    }

    @Test // 3.2
    @Story("S'authentifier avec un pseudo")
    @Description("Connecte un joueur avec son pseudo")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("jacklynhyde"));
    }

    @Test // 3.3
    @Story("S'authentifier avec une adresse e-mail")
    @Description("Se connecte en admin")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    @Story("Refuser une authentification invalide")
    @Description("Refuse une connexion avec un mot de passe incorrect")
    @Severity(SeverityLevel.NORMAL)
    public void testLoginWithWrongPassword() {
        LoginPage loginPage = Allure.step("Ouvrir la page de connexion",
                () -> new LoginPage(driver).open());

        Allure.step("Soumettre un mot de passe incorrect", () ->
                loginPage.loginExpectingError("admin", "12345"));

        Allure.step("Vérifier que l'accès est refusé", () -> {
            assertTrue(loginPage.isExpectedUrl("error"));
            assertTrue(loginPage.getErrorMessage().contains("Identifiants sont incorrects !"));
        });
    }

    @Test // 3.6
    @Story("Se déconnecter")
    @Description("Déconnecte l'utilisateur et revient à la page de connexion")
    @Severity(SeverityLevel.NORMAL)
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .logout();

        assertTrue(lp.isDisplayed());
    }

}
