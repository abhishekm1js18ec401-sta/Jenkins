package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateContactTest {

	public static void main(String[] args) throws Throwable 
	{
		/* Create Object*/
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		
		
		
		//read common data from Json file
		
		String BROWSER=fLib.getDataFromPropertiesFile("browser");
		String URL=fLib.getDataFromPropertiesFile("url");	
		String USERNAME=fLib.getDataFromPropertiesFile("username");
		String PASSWORD=fLib.getDataFromPropertiesFile("password");
		
		//generate the random Number
		Random random=new Random();
		  int randomInt=random.nextInt(1000);
		
		    	
		    	//read testscript data from Excel file
		String LastName=eLib.getDataFromExcel("contact", 1, 2)+randomInt;
		
				
		//In propertyfile if you change the browser name ,we can able to run the script with different browser		
				 WebDriver driver=null;
				    
				    if(BROWSER.equals("chrome")) {
				    	driver=new ChromeDriver();
				    }else if(BROWSER.equals("firefox")) {
				    	driver=new FirefoxDriver();
				    }else if(BROWSER.equals("edge")) {
				    	driver=new EdgeDriver();	
		    }
				    
          //step 1: login to app
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.get(URL);
	     
	     driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	     driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	     driver.findElement(By.id("submitButton")).click();
	     
	     //step 2: navigate to Contacts module
	     driver.findElement(By.linkText("Contacts")).click();
		
	     //step 3: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	     //step 4: enter all the details & create new organization
	     driver.findElement(By.name("lastname")).sendKeys(LastName);
		     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	   //Verify LastName info Expected result
	     String actLastName=driver.findElement(By.id("dtlview_Last Name")).getText();
	     if(actLastName.equals(LastName)){
	    	 System.out.println(LastName+"is created==PASS");
	     }
	     else {
	    	 System.out.println(LastName+"is not created==FAIL");
	     }
	     
	     
	     //step 5:Logout
	     driver.quit();
	}

}
