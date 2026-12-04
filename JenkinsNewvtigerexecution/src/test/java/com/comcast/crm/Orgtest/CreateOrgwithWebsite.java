package com.comcast.crm.Orgtest;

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

public class CreateOrgwithWebsite {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\abhis\\OneDrive\\Desktop\\commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");	
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		
		//generate the random Number
		Random random=new Random();
		  int randomInt=random.nextInt(2000);
		
		    	
		    	//read testscript data from Excel file
		    	FileInputStream	fis1=new FileInputStream("C:\\Users\\abhis\\Downloads\\data\\testScriptdata.xlsx");

				Workbook wb=WorkbookFactory.create(fis1);
				
				Sheet sh=wb.getSheet("org");
				Row row=sh.getRow(10);
				String orgName=row.getCell(2).toString()+randomInt; 
				String Website=row.getCell(3).getStringCellValue();
				wb.close();
				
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
	    driver.get("http://49.249.29.4:8888/index.php");
	     
	     driver.findElement(By.name("user_name")).sendKeys("admin");
	     driver.findElement(By.name("user_password")).sendKeys("admin");
	     driver.findElement(By.id("submitButton")).click();
	     
	     //step 2: navigate to Organization module
	     driver.findElement(By.linkText("Organizations")).click();
		
	     //step 3: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	     //step 4: enter all the details & create new organization
	     driver.findElement(By.name("accountname")).sendKeys(orgName);
	     
	     driver.findElement(By.name("website")).sendKeys(Website);
	     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	   //Verify Website info Expected result
	     String actWebsite=driver.findElement(By.id("mouseArea_Website")).getText();
	     if(actWebsite.contains(Website)){
	    	 System.out.println(Website+"is created==PASS");
	     }
	     else {
	    	 System.out.println(Website+"is not created==FAIL");
	     }
	     
	     
	     //step 5:Logout
	     driver.quit();
	}

}
