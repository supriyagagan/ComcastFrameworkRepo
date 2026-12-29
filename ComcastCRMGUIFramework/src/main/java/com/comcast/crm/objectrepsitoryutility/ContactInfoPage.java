package com.comcast.crm.objectrepsitoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {

    @FindBy(id = "dtlview_Last Name")
    private WebElement lastNameInfo;

    @FindBy(xpath = "//span[@class='dvHeaderText']")
    private WebElement headerMessage;

    public ContactInfoPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public String getLastName() {
        return lastNameInfo.getText();
    }

    public String getHeaderMessage() {
        return headerMessage.getText();
    }

    public WebElement getLastNameInfo() {
        return lastNameInfo;
    }

    public WebElement getHeaderMessageElement() {
        return headerMessage;
    }
}
