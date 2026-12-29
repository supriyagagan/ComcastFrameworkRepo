package com.comcast.crm.objectrepsitoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationsPage {

    // WebElements
    @FindBy(name = "accountname")
    private WebElement orgNameEdt;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    @FindBy(name = "industry")
    private WebElement industryDD;

    @FindBy(name = "accounttype")
    private WebElement typeField;

    @FindBy(id = "phone")
    private WebElement phoneEdt;

    // Constructor
    public CreatingNewOrganizationsPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Getters
    public WebElement getOrgNameEdt() {
        return orgNameEdt;
    }

    public WebElement getSaveBtn() {
        return saveBtn;
    }

    public WebElement getIndustryDD() {
        return industryDD;
    }

    public WebElement getTypeField() {
        return typeField;
    }

    public WebElement getPhoneEdt() {
        return phoneEdt;
    }

    // Create Organization
    public void createOrg(String orgName) {
        orgNameEdt.sendKeys(orgName);
        saveBtn.click();
    }

    // Create Organization With Industry
    public void createOrg(String orgName, String industry) {
        orgNameEdt.sendKeys(orgName);

        Select industrySelect = new Select(industryDD);
        industrySelect.selectByVisibleText(industry);

        saveBtn.click();
    }

    // Create Organization With Phone Number
    public void createOrgWithPhone(String orgName, String phoneNumber) {
        orgNameEdt.sendKeys(orgName);
        phoneEdt.sendKeys(phoneNumber);
        saveBtn.click();
    }

    public void createOrgWithIndustryAndType(
            String orgName,
            String industry,
            String type) {

    	orgNameEdt.sendKeys(orgName);

        Select industrySelect = new Select(industryDD);
        industrySelect.selectByVisibleText(industry);

        Select typeSelect = new Select(typeField);
        typeSelect.selectByVisibleText(type);

        saveBtn.click();
    }
}