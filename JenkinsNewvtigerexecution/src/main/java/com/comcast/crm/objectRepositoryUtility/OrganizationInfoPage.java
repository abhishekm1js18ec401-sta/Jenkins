package com.comcast.crm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
	WebDriver driver;	
	public OrganizationInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
@FindBy(className="dvHeaderText")
private WebElement headerMsg;

//Replace this XPath with the actual phone number locator
@FindBy(id = "dtlview_Phone")
private WebElement phoneNumInfo;

public WebElement getHeaderMsg() {
	return headerMsg;
}


public WebElement getPhoneNumInfo() {
	return phoneNumInfo;
}


}
