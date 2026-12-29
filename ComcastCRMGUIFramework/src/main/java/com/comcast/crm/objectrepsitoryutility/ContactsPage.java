package com.comcast.crm.objectrepsitoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

    WebDriver driver;

    public ContactsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "dtlview_Support Start Date")
    private WebElement startDateMsg;

    @FindBy(id = "dtlview_Support End Date")
    private WebElement endDateMsg;

    @FindBy(id = "mouseArea_Organization Name")
    private WebElement orgHeaderMsg;

    @FindBy(className = "dvHeaderText")
    private WebElement headerMsg;

    @FindBy(id = "dtlview_Last Name")
    private WebElement pageinfo;

    @FindBy(xpath = "//img[@title='Create Contact...']")
    private WebElement createNewContactBtn;

    public WebElement getStartDateMsg() {
        return startDateMsg;
    }

    public WebElement getEndDateMsg() {
        return endDateMsg;
    }

    public WebElement getOrgHeaderMsg() {
        return orgHeaderMsg;
    }

    public WebElement getHeaderMsg() {
        return headerMsg;
    }

    public WebElement getPageinfo() {
        return pageinfo;
    }

    public WebElement getCreateNewContactBtn() {
        return createNewContactBtn;
    }

    public void clickCreateContact() {
        createNewContactBtn.click();
    }


}