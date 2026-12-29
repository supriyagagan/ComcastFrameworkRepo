package com.comcast.crm.objectrepsitoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {

    WebDriver driver;

    public OrganizationsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "search_text")
    private WebElement searchBox;

    @FindBy(name = "search_field")
    private WebElement searchField;

    @FindBy(name = "submit")
    private WebElement searchBtn;

    @FindBy(xpath = "//img[@title='Create Organization...']")
    private WebElement createNewOrgBtn;

    public WebElement getSearchBox() {
        return searchBox;
    }

    public WebElement getSearchField() {
        return searchField;
    }

    public WebElement getSearchBtn() {
        return searchBtn;
    }

    public WebElement getCreateNewOrgBtn() {
        return createNewOrgBtn;
    }

    public void deleteOrganization(String orgName) {

        driver.findElement(By.xpath(
                "//a[normalize-space()='" + orgName
                + "']/../../td[8]/a[normalize-space()='del']"
        )).click();

        driver.switchTo().alert().accept();
    }
}