package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║                        LoginPage                            ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║  Represents the Login page of the Banking Portal.           ║
 * ║                                                             ║
 * ║  Elements:                                                  ║
 * ║   • Username text field                                     ║
 * ║   • Password text field                                     ║
 * ║   • Login button                                            ║
 * ║   • Error message label                                     ║
 * ║                                                             ║
 * ║  Actions:                                                   ║
 * ║   • enterUsername()   – types into username field            ║
 * ║   • enterPassword()   – types into password field           ║
 * ║   • clickLogin()      – submits the login form              ║
 * ║   • login()           – performs complete login flow         ║
 * ║   • getErrorMessage() – retrieves login error text          ║
 * ║   • getPageTitle()    – returns the page title              ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class LoginPage {

    // ── WebDriver instance passed from the test/base class ──
    private WebDriver driver;

    // ═══════════════════════════════════════════════════════
    //  PAGE ELEMENTS  –  located via @FindBy (PageFactory)
    // ═══════════════════════════════════════════════════════

    /** Username input field (name="uid") */
    @FindBy(name = "uid")
    private WebElement usernameField;

    /** Password input field (name="password") */
    @FindBy(name = "password")
    private WebElement passwordField;

    /** Login / Submit button (name="btnLogin") */
    @FindBy(name = "btnLogin")
    private WebElement loginButton;

    /** Reset button to clear form fields */
    @FindBy(name = "btnReset")
    private WebElement resetButton;

    // ═══════════════════════════════════════════════════════
    //  CONSTRUCTOR  –  initialises PageFactory elements
    // ═══════════════════════════════════════════════════════

    /**
     * Constructor.
     * PageFactory.initElements() scans the class for @FindBy annotations
     * and creates lazy proxies so each WebElement is located only when
     * it is first accessed.
     *
     * @param driver the WebDriver instance from BaseClass
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ═══════════════════════════════════════════════════════
    //  PAGE ACTIONS  –  reusable methods for test steps
    // ═══════════════════════════════════════════════════════

    /**
     * Types the given username into the username field.
     *
     * @param username the user ID to enter
     */
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Types the given password into the password field.
     *
     * @param password the password to enter
     */
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Clicks the Login button to submit the credentials.
     */
    public void clickLogin() {
        loginButton.click();
    }

    /**
     * Clicks the Reset button to clear the form.
     */
    public void clickReset() {
        resetButton.click();
    }

    /**
     * Convenience method: performs a complete login in one call.
     * Enters username, password, and clicks Login.
     *
     * @param username the user ID
     * @param password the password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Returns the title of the current page.
     * Useful for assertions to verify successful navigation.
     *
     * @return the page title string
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Checks if the Login button is displayed on the page.
     *
     * @return true if the login button is visible
     */
    public boolean isLoginPageDisplayed() {
        return loginButton.isDisplayed();
    }
}
