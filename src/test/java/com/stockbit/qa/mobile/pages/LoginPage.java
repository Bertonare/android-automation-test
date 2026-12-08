package com.stockbit.qa.mobile.pages;

import org.openqa.selenium.By;

/**
 * Page Object for the Login screen including preset credential shortcuts and validation errors.
 */
public class LoginPage extends BasePage {

    private final By loginTitle = byId("loginTV");
    private final By usernameInput = byId("nameET");
    private final By passwordInput = byId("passwordET");
    private final By loginButton = byId("loginBtn");
    private final By usernameErrorText = byId("nameErrorTV");
    private final By passwordErrorText = byId("passwordErrorTV");
    private final By presetStandardUser = byId("username1TV");
    private final By presetLockedUser = byId("username2TV");

    public boolean isAtLoginScreen() {
        return isDisplayed(loginTitle);
    }

    public void login(String username, String password) {
        if (username != null) {
            type(usernameInput, username);
        }
        if (password != null) {
            type(passwordInput, password);
        }
        hideKeyboardIfPresent();
        click(loginButton);
    }

    public void loginWithPresetStandardUser() {
        scrollToId("username1TV");
        click(presetStandardUser);
        scrollToId("loginBtn");
        click(loginButton);
    }

    public void loginWithPresetLockedUser() {
        scrollToId("username2TV");
        click(presetLockedUser);
        scrollToId("loginBtn");
        click(loginButton);
    }

    public String getUsernameError() {
        return getText(usernameErrorText);
    }

    public String getPasswordError() {
        return getText(passwordErrorText);
    }
}
