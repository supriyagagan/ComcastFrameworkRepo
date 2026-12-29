package com.crm.comcast.contacttest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.objectrepsitoryutility.ContactsPage;
import com.comcast.crm.objectrepsitoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepsitoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepsitoryutility.HomePage;
import com.comcast.crm.objectrepsitoryutility.OrganizationsPage;
import com.crm.comcast.basetest.BaseClass;

public class createContactTest extends BaseClass {

    // Test Case 1: Create Contact

    @Test(groups = "smokeTest")
    public void createContacttest() throws IOException {

        String lastName = elib.getDataFromExcel("contact", 1, 2)+ jlib.getRandomNumber();

        HomePage hp = new HomePage(driver);
        hp.getContactLink().click();

        ContactsPage cp = new ContactsPage(driver);
        cp.getCreateNewContactBtn().click();

        CreatingNewContactPage cnp =new CreatingNewContactPage(driver);

        cnp.createContact(lastName);

        String actHeader = cp.getHeaderMsg().getText();

        Assert.assertTrue(actHeader.contains(lastName),
                "Contact creation failed");

        String actLastName = cp.getPageinfo().getText();

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(actLastName.trim(), lastName,
                "Contact last name verification failed");

        soft.assertAll();
    }

    // Test Case 2: Create Contact With Support Dates

    @Test(groups = "regressionTest")
    public void createContactWithSupportDateTest()
            throws IOException, InterruptedException {

        String lastName = elib.getDataFromExcel("contact", 13, 2)
                + jlib.getRandomNumber();

        HomePage hp = new HomePage(driver);
        hp.getContactLink().click();

        ContactsPage cp = new ContactsPage(driver);
        cp.getCreateNewContactBtn().click();

        String endDate = jlib.getSystemDateYYYYDDMM();
        String startDate = jlib.getRequiredDateYYYYDDMM(30);

        CreatingNewContactPage cnp =
                new CreatingNewContactPage(driver);

        cnp.createContactWithSupportDates(
                lastName, startDate, endDate);

        String actStartDate = cp.getStartDateMsg().getText();

        String actEndDate = cp.getEndDateMsg().getText();

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(actStartDate.trim(), startDate,
                "Support Start Date verification failed");

        soft.assertEquals(actEndDate.trim(), endDate,
                "Support End Date verification failed");

        soft.assertAll();
    }

    // Test Case 3: Create Contact With Organization

    @Test(groups = "regressionTest")
    public void createContactWithOrgTest()
            throws IOException, InterruptedException {

        String orgName = elib.getDataFromExcel("contact", 25, 2)
                + jlib.getRandomNumber();

        String contactLastName =
                elib.getDataFromExcel("contact", 25, 3)
                + jlib.getRandomNumber();

        HomePage hp = new HomePage(driver);

        // Step 1: Navigate to Organizations

        hp.getOrgLink().click();

        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        // Step 2: Create Organization

        CreatingNewOrganizationsPage orgPage =
                new CreatingNewOrganizationsPage(driver);

        orgPage.createOrg(orgName);

        // Step 3: Verify Organization Creation
        // Organization details header

        String actOrgHeader = driver.findElement(
                org.openqa.selenium.By.className("dvHeaderText"))
                .getText();

        Assert.assertTrue(actOrgHeader.contains(orgName),
                "Organization creation failed");

        // Step 4: Navigate to Contacts

        hp.getContactLink().click();

        ContactsPage cp = new ContactsPage(driver);
        cp.getCreateNewContactBtn().click();

        // Step 5: Create Contact With Organization

        CreatingNewContactPage contactPage =
                new CreatingNewContactPage(driver);

        contactPage.createContactWithOrg(contactLastName, orgName);

        // Step 6: Verify Contact Creation

        String actContactHeader = cp.getHeaderMsg().getText();

        Assert.assertTrue(actContactHeader.contains(contactLastName),
                "Contact creation failed");

        // Step 7: Verify Organization Association

        String actOrgName = cp.getOrgHeaderMsg().getText();

        Assert.assertEquals(actOrgName.trim(), orgName,
                "Contact organization verification failed");
    }
}