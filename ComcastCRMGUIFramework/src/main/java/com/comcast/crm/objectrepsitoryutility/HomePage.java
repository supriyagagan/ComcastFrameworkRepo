package com.comcast.crm.objectrepsitoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Organizations")
    private WebElement orgLink;

    @FindBy(linkText = "Contacts")
    private WebElement contactLink;

    @FindBy(linkText = "Campaigns")
    private WebElement campaignLink;

    @FindBy(linkText = "More")
    private WebElement moreLink;

    @FindBy(xpath = "//img[contains(@src,'user.PNG')]")
    private WebElement adminImg;

    @FindBy(linkText = "Sign Out")
    private WebElement signOutLink;

    public WebElement getSignOutLink() {
        return signOutLink;
    }

    public WebElement getAdminImg() {
        return adminImg;
    }

    public WebElement getOrgLink() {
        return orgLink;
    }

    public WebElement getContactLink() {
        return contactLink;
    }

    public WebElement getCampaignLink() {
        return campaignLink;
    }

    public WebElement getMoreLink() {
        return moreLink;
    }

    public void naviagteToCampAginPage() {
        Actions actions = new Actions(driver);
        actions.moveToElement(moreLink).perform();
        campaignLink.click();
    }

    public void logout() {

        Actions actions = new Actions(driver);

        actions.moveToElement(adminImg).perform();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(signOutLink)).click();
    }

}