package com.crm.comcast.basetest;

import java.io.IOException;
import java.sql.SQLException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.comcast.crm.generic.databaseuility.Databaseutility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepsitoryutility.HomePage;
import com.comcast.crm.objectrepsitoryutility.LoginPage;

public class BaseClass {

    public WebDriver driver = null;

    public Databaseutility dblib = new Databaseutility();
    public FileUtility flib = new FileUtility();
    public ExcelUtility elib = new ExcelUtility();
    public JavaUtility jlib = new JavaUtility();
    public WebDriverUtility wlib = new WebDriverUtility();

    public static WebDriver sdriver = null;

    // Before Suite: Database Connection

    @BeforeSuite(groups = {"smokeTest", "regressionTest"})
    public void configBS() throws SQLException {

        System.out.println("===connect to db===");

        dblib.getDBConnection();
    }

    // Before Class: Launch Browser
// @Parameters("BROWSER")
    @BeforeClass(groups = {"smokeTest", "regressionTest"})
    public void configBC() throws IOException {

        System.out.println("===launch a BROWSER===");
        String BROWSER = flib.getDatafromPropertiesFile("browser");
        if (BROWSER.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
            
            UtilityClassObject.setDriver(driver);
        }

        sdriver = driver;
    }

    // Before Method: Login

    @BeforeMethod(groups = {"smokeTest", "regressionTest"})
    public void configBM() throws IOException {
        System.out.println("===login===");
        String URL = flib.getDatafromPropertiesFile("url");
        String USERNAME = flib.getDatafromPropertiesFile("username");
        String PASSWORD = flib.getDatafromPropertiesFile("password");
        LoginPage lp = new LoginPage(driver);
        lp.loginToApp(URL, USERNAME, PASSWORD);
    }

    // After Method: Logout

    @AfterMethod(groups = {"smokeTest", "regressionTest"})
    		public void configAM() {
        	System.out.println("===logout===");
            HomePage hp = new HomePage(driver);
            hp.logout();
        }
    

    // After Class: Close Browser

    @AfterClass(groups = {"smokeTest", "regressionTest"})
    public void configAC() {
        System.out.println("===close the BROWSER===");
            driver.quit();
        }

   
    // After Suite: Close Database

    @AfterSuite(groups = {"smokeTest", "regressionTest"})
    public void configAS() throws SQLException {
        System.out.println("===close db===");
        dblib.closeDBConnection();
    }
}

