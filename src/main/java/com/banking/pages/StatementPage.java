package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║                       StatementPage                         ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║  Represents the Mini Statement / Customised Statement page  ║
 * ║  of the Banking Portal.                                     ║
 * ║                                                             ║
 * ║  Elements:                                                  ║
 * ║   • Account number input field                              ║
 * ║   • Submit button                                           ║
 * ║   • Statement result table                                  ║
 * ║   • Page heading                                            ║
 * ║                                                             ║
 * ║  Actions:                                                   ║
 * ║   • enterAccountNumber() – types the account number         ║
 * ║   • clickSubmit()         – submits the form                ║
 * ║   • viewStatement()      – enters account & submits         ║
 * ║   • getStatementRows()   – returns statement table rows     ║
 * ║   • getPageHeading()     – reads the page heading           ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class StatementPage {

    private WebDriver driver;

    // ═══════════════════════════════════════════════════════
    //  PAGE ELEMENTS
    // ═══════════════════════════════════════════════════════

    /** Account number input field */
    @FindBy(name = "accountno")
    private WebElement accountNumberField;

    /** Submit button to fetch the statement */
    @FindBy(name = "AccSubmit")
    private WebElement submitButton;

    /** Reset button to clear the form */
    @FindBy(name = "res")
    private WebElement resetButton;

    /** Page heading element to verify navigation */
    @FindBy(css = "p.heading3")
    private WebElement pageHeading;

    /** All rows in the statement result table (if displayed) */
    @FindBy(css = "table.table tbody tr")
    private List<WebElement> statementRows;

    /**
     * Minimum number of transactions input (Customised Statement page).
     * Only present on the Customised Statement form.
     */
    @FindBy(name = "amession")
    private WebElement minimumTransactionField;

    /**
     * Number of transactions input (Customised Statement page).
     * Only present on the Customised Statement form.
     */
    @FindBy(name = "numtransaction")
    private WebElement numberOfTransactionsField;

    // ═══════════════════════════════════════════════════════
    //  CONSTRUCTOR
    // ═══════════════════════════════════════════════════════

    /**
     * Initialises page elements via PageFactory.
     *
     * @param driver the WebDriver instance from BaseClass
     */
    public StatementPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ═══════════════════════════════════════════════════════
    //  PAGE ACTIONS
    // ═══════════════════════════════════════════════════════

    /**
     * Enters the account number for viewing the statement.
     *
     * @param accountNo the bank account number
     */
    public void enterAccountNumber(String accountNo) {
        accountNumberField.clear();
        accountNumberField.sendKeys(accountNo);
    }

    /**
     * Clicks the Submit button to fetch the account statement.
     */
    public void clickSubmit() {
        submitButton.click();
    }

    /**
     * Clicks the Reset button to clear the form.
     */
    public void clickReset() {
        resetButton.click();
    }

    /**
     * Convenience method: Enters an account number and submits
     * the form to view the statement in one call.
     *
     * @param accountNo the bank account number
     */
    public void viewStatement(String accountNo) {
        enterAccountNumber(accountNo);
        clickSubmit();
    }

    /**
     * Returns the page heading text to verify
     * that the Statement page has loaded.
     *
     * @return the heading text string
     */
    public String getPageHeading() {
        return pageHeading.getText();
    }

    /**
     * Returns the number of statement/transaction rows
     * in the result table.
     *
     * @return count of table rows
     */
    public int getStatementRowCount() {
        return statementRows.size();
    }

    /**
     * Returns all statement table row elements for further
     * inspection (e.g. reading transaction details).
     *
     * @return list of WebElements representing table rows
     */
    public List<WebElement> getStatementRows() {
        return statementRows;
    }

    /**
     * Returns the current page title.
     *
     * @return the page title string
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Verifies that the Statement page is displayed.
     *
     * @return true if the account number field is visible
     */
    public boolean isStatementPageDisplayed() {
        try {
            return accountNumberField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
