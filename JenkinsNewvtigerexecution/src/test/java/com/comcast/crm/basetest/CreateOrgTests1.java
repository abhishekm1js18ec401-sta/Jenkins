package com.comcast.crm.basetest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrganizationInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrganizationsPage;

public class CreateOrgTests1 extends BaseClass1{
@Test
	public void createOrgTest() throws Throwable 
	{
		    	//read testscript data from Excel file with random number
		  String orgName=eLib.getDataFromExcel("org", 10, 2)+jLib.getRandomNumber();
		 
	     //step 2: navigate to Organization module
	     HomePage hp=new HomePage(driver);
	     hp.getOrgLink().click();
	     
	       //step 3: click on "create Organization" button 
	     OrganizationsPage cnp=new OrganizationsPage(driver);
	     cnp.getcreateNewOrgBtn().click();
	
	     //step 4: enter all the details & create new organization
	    CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
	    cnop.createOrg(orgName);
	     
	     //Verify Header msg Expected result
	    OrganizationInfoPage oip=new OrganizationInfoPage(driver);
	    String actOrgName=oip.getHeaderMsg().getText();
	    boolean status=actOrgName.contains(orgName);
	    Assert.assertEquals(status, true);
	    
//	    go back to Organiztions page
	     hp.getOrgLink().click();
	     
	    //search for Organiztion
        cnp.getSearchEdt().sendKeys(orgName);
        wLib.select(cnp.getSearchDD(), "Organization Name");
        cnp.getSearchbtn().click();
        
       driver.findElement(By.xpath("//a[text()='"+orgName+"']/../../td[8]/a[text()='del']")).click();

	    hp.logout(); 
	    driver.quit();
	}
	    
	    
//	    @Test
//		public void createOrgWithPhoneNO() throws Throwable 
//		{
//			    	//read testscript data from Excel file with random number
//			  String orgName=eLib.getDataFromExcel("org", 7, 2)+jLib.getRandomNumber();
//			 String phoneNumber=eLib.getDataFromExcel("org", 7, 3);
//			  
//		     //step 2: navigate to Organization module
//		     HomePage hp=new HomePage(driver);
//		     hp.getOrgLink().click();
//		     
//		       //step 3: click on "create Organization" button 
//		     OrganizationsPage cnp=new OrganizationsPage(driver);
//		     cnp.getcreateNewOrgBtn().click();
//		
//		     //step 4: enter all the details & create new organization
//		    CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
//		    cnop.createOrg(orgName,phoneNumber);
//		     
//		     //Verify Header msg Expected result
//		    OrganizationInfoPage oip=new OrganizationInfoPage(driver);
//		    String actphoneNumber=driver.findElement(By.id("dtlview_Phone")).getText();
//		    if(actphoneNumber.contains(phoneNumber)) {
//		    	System.out.println(phoneNumber+"name is verified==PASS");
//		    }
//		    else {
//		    	System.out.println(phoneNumber+"name is not verified==FAIL");
//		    }	    	    
//	    
//	    //go back to Organiztions page
//	     hp.getOrgLink().click();
//	     
//	    //search for Organiztion
//         cnp.getSearchEdt().sendKeys(orgName);
//         wLib.select(cnp.getSearchDD(), "Organization Name");
//         cnp.getSearchbtn().click();
//         
//         driver.findElement(By.xpath("//a[text()='"+orgName+"']/../../td[8]/a[text()='del']")).click();
//	     
//	    //In dynamic webtable select & delete org
//	    
//	     
//	     //step 5:Logout
//	    hp.logout();   
//	     driver.quit();
//	}

}
