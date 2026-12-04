package com.comcast.crm.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewOrganizationPage {
    WebDriver driver;

    // Constructor
    public CreateNewOrganizationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Element Locators
    @FindBy(className = "dvHeaderText")
    private WebElement headerMsg;

    @FindBy(name = "accountname")
    private WebElement orgNameEdt;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    @FindBy(name = "industry")
    private WebElement industryDB;

    @FindBy(id = "phone") // or @FindBy(name = "phone")
    private WebElement phoneEdt;

    // Getters
    public WebElement getHeaderMsg() {
        return headerMsg;
    }

    public WebElement getOrgNameEdt() {
        return orgNameEdt;
    }

    public WebElement getSaveBtn() {
        return saveBtn;
    }

    public WebElement getIndustryDB() {
        return industryDB;
    }

    public WebElement getPhoneEdt() {
        return phoneEdt;
    }

    // Business Libraries / Action Methods
    public void createOrg(String orgName) {
        orgNameEdt.sendKeys(orgName);
        saveBtn.click();
    }
    
    
    public void createOrg(String orgName, String industry) {
        orgNameEdt.sendKeys(orgName);
        Select sel = new Select(industryDB);
        sel.selectByVisibleText(industry);
        saveBtn.click();
    }
    
    public void createOrgWithPhoneNO(String orgName, String phoneNumber) {
        orgNameEdt.sendKeys(orgName);
        phoneEdt.sendKeys(phoneNumber);
        saveBtn.click();
    }

    // New overloaded method with phone number
    public void createOrg(String orgName, String industry, String phoneNumber) {
        orgNameEdt.sendKeys(orgName);
        Select sel = new Select(industryDB);
        sel.selectByVisibleText(industry);
        phoneEdt.sendKeys(phoneNumber);
        saveBtn.click();
    }
}


//package com.comcast.crm.objectRepositoryUtility;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.Select;
//
//public class CreateNewOrganizationPage 
//{
//	WebDriver driver;	
//	public CreateNewOrganizationPage(WebDriver driver) {
//		this.driver=driver;
//		PageFactory.initElements(driver, this);
//	}	
//	
//@FindBy(className="dvHeaderText")	
//private WebElement headerMsg;
//
//public WebElement getHeaderMsg() {
//	return headerMsg;
//}
//
//@FindBy(name="accountname")
//private WebElement orgNameEdt;
//
//@FindBy(xpath="//input[@title='Save [Alt+S]']")
//private WebElement saveBtn;
//
//@FindBy(name="industry")
//private WebElement industryDB;
//
//public WebElement getOrgNameEdt() {
//	return orgNameEdt;
//}
//
//public WebElement getSaveBtn() {
//	return saveBtn;
//}
//
//public void createOrg(String orgName) {
//	orgNameEdt.sendKeys(orgName);
//	saveBtn.click();
//}
//public void createOrg(String orgName,String industry) {
//	orgNameEdt.sendKeys(orgName);
//	Select sel=new Select(industryDB);
//	sel.selectByVisibleText(industry);
//	saveBtn.click();
//
//}
//}