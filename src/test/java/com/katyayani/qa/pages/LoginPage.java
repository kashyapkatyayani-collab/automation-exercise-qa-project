package com.katyayani.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By EMAIL = By.cssSelector("[data-qa='login-email']");
    private static final By PASSWORD = By.cssSelector("[data-qa='login-password']");
    private static final By LOGIN = By.cssSelector("[data-qa='login-button']");
    private static final By ERROR = By.cssSelector(".login-form form p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(BASE_URL + "/login");
        return this;
    }

    public LoginPage login(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(LOGIN);
        return this;
    }

    public String errorMessage() {
        return visible(ERROR).getText();
    }

    /** True when the browser itself blocks the form because the email is not valid. */
    public boolean emailIsRejectedByBrowser() {
        return Boolean.FALSE.equals(((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", visible(EMAIL)));
    }
}
