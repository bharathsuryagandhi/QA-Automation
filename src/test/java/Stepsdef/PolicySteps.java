package Stepsdef;

import Pages.PolicyActivationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.After;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import Pages.PolicyActivationPage;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PolicySteps {
    private WebDriver driver;
    private PolicyActivationPage policyActivationPage;


    // Constructor for setting up WebDriver and Page Objects
    public PolicySteps() {
        driver = new ChromeDriver();  // Initialize the WebDriver
        policyActivationPage = new PolicyActivationPage(driver);  // Initialize Policy Activation Page Object
        }

    // After hook to close the driver after each scenario
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();  // Close the browser
        }
    }

    // Helper method to add or subtract days from current date and format it to MM/dd/yyyy
    private String addToCurrentDate(int days) {
        LocalDate date = LocalDate.now().plusDays(days);  // Add/subtract days from current date
        return date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));  // Format the date
    }

    // Step definition for activating the policy
    @Given("COMMON: I Activate the Policy with below conditions:")
    public void activatePolicy(DataTable dataTable) {
        // Extracting the values from the DataTable
        String location = dataTable.cell(1, 0);
        String policyType = dataTable.cell(1, 1);
        String paymentType = dataTable.cell(1, 2);
        String carrierName = dataTable.cell(1, 3);
        String module = dataTable.cell(1, 4);

        // Dynamically calculate effective and expiration dates
        String effectiveDate = addToCurrentDate(-15);  // 15 days ago
        String expirationDate = addToCurrentDate(15);  // 15 days from now

        // Navigate to the Policy Activation page and fill out the form
        driver.get("https://example.com/activate-policy");  // Replace with the actual URL
        policyActivationPage.fillPolicyForm(location, policyType, paymentType, carrierName, module, effectiveDate, expirationDate);
        policyActivationPage.activatePolicy();  // Submit the form to activate the policy
    }

    // Step to wait for a specific number of seconds (useful for waiting for elements or page load)
    @And("COMMON: I wait for {int} seconds")
    public void waitForSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000);  // Wait for the specified number of seconds
    }

    // Step for navigating to ISAPP sign-in page
    @And("ISLOGIN: I visit the ISAPP website sign-in Page")
    public void visitISAPPWebsite() {
        driver.get("https://example.com/signin");  // Replace with the actual sign-in page URL
    }

    // Step for logging in to ISAPP using valid credentials
    @And("ISLOGIN: I login to ISAPP with valid credentials")
    public void loginToISAPP() {

    }

    // Step to search for the Policy Number
    @Then("I search with PolicyNumber")
    public void searchWithPolicyNumber() {
        // Implement the logic to search for the policy number (e.g., fill out a search box and submit)
    }

    // Step to click on the Client Name
    @And("I Click on ClientName")
    public void clickOnClientName() {
        // Implement the logic to click on the client name (e.g., find an element and click it)
    }

    // Step to navigate to the P&C tab in the application
    @And("Audit: Navigate to P&C tab")
    public void navigateToPCTab() {
        // Implement the logic to navigate to the P&C tab
    }

    // Step to select an active queue card from the list
    @And("Audit: Select any of active queue card")
    public void selectActiveQueueCard() {
        // Implement the logic to select an active queue card (e.g., find the card and click it)
    }

    // Step to check if the Audit accordion is available
    @And("Audit: Check that Audit accordion is available")
    public void checkAuditAccordion() {
        // Implement the logic to check if the Audit accordion is visible/available (e.g., use isDisplayed())
    }

    // Step to add an audit record
    @And("Audit: Add Audit record")
    public void addAuditRecord() {
        // Implement the logic to add an audit record (e.g., fill out a form and submit it)
    }

    // Step to verify that the policy was activated successfully
    @Then("Verify that the policy was activated successfully")
    public void verifyPolicyActivation() {
        boolean isPolicyActivated = policyActivationPage.isSuccessMessageDisplayed();  // Check success message
        assert isPolicyActivated : "Policy activation failed.";  // Assert the success message is displayed
    }
}
