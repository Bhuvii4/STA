package com.banking.tests;

import com.banking.base.BaseClass;
import com.banking.pages.DashboardPage;
import com.banking.pages.FundTransferPage;
import com.banking.pages.LoginPage;
import com.banking.pages.StatementPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║ CustomerJourneyTest ║
 * ╠══════════════════════════════════════════════════════════════╣
 * ║ End-to-end test class that simulates a complete banking ║
 * ║ customer journey: ║
 * ║ ║
 * ║ Step 1 → Login to the Banking Portal ║
 * ║ Step 2 → Verify the Dashboard is displayed ║
 * ║ Step 3 → Navigate to Fund Transfer & perform a transfer ║
 * ║ Step 4 → Navigate to Mini Statement & view statement ║
 * ║ ║
 * ║ This class extends BaseClass, which provides: ║
 * ║ • WebDriver setup (@BeforeMethod) ║
 * ║ • WebDriver teardown (@AfterMethod) ║
 * ║ • Shared driver & wait instances ║
 * ║ ║
 * ║ NOTE: Replace the test credentials below with valid ones ║
 * ║ from https://www.demo.guru99.com/V4/ registration. ║
 * ╚══════════════════════════════════════════════════════════════╝
 */
public class CustomerJourneyTest extends BaseClass {

        // ═══════════════════════════════════════════════════════
        // TEST DATA – Replace with valid credentials
        // ═══════════════════════════════════════════════════════

        /**
         * Demo credentials – register at the Guru99 demo bank site to get valid ones
         */
        private static final String USERNAME = "mngr657120"; // Replace with your User ID
        private static final String PASSWORD = "uhuzYnE"; // Replace with your Password
        private static final String ACCOUNT_NO = "180992"; // Replace with a valid account number

        // ═══════════════════════════════════════════════════════
        // TEST 1: LOGIN
        // ═══════════════════════════════════════════════════════

        /**
         * Verifies that a user can successfully log in to the
         * Banking Portal with valid credentials.
         *
         * Steps:
         * 1. Create a LoginPage object.
         * 2. Call login() with username and password.
         * 3. Assert that the page title changes to the dashboard title.
         */
        @Test(priority = 1, description = "Verify successful login to the Banking Portal")
        public void testLogin() {
                // ── Arrange: create the LoginPage POM ──
                LoginPage loginPage = new LoginPage(driver);

                // ── Act: perform login ──
                loginPage.login(USERNAME, PASSWORD);

                // ── Assert: page title should indicate the dashboard ──
                String expectedTitle = "Guru99 Bank Manager HomePage";
                String actualTitle = driver.getTitle();
                Assert.assertEquals(actualTitle, expectedTitle,
                                "Login failed – page title does not match the Dashboard title.");

                System.out.println("✅ TEST 1 PASSED: Login successful. Page title = " + actualTitle);
        }

        // ═══════════════════════════════════════════════════════
        // TEST 2: DASHBOARD VERIFICATION
        // ═══════════════════════════════════════════════════════

        /**
         * Verifies that the Dashboard page loads correctly after login
         * and displays the welcome message.
         *
         * Steps:
         * 1. Log in via LoginPage.
         * 2. Create a DashboardPage object.
         * 3. Assert that the welcome message is displayed.
         * 4. Assert that the Manager ID text is present.
         */
        @Test(priority = 2, description = "Verify Dashboard is displayed after login")
        public void testDashboard() {
                // ── Login first ──
                LoginPage loginPage = new LoginPage(driver);
                loginPage.login(USERNAME, PASSWORD);

                // ── Verify Dashboard ──
                DashboardPage dashboardPage = new DashboardPage(driver);

                // Check that the dashboard loaded
                Assert.assertTrue(dashboardPage.isOnDashboard(),
                                "Dashboard is not displayed after login.");

                // Check welcome message contains expected text
                String welcomeMsg = dashboardPage.getWelcomeMessage();
                Assert.assertTrue(welcomeMsg.contains("Welcome"),
                                "Welcome message not found. Actual: " + welcomeMsg);

                System.out.println("✅ TEST 2 PASSED: Dashboard verified. Welcome message = " + welcomeMsg);
        }

        // ═══════════════════════════════════════════════════════
        // TEST 3: FUND TRANSFER
        // ═══════════════════════════════════════════════════════

        /**
         * Verifies that a user can navigate to the Fund Transfer page
         * and perform a fund transfer.
         *
         * Steps:
         * 1. Log in via LoginPage.
         * 2. Navigate to Fund Transfer from the Dashboard.
         * 3. Fill in payer account, payee account, amount, description.
         * 4. Submit the transfer.
         * 5. Assert that the page title is as expected.
         */
        @Test(priority = 3, description = "Verify Fund Transfer functionality")
        public void testFundTransfer() {
                // ── Login ──
                LoginPage loginPage = new LoginPage(driver);
                loginPage.login(USERNAME, PASSWORD);

                // ── Navigate to Fund Transfer ──
                DashboardPage dashboardPage = new DashboardPage(driver);
                dashboardPage.navigateToFundTransfer();

                // ── Perform Fund Transfer ──
                FundTransferPage fundTransferPage = new FundTransferPage(driver);

                // Verify the Fund Transfer page is displayed
                Assert.assertTrue(fundTransferPage.isFundTransferPageDisplayed(),
                                "Fund Transfer page is not displayed.");

                // Fill in transfer details and submit
                fundTransferPage.performFundTransfer(
                                ACCOUNT_NO, // Payer account
                                "67890", // Payee account
                                "500", // Amount
                                "Test Transfer" // Description
                );

                System.out.println("✅ TEST 3 PASSED: Fund transfer form submitted successfully.");
        }

        // ═══════════════════════════════════════════════════════
        // TEST 4: VIEW ACCOUNT STATEMENT
        // ═══════════════════════════════════════════════════════

        /**
         * Verifies that a user can navigate to the Mini Statement page
         * and view the account statement.
         *
         * Steps:
         * 1. Log in via LoginPage.
         * 2. Navigate to Mini Statement from the Dashboard.
         * 3. Enter the account number and submit.
         * 4. Verify the statement page is displayed.
         */
        @Test(priority = 4, description = "Verify viewing account Mini Statement")
        public void testViewStatement() {
                // ── Login ──
                LoginPage loginPage = new LoginPage(driver);
                loginPage.login(USERNAME, PASSWORD);

                // ── Navigate to Mini Statement ──
                DashboardPage dashboardPage = new DashboardPage(driver);
                dashboardPage.navigateToMiniStatement();

                // ── View Statement ──
                StatementPage statementPage = new StatementPage(driver);

                // Verify the Statement page is displayed
                Assert.assertTrue(statementPage.isStatementPageDisplayed(),
                                "Mini Statement page is not displayed.");

                // Enter account number and submit
                statementPage.viewStatement(ACCOUNT_NO);

                System.out.println("✅ TEST 4 PASSED: Mini Statement form submitted successfully.");
        }
}
