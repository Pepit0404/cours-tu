package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // TODO
    protected HomePage open() {
        goTo(BASE_URL);
        return this;
    }
}
