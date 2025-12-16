package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PolicyActivationPage {
    WebDriver driver;

    // Locators for the policy activation form
    private By locationField = By.id("locationField");  // Replace with actual ID
    private By policyTypeField = By.id("policyTypeField");  // Replace with actual ID
    private By paymentTypeField = By.id("paymentTypeField");  // Replace with actual ID
    private By carrierNameField = By.id("carrierNameField");  // Replace with actual ID
    private By moduleField = By.id("moduleField");  // Replace with actual ID
    private By effectiveDateField = By.id("effectiveDateField");  // Replace with actual ID
    private By expirationDateField = By.id("expirationDateField");  // Replace with actual ID
    private By activateButton = By.id("activateButton");  // Replace with actual ID
    private By successMessage = By.id("successMessage");  // Replace with actual ID

    public PolicyActivationPage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to fill the policy form with dynamic data
    public void fillPolicyForm(String location, String policyType, String paymentType,
                               String carrierName, String module, String effectiveDate, String expirationDate) {
        driver.findElement(locationField).sendKeys(location);
        driver.findElement(policyTypeField).sendKeys(policyType);
        driver.findElement(paymentTypeField).sendKeys(paymentType);
        driver.findElement(carrierNameField).sendKeys(carrierName);
        driver.findElement(moduleField).sendKeys(module);
        driver.findElement(effectiveDateField).sendKeys(effectiveDate);
        driver.findElement(expirationDateField).sendKeys(expirationDate);
    }

    // Method to click the "Activate Policy" button
    public void activatePolicy() {
        driver.findElement(activateButton).click();
    }

    // Method to check if the success message is displayed
    public boolean isSuccessMessageDisplayed() {
        WebElement message = driver.findElement(successMessage);
        return message.isDisplayed();
    }
}
