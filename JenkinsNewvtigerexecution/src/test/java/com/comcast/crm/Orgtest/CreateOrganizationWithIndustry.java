package com.comcast.crm.Orgtest;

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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationWithIndustry {

	public static void main(String[] args) throws Throwable, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\abhis\\OneDrive\\Desktop\\commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");	
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		
		//generate the random Number
		Random random=new Random();
		  int randomInt=random.nextInt(1000);
		
		    	
		    	//read testscript data from Excel file
		    	FileInputStream	fis1=new FileInputStream("C:\\Users\\abhis\\Downloads\\data\\testScriptdata.xlsx");

				Workbook wb=WorkbookFactory.create(fis1);
				
				Sheet sh=wb.getSheet("org");
				Row row=sh.getRow(4);
				String orgName=row.createCell(2).toString()+randomInt; 
				String induestry=row.getCell(3).toString();
				String type=row.getCell(4).toString();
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
	
	     //step 4: enter all the details & create new organization and dropdowns
	     driver.findElement(By.name("accountname")).sendKeys(orgName);
	     WebElement wbsele1=driver.findElement(By.name("industry"));
	     Select sel1=new Select(wbsele1);
	     sel1.selectByVisibleText(induestry);
	     
	     WebElement wbsele2=driver.findElement(By.name("accounttype"));
	     Select sel2=new Select(wbsele2);
	     sel2.selectByVisibleText(type);
	     
	     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	     
	   //Verify the industries and type info
	     String actIndustries=driver.findElement(By.id("dtlview_Industry")).getText();
	     if(actIndustries.equals(induestry)){
	    	 System.out.println(induestry+"is created==PASS");
	     }
	     else {
	    	 System.out.println(induestry+"is not created==FAIL");
	     }
	     
	     String actType=driver.findElement(By.id("dtlview_Type")).getText();
	     if(actType.equals(type)){
	    	 System.out.println(type+"is created==PASS");
	     }
	     else {
	    	 System.out.println(type+"is not created==FAIL");
	     }
	     //step 5:Logout
	     driver.quit();
	}

}
