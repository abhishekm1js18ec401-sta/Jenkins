package com.comcast.crm.objectRepositoryUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.internal.BaseClassFinder;

public class LoginPage extends WebDriverUtility {
//Rule-1 Create a seperate java class
//Rule-2 Object Creation	
//Rule-3 Object initialization	
	
WebDriver driver;	
public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
	@FindBy(name="user_name")
    private WebElement usernameEdit;
	
	@FindBy(name="user_password")
	private WebElement passwordEdit;
	
	@FindBy(id="submitButton")
	private WebElement loginbuttonEdit;

	//Rule:4 :Object Encapsulation
	public WebElement getUsernameEdit() {
		return usernameEdit;
	}

	public WebElement getPasswordEdit() {
		return passwordEdit;
	}

	public WebElement getLoginbuttonEdit() {
		return loginbuttonEdit;
	}

	//Provide Action
	public void loginToApp(String url, String username, String password)
	{
		waitUntilPageLoad(driver);
		driver.manage().window().maximize();
		driver.get(url);
		usernameEdit.sendKeys(username);
		passwordEdit.sendKeys(password);
		
		loginbuttonEdit.click();
	}

}
