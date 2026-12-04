package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws Throwable 
	{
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
				Row row=sh.getRow(4);
				String LastName=row.getCell(2).toString()+randomInt;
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
	     driver.findElement(By.linkText("Contacts")).click();
		
	     //step 3: click on "create Organization" button 
	     driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	     //step 4: enter all the details & create new organization
	     Date dateObj=new Date();
	      
	      SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
	      String startDate=sim.format(dateObj);
	      
	      
	      Calendar cal=sim.getCalendar();
	      cal.add(Calendar.DAY_OF_MONTH,30);
	      String endDate=sim.format(cal.getTime());
	      
	     driver.findElement(By.name("lastname")).sendKeys(LastName);
	     driver.findElement(By.name("support_start_date")).clear();
	     driver.findElement(By.name("support_start_date")).sendKeys(startDate);
	     
	     driver.findElement(By.name("support_end_date")).clear();
	     driver.findElement(By.name("support_end_date")).sendKeys(endDate);
		     
	     driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	     
	     
	   //Verify StartDate info Expected result 
	     String actstartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
	     if(actstartDate.equals(startDate)){
	    	 System.out.println(startDate+"is created==PASS");
	     }
	     else {
	    	 System.out.println(startDate+"is not created==FAIL");
	     }
	   //Verify EndDate info Expected result 
	     String actendDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
	     if(actendDate.equals(endDate)){
	    	 System.out.println(endDate+"is created==PASS");
	     }
	     else {
	    	 System.out.println(endDate+"is not created==FAIL");
	     }
	     
	     
	     //step 5:Logout
	     driver.quit();

	}

}
