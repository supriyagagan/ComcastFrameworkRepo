package com.comcast.crm.orgtest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;

import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

import com.comcast.crm.objectrepsitoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepsitoryutility.HomePage;
import com.comcast.crm.objectrepsitoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepsitoryutility.OrganizationsPage;

import com.crm.comcast.basetest.BaseClass;

public class CreateOrganizationTest extends BaseClass {

    // Test Case 1: Create Organization

    @Test(groups = "smokeTest")
    public void createOrgTest() throws IOException {

        UtilityClassObject.getTest().log(
                Status.INFO, "read data from Excel");

        String orgName = elib.getDataFromExcel("org", 1, 2)
                + jlib.getRandomNumber();

        UtilityClassObject.getTest().log(
                Status.INFO, "navigate to Org Page");

        HomePage hp = new HomePage(driver);
        hp.getOrgLink().click();

        UtilityClassObject.getTest().log(
                Status.INFO, "navigate to create Org page");

        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        UtilityClassObject.getTest().log(
                Status.INFO, "create a new Org");

        CreatingNewOrganizationsPage cop =
                new CreatingNewOrganizationsPage(driver);

        cop.createOrg(orgName);

        UtilityClassObject.getTest().log(
                Status.INFO, orgName + "====>create a new Org");

        OrganizationInfoPage oip =
                new OrganizationInfoPage(driver);

        String actOrgName = oip.getHeaderText();

        Assert.assertTrue(
                actOrgName.contains(orgName),
                "Organization creation failed: " + orgName);

        System.out.println(orgName + " verified == PASS");
    }

    // Test Case 2: Create Organization With Industry and Type

    @Test(groups = "regressionTest")
    public void createOrganizationWithindustryTest() throws IOException {

        String orgName = elib.getDataFromExcel("org", 13, 2)+ jlib.getRandomNumber();

        String expectedIndustry = elib.getDataFromExcel("org", 13, 3);

        String expectedType = elib.getDataFromExcel("org", 13, 4);

        HomePage hp = new HomePage(driver);
        hp.getOrgLink().click();

        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        CreatingNewOrganizationsPage cop =new CreatingNewOrganizationsPage(driver);

        cop.createOrgWithIndustryAndType(orgName, expectedIndustry, expectedType);

        OrganizationInfoPage oip = new OrganizationInfoPage(driver);

        String actIndustry = oip.getIndustryText();
        String actType = oip.getTypeText();

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(actIndustry.trim(), expectedIndustry.trim(),"Industry verification failed");

        soft.assertEquals(actType.trim(), expectedType.trim(),"Type verification failed");

        soft.assertAll();
    }

    // Test Case 3: Create Organization With Phone Number

    @Test(groups = "regressionTest")
    public void createOrgWithPhoneNumberTest()throws IOException {

        String orgName = elib.getDataFromExcel("org", 1, 2)+ jlib.getRandomNumber();

        String phoneNumber =elib.getDataFromExcel("org", 1, 3);

        HomePage hp = new HomePage(driver);
        hp.getOrgLink().click();

        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        CreatingNewOrganizationsPage cop =new CreatingNewOrganizationsPage(driver);

        cop.createOrgWithPhone(orgName, phoneNumber);

        OrganizationInfoPage oip =new OrganizationInfoPage(driver);

        String actPhone = oip.getPhoneText();

        Assert.assertEquals(actPhone.trim(), phoneNumber.trim(),"Organization phone number verification failed");
    }

    // Test Case 4: Delete Organization

    @Test(groups = "regressionTest")
    public void deleteOrgTest() throws IOException {

        String orgName = elib.getDataFromExcel("org", 36, 2)+ jlib.getRandomNumber();

        HomePage hp = new HomePage(driver);
        hp.getOrgLink().click();

        OrganizationsPage op = new OrganizationsPage(driver);
        op.getCreateNewOrgBtn().click();

        CreatingNewOrganizationsPage cop =new CreatingNewOrganizationsPage(driver);

        cop.createOrg(orgName);

        OrganizationInfoPage oip =new OrganizationInfoPage(driver);

        String actOrgName = oip.getHeaderText();

        Assert.assertTrue(actOrgName.contains(orgName),"Organization creation failed: " + orgName);

        System.out.println(orgName + " created == PASS");

        hp.getOrgLink().click();

        op.getSearchBox().sendKeys(orgName);

        wlib.select(op.getSearchField(), "Organization Name");

        op.getSearchBtn().click();

        op.deleteOrganization(orgName);

        System.out.println(orgName + " deletion requested");
    }
}