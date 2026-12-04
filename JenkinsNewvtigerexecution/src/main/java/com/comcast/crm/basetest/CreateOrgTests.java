package com.comcast.crm.basetest;

import java.time.Duration; 

import org.openqa.selenium.By; 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
//import com.comcast.crm.generic.fileutility.JsonUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrganizationPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.OrganizationInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrganizationsPage;

@Listeners(com.comcast.crm.generic.listenerUtility.ListImpClass.class)

public class CreateOrgTests extends BaseClass{
	
   @Test(groups="smokeTest")

	public void createOrgTest() throws Throwable 
	{
//	   JsonUtility jLib = new JsonUtility();
//	   String browser = jLib.getDataFromJsonFile("browser");
//	   String url = jLib.getDataFromJsonFile("url");
//	   String username = jLib.getDataFromJsonFile("username");
//	   String password = jLib.getDataFromJsonFile("password");
	   UtilityClassObject.getTest().log(Status.INFO, "read data from Excel");
		    	//read testscript data from Excel file with random number
		  String orgName=eLib.getDataFromExcel("org", 10, 2)+jLib.getRandomNumber();
		 
	     //step 2: navigate to Organization module
	   UtilityClassObject.getTest().log(Status.INFO, "Navigate to org page"); 
	     HomePage hp=new HomePage(driver);
	     hp.getOrgLink().click();
	     
	       //step 3: click on "create Organization" button 
	     UtilityClassObject.getTest().log(Status.INFO, "Navigate to createorg page");
	     OrganizationsPage cnp=new OrganizationsPage(driver);
	     cnp.getcreateNewOrgBtn().click();
	
	     //step 4: enter all the details & create new organization
	     UtilityClassObject.getTest().log(Status.INFO, "Create a new org");
	    CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
	    
	    cnop.createOrg(orgName);
	    UtilityClassObject.getTest().log(Status.INFO, orgName + "====>Create a new org");
	     
	     //Verify Header msg Expected result
	    OrganizationInfoPage oip=new OrganizationInfoPage(driver);
	    String actOrgName=oip.getHeaderMsg().getText();
	    Assert.assertEquals(true,actOrgName.contains(orgName));
	    
//	    go back to Organiztions page
	     hp.getOrgLink().click();
	     
	    //search for Organiztion
        cnp.getSearchEdt().sendKeys(orgName);
        wLib.select(cnp.getSearchDD(), "Organization Name");
        cnp.getSearchbtn().click();
        
        By specificDelLink = By.xpath("//a[text()='" + orgName + "']/ancestor::tr//a[text()='del']");
        wLib.waitForElementPresent(driver, driver.findElement(specificDelLink)); // Use your WebDriverUtility wait
        driver.findElement(specificDelLink).click();
        driver.switchTo().alert().accept();
	   
	}

	    
	    @Test(groups="regressionTest")
		public void createOrgWithPhoneNO() throws Throwable 
		{
			    	//read testscript data from Excel file with random number
	    	 UtilityClassObject.getTest().log(Status.INFO, "read data from Excel");
			  String orgName=eLib.getDataFromExcel("org", 7, 2)+jLib.getRandomNumber();
			 String phoneNumber=eLib.getDataFromExcel("org", 7, 3);
			  
			//step 2: navigate to Organization module
			 UtilityClassObject.getTest().log(Status.INFO, "Navigate to org page"); 
		     HomePage hp=new HomePage(driver);
		     hp.getOrgLink().click();
			
		     //step 3: click on "create Organization" button 
		     OrganizationsPage cnp=new OrganizationsPage(driver);
		     cnp.getcreateNewOrgBtn().click();
		
		     //step 4: enter all the details & create new organization
		     
		     UtilityClassObject.getTest().log(Status.INFO, "Create a new org with phone num");
			    CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
			    cnop.createOrgWithPhoneNO(orgName,phoneNumber);
		     
		   //Verify PhoneNumber info Expected result
        UtilityClassObject.getTest().log(Status.INFO, "Verify phone num");
        OrganizationInfoPage oip=new OrganizationInfoPage(driver);
	    String actOrgName=oip.getHeaderMsg().getText();
	    Assert.assertEquals(true,actOrgName.contains(orgName));
	    String actPhoneNumber=oip.getPhoneNumInfo().getText();
	    Assert.assertEquals(actPhoneNumber,phoneNumber);
	    UtilityClassObject.getTest().log(Status.PASS, actPhoneNumber+"Verify the PhoneNo pass");
	}
	    
	    
	    @Test(groups="regressionTest")
		public void createOrgWithIndustries() throws Throwable 
		{
			    	//read testscript data from Excel file with random number
			  String orgName=eLib.getDataFromExcel("org", 4, 2)+jLib.getRandomNumber();
			 String industry=eLib.getDataFromExcel("org", 4, 3);
			 String type=eLib.getDataFromExcel("org", 4, 4);
			  
		     driver.findElement(By.linkText("Organizations")).click();
		
	     //step 3: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	     //step 4: enter all the details & create new organization and dropdowns
	     driver.findElement(By.name("accountname")).sendKeys(orgName);
	     WebElement wbsele1=driver.findElement(By.name("industry"));
	     Select sel1=new Select(wbsele1);
	     sel1.selectByVisibleText(industry);
	     
	     WebElement wbsele2=driver.findElement(By.name("accounttype"));
	     Select sel2=new Select(wbsele2);
	     sel2.selectByVisibleText(type);
	     
	     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	     
	   //Verify the industries and type info
	     String actIndustries=driver.findElement(By.id("dtlview_Industry")).getText();
	     if(actIndustries.equals(industry)){
	    	 System.out.println(industry+"is created==PASS");
	     }
	     else {
	    	 System.out.println(industry+"is not created==FAIL");
	     }
	     
	     String actType=driver.findElement(By.id("dtlview_Type")).getText();
	     if(actType.equals(type)){
	    	 System.out.println(type+"is created==PASS");
	     }
	     else {
	    	 System.out.println(type+"is not created==FAIL");
	     }
	 
	}
}

	    

