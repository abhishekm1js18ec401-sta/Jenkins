package com.comcast.crm.basetest;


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

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;

public class BaseClass {
	public  WebDriver driver=null;
	public static  WebDriver sdriver=null;
	public FileUtility fLib=new FileUtility();
	public ExcelUtility eLib=new ExcelUtility();
	public JavaUtility jLib=new JavaUtility();
	public WebDriverUtility wLib=new WebDriverUtility();
	//public ExtentSparkReporter spark;
	
	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBS() 
	{
		System.out.println("Report Config");
		
	}
	
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC() throws Throwable
	{
		System.out.println("Launch a Browser");
	   String BROWSER=fLib.getDataFromPropertiesFile("browser");		    
		    if(BROWSER.equalsIgnoreCase("chrome")) {
		    	driver=new ChromeDriver();
		    }else if(BROWSER.equalsIgnoreCase("firefox")) {
		    	driver=new FirefoxDriver();
		    }else if(BROWSER.equalsIgnoreCase("edge")) {
		    	driver=new EdgeDriver();	
            }
		    sdriver=driver;
		    UtilityClassObject.setDriver(driver);
	}
	
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Throwable {
	System.out.println("Login To Application");
	String URL=fLib.getDataFromPropertiesFile("url");
	String USERNAME=fLib.getDataFromPropertiesFile("username");
	String PASSWORD=fLib.getDataFromPropertiesFile("password");
	LoginPage lp=new LoginPage(driver);
	lp.loginToApp(URL,USERNAME,PASSWORD);
		}	
	
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() {
	System.out.println("Logout To Application");
	HomePage hp=new HomePage(driver);
	hp.logout();
		}
	
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC()
	{
		System.out.println("Close the Browser");
		driver.quit();
	}
	
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS()
	{
		System.out.println("Close DB, Report backUP");
		
	}
	
}
