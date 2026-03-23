package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║                     FundTransferPage                        ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║  Represents the Fund Transfer page of the Banking Portal.  ║
 * ║                                                             ║
 * ║  Elements:                                                  ║
 * ║   • Payer account number field                              ║
 * ║   • Payee account number field                              ║
 * ║   • Transfer amount field                                   ║
 * ║   • Description field                                       ║
 * ║   • Submit & Reset buttons                                  ║
 * ║                                                             ║
 * ║  Actions:                                                   ║
 * ║   • enterPayerAccount()  – sets the source account          ║
 * ║   • enterPayeeAccount()  – sets the destination account     ║
 * ║   • enterAmount()        – sets the transfer amount         ║
 * ║   • enterDescription()   – adds a transfer description      ║
 * ║   • clickSubmit()        – submits the transfer form        ║
 * ║   • performFundTransfer()– executes the full transfer flow  ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class FundTransferPage {

    private WebDriver driver;

    // ═══════════════════════════════════════════════════════
    //  PAGE ELEMENTS
    // ═══════════════════════════════════════════════════════

    /** Payer (source) account number input field */
    @FindBy(name = "payersaccount")
    private WebElement payerAccountField;

    /** Payee (destination) account number input field */
    @FindBy(name = "payeeaccount")
    private WebElement payeeAccountField;

    /** Transfer amount input field */
    @FindBy(name = "ammount")
    private WebElement amountField;

    /** Description / remarks input field */
    @FindBy(name = "desc")
    private WebElement descriptionField;

    /** Submit button to execute the transfer */
    @FindBy(name = "AccSubmit")
    private WebElement submitButton;

    /** Reset button to clear the form */
    @FindBy(name = "res")
    private WebElement resetButton;

    /** Page heading to verify navigation */
    @FindBy(css = "p.heading3")
    private WebElement pageHeading;

    // ═══════════════════════════════════════════════════════
    //  CONSTRUCTOR
    // ═══════════════════════════════════════════════════════

    /**
     * Initialises page elements via PageFactory.
     *
     * @param driver the WebDriver instance from BaseClass
     */
    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ═══════════════════════════════════════════════════════
    //  PAGE ACTIONS
    // ═══════════════════════════════════════════════════════

    /**
     * Enters the payer (source) account number.
     *
     * @param accountNo the payer's account number
     */
    public void enterPayerAccount(String accountNo) {
        payerAccountField.clear();
        payerAccountField.sendKeys(accountNo);
    }

    /**
     * Enters the payee (destination) account number.
     *
     * @param accountNo the payee's account number
     */
    public void enterPayeeAccount(String accountNo) {
        payeeAccountField.clear();
        payeeAccountField.sendKeys(accountNo);
    }

    /**
     * Enters the transfer amount.
     *
     * @param amount the amount to transfer
     */
    public void enterAmount(String amount) {
        amountField.clear();
        amountField.sendKeys(amount);
    }

    /**
     * Enters a description/remark for the transfer.
     *
     * @param description the transfer description
     */
    public void enterDescription(String description) {
        descriptionField.clear();
        descriptionField.sendKeys(description);
    }

    /**
     * Clicks the Submit button to execute the fund transfer.
     */
    public void clickSubmit() {
        submitButton.click();
    }

    /**
     * Clicks the Reset button to clear all form fields.
     */
    public void clickReset() {
        resetButton.click();
    }

    /**
     * Convenience method: Performs a complete fund transfer in one call.
     *
     * @param payerAccount  source account number
     * @param payeeAccount  destination account number
     * @param amount        transfer amount
     * @param description   transfer remarks
     */
    public void performFundTransfer(String payerAccount, String payeeAccount,
                                     String amount, String description) {
        enterPayerAccount(payerAccount);
        enterPayeeAccount(payeeAccount);
        enterAmount(amount);
        enterDescription(description);
        clickSubmit();
    }

    /**
     * Returns the page heading text to verify
     * that the Fund Transfer page has loaded.
     *
     * @return the heading text string
     */
    public String getPageHeading() {
        return pageHeading.getText();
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
     * Verifies that the Fund Transfer page is displayed.
     *
     * @return true if the payer account field is visible
     */
    public boolean isFundTransferPageDisplayed() {
        try {
            return payerAccountField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
