package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║                      DashboardPage                          ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║  Represents the Manager Dashboard (home page after login).  ║
 * ║                                                             ║
 * ║  Elements:                                                  ║
 * ║   • Welcome message heading                                 ║
 * ║   • Manager ID label                                        ║
 * ║   • Navigation menu links                                   ║
 * ║                                                             ║
 * ║  Actions:                                                   ║
 * ║   • getWelcomeMessage()       – reads the welcome heading   ║
 * ║   • getManagerId()            – reads the manager ID        ║
 * ║   • navigateToFundTransfer()  – clicks Fund Transfer link   ║
 * ║   • navigateToMiniStatement() – clicks Mini Statement link  ║
 * ║   • isOnDashboard()           – verifies dashboard loaded   ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class DashboardPage {

    private WebDriver driver;

    // ═══════════════════════════════════════════════════════
    //  PAGE ELEMENTS
    // ═══════════════════════════════════════════════════════

    /** Welcome message displayed after successful login */
    @FindBy(css = "marquee.heading3")
    private WebElement welcomeMessage;

    /** Manager ID text shown on the dashboard */
    @FindBy(css = "tr.heading3 td")
    private WebElement managerId;

    /** "Fund Transfer" navigation link in the left menu */
    @FindBy(linkText = "Fund Transfer")
    private WebElement fundTransferLink;

    /** "Mini Statement" navigation link in the left menu */
    @FindBy(linkText = "Mini Statement")
    private WebElement miniStatementLink;

    /** "Customised Statement" navigation link */
    @FindBy(linkText = "Customised Statement")
    private WebElement customisedStatementLink;

    /** "Log out" link for ending the session */
    @FindBy(linkText = "Log out")
    private WebElement logoutLink;

    /** All navigation links in the left menu */
    @FindBy(css = "ul.menusubnav li a")
    private List<WebElement> menuLinks;

    // ═══════════════════════════════════════════════════════
    //  CONSTRUCTOR
    // ═══════════════════════════════════════════════════════

    /**
     * Initialises page elements via PageFactory.
     *
     * @param driver the WebDriver instance from BaseClass
     */
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ═══════════════════════════════════════════════════════
    //  PAGE ACTIONS
    // ═══════════════════════════════════════════════════════

    /**
     * Retrieves the welcome message text shown in the marquee.
     *
     * @return the welcome message string
     */
    public String getWelcomeMessage() {
        return welcomeMessage.getText();
    }

    /**
     * Retrieves the Manager ID displayed on the dashboard.
     *
     * @return manager ID text
     */
    public String getManagerId() {
        return managerId.getText();
    }

    /**
     * Clicks the "Fund Transfer" link to navigate to the
     * Fund Transfer page. Uses JavascriptExecutor to bypass ad overlays.
     */
    public void navigateToFundTransfer() {
        try {
            fundTransferLink.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            org.openqa.selenium.JavascriptExecutor jse = (org.openqa.selenium.JavascriptExecutor) driver;
            jse.executeScript("arguments[0].click();", fundTransferLink);
        }
    }

    /**
     * Clicks the "Mini Statement" link to navigate to the
     * Mini Statement page. Uses JavascriptExecutor to bypass ad overlays.
     */
    public void navigateToMiniStatement() {
        try {
            miniStatementLink.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            org.openqa.selenium.JavascriptExecutor jse = (org.openqa.selenium.JavascriptExecutor) driver;
            jse.executeScript("arguments[0].click();", miniStatementLink);
        }
    }

    /**
     * Clicks the "Customised Statement" link to navigate to the
     * Customised Statement page.
     */
    public void navigateToCustomisedStatement() {
        customisedStatementLink.click();
    }

    /**
     * Clicks the "Log out" link to end the current session.
     */
    public void logout() {
        logoutLink.click();
    }

    /**
     * Verifies that the dashboard page has loaded by checking
     * if the welcome message element is displayed.
     *
     * @return true if the dashboard is visible
     */
    public boolean isOnDashboard() {
        try {
            return welcomeMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Returns the page title (useful for assertions).
     *
     * @return the current page title string
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
}
