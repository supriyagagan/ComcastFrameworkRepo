package com.comcast.crm.objectrepsitoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

    WebDriver driver;

    // Constructor
    public OrganizationInfoPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Organization Header
    @FindBy(className = "dvHeaderText")
    private WebElement headerMsg;

    // Industry Information
    @FindBy(id = "dtlview_Industry")
    private WebElement industryInfo;

    // Type Information
    @FindBy(id = "dtlview_Type")
    private WebElement typeInfo;

    // Phone Number Information
    @FindBy(id = "dtlview_Phone")
    private WebElement phoneInfo;

    // Getters
    public WebElement getHeaderMsg() {
        return headerMsg;
    }

    public WebElement getIndustryInfo() {
        return industryInfo;
    }

    public WebElement getTypeInfo() {
        return typeInfo;
    }

    public WebElement getPhoneInfo() {
        return phoneInfo;
    }

    // Get Organization Header Text
    public String getHeaderText() {
        return headerMsg.getText().trim();
    }

    // Get Industry Text
    public String getIndustryText() {
        return industryInfo.getText().trim();
    }

    // Get Type Text
    public String getTypeText() {
        return typeInfo.getText().trim();
    }

    // Get Phone Number Text
    public String getPhoneText() {
        return phoneInfo.getText().trim();
    }
}