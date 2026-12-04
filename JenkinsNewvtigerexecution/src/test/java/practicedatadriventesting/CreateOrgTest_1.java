package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgTest_1 {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\abhis\\OneDrive\\Desktop\\commondata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");	
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
//	System.out.println(BROWSER);
//	System.out.println(URL);
//	System.out.println(USERNAME);
//	System.out.println(PASSWORD);
//		Scanner s=new Scanner(System.in);
//	    System.out.println("BROWSER");
//	    String browser=s.next();
	    //Runtime polymorphism
	    WebDriver driver=null;
	    
	    if(BROWSER.equals("chrome")) {
	    	driver=new ChromeDriver();
	    }else if(BROWSER.equals("firefox")) {
	    	driver=new FirefoxDriver();
	    }else if(BROWSER.equals("edge")) {
	    	driver=new EdgeDriver();
	    }
	    //
      driver=new FirefoxDriver();
     driver.get("http://49.249.29.4:8888/index.php");
     
     driver.findElement(By.name("user_name")).sendKeys("admin");
     driver.findElement(By.name("user_password")).sendKeys("admin");
     driver.findElement(By.id("submitButton")).click();
     
     driver.findElement(By.linkText("Organizations")).click();
     driver.quit();
	}


}
