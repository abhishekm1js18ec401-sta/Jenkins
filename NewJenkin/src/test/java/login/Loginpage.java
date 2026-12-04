package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import utility.FileUtility;

public class Loginpage {
@Test
	public  void getdata() throws Throwable {
//		FileUtility fLib=new FileUtility();
//		String BROWSER=fLib.getDataFromPropertiesFile("browser");
//		String URL=fLib.getDataFromPropertiesFile("url");	
//		String USERNAME=fLib.getDataFromPropertiesFile("username");
//		String PASSWORD=fLib.getDataFromPropertiesFile("password");
		String Browser=System.getProperty("browser");
		String Url=System.getProperty("url");
		String un=System.getProperty("un");
		String pwd=System.getProperty("pwd");
		
		System.out.println(Browser);
		System.out.println(Url);
		System.out.println(un);
		System.out.println(pwd);
		
		WebDriver driver=null;
		if(Browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		System.out.println(Browser);
		driver.get(Url);
		driver.findElement(By.name("user_name")).sendKeys(un);
		driver.findElement(By.name("pwd")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[text()='login']")).click();
		System.out.println("test");
	}

}
