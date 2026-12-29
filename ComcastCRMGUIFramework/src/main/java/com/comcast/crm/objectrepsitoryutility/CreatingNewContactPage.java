package com.comcast.crm.objectrepsitoryutility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreatingNewContactPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(name = "lastname")
    private WebElement lastNameField;

    @FindBy(name = "support_start_date")
    private WebElement supportStartDateField;

    @FindBy(name = "support_end_date")
    private WebElement supportEndDateField;

    @FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
    private WebElement organizationLookupButton;

    @FindBy(css = "input[title='Save [Alt+S]']")
    private WebElement saveButton;


    // Constructor
    public CreatingNewContactPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }


    // Create Contact
    public void createContact(String lastName) {

        lastNameField.sendKeys(lastName);
        saveContact();
    }


    // Create Contact With Support Dates
    public void createContactWithSupportDates(String lastName, String startDate,String endDate) {
        lastNameField.sendKeys(lastName);
        supportStartDateField.clear();
        supportStartDateField.sendKeys(startDate);
        supportEndDateField.clear();
        supportEndDateField.sendKeys(endDate);
        saveContact();
    }


    // Open Organization Lookup
    public void openOrganizationLookup() {

        wait.until(ExpectedConditions.elementToBeClickable(organizationLookupButton));
        organizationLookupButton.click();
    }


    // Select Organization And Save
    public void selectOrganizationAndSave(String lastName,String organizationName) {
        createContactWithOrg(lastName, organizationName);
    }


    // Save Contact
    public void saveContact() {

        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveButton.click();
    }


    public void createContactWithOrg(String contactLastName, String orgName) {

        // Enter Contact Last Name
        lastNameField.sendKeys(contactLastName);

        // Store Parent Window
        String parentWindow = driver.getWindowHandle();

        // Open Organization Lookup
        openOrganizationLookup();

        // Wait For Popup Window
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        try {

            // Switch To Child Window
            Set<String> windows = driver.getWindowHandles();

            for (String window : windows) {

                if (!window.equals(parentWindow)) {

                    driver.switchTo().window(window);
                    break;
                }
            }

            // Search Organization
            WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search_text")));

            searchField.clear();
            searchField.sendKeys(orgName);

            // Click Search Button
            WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.name("search")));

            searchButton.click();

            // Select Organization
            WebElement organization = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='" + orgName + "']")));

            organization.click();

        } finally {

            // Always Switch Back To Parent Window
            if (driver.getWindowHandles().contains(parentWindow)) {
                driver.switchTo().window(parentWindow);
            }
        }

        // Wait For Organization Name
        wait.until(ExpectedConditions.attributeToBe(By.name("account_name"),"value",orgName));

        // Save Contact
        saveContact();
    }
    }