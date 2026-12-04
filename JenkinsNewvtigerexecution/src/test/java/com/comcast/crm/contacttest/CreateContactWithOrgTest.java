package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.spi.FileSystemProvider;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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

public class CreateContactWithOrgTest {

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
				
				Sheet sh=wb.getSheet("contact");
				Row row=sh.getRow(7);
				String orgName=row.getCell(2).toString()+randomInt;
				String contactLastName=row.getCell(3).getStringCellValue();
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
	     
	     //step 2: navigate to Contacts module
	     driver.findElement(By.linkText("Organizations")).click();
		
	     //step 3: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	
	     //step 4: enter all the details & create new organization
	     driver.findElement(By.name("accountname")).sendKeys(orgName);
		     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	   //Verify Header info Expected result
	     String headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	     if(headerinfo.contains(orgName)){
	    	 System.out.println(orgName+"is created==PASS");
	     }
	     else {
	    	 System.out.println(orgName+"is not created==FAIL");
	     }
	     
	     //step 5: navigate to contact module
	     driver.findElement(By.linkText("Contacts")).click();
		
	     //step 6: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	     //step 7: enter all the details & create new organization
	     driver.findElement(By.name("lastname")).sendKeys(contactLastName);
	     driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
	     
	     //switch to child window
	     Set<String>set=driver.getWindowHandles();
	    Iterator<String> it=set.iterator();
	    
	    while(it.hasNext()) {
	    String windowId=it.next();
	    driver.switchTo().window(windowId);
	    
	    String actUrl =driver.getCurrentUrl();
	    if(actUrl.contains("module=Accounts")) {
	    	break;
	    }
	    }
		 driver.findElement(By.name("search_text")).sendKeys(orgName);
		 driver.findElement(By.name("search")).click();
		 driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
		 
		 //switch to parent window
		 Set<String>set1=driver.getWindowHandles();
		    Iterator<String> it1=set1.iterator();
		    
		    while(it1.hasNext()) {
		    String windowId=it1.next();
		    driver.switchTo().window(windowId);
		    
		    String actUrl =driver.getCurrentUrl();
		    if(actUrl.contains("contacts&action")) {
		    	break;
		    }
		    }
	     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	   //Verify header contactLastName info Expected result
	     headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	     if(headerinfo.contains(contactLastName)){
	    	 System.out.println(contactLastName+"is created==PASS");
	     }
	     else {
	    	 System.out.println(contactLastName+"is not created==FAIL");
	     }
	     
	   //Verify header orgName info Expected result
	    String actOrgName=driver.findElement(By.id("mouseArea_Organization Name")).getText();
	     if(actOrgName.contains(orgName)){
	    	 System.out.println(orgName+"is created==PASS");
	     }
	     else {
	    	 System.out.println(orgName+"is not created==FAIL");
	     }
	     driver.quit();
	     }
	     
	    
	}
