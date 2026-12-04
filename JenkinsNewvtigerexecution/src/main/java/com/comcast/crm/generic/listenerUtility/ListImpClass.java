package com.comcast.crm.generic.listenerUtility;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
public class ListImpClass implements ITestListener, ISuiteListener {
    public ExtentReports report;
    public static ExtentTest test;

    @Override
    public void onStart(ISuite suite) {
        System.out.println("Report configuration");
        String time = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

        ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_" + time + ".html");
        spark.config().setDocumentTitle("CRM Test Suite Results");
        spark.config().setReportName("CRM Report");
        spark.config().setTheme(Theme.DARK);

        report = new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("OS", System.getProperty("os.name"));
        report.setSystemInfo("BROWSER", "CHROME");
    }

    @Override
    public void onFinish(ISuite suite) {
        System.out.println("Report backup");
        if (report != null) {
            report.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println("====" + methodName + "====START====");
        test = report.createTest(methodName);
        UtilityClassObject.setTest(test);
        UtilityClassObject.getTest().log(Status.INFO, methodName + " ==STARTED==");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        System.out.println("====" + methodName + "====END====");
        UtilityClassObject.getTest().log(Status.PASS, methodName + " ==COMPLETED==");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String time = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

        // Use ThreadLocal driver for parallel safety
        TakesScreenshot eDriver = (TakesScreenshot) UtilityClassObject.getDriver();
        String filePath = eDriver.getScreenshotAs(OutputType.BASE64);

        UtilityClassObject.getTest().addScreenCaptureFromBase64String(filePath, testName + "_" + time);
        UtilityClassObject.getTest().log(Status.FAIL, testName + " ==FAILED==");
        UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        UtilityClassObject.getTest().log(Status.SKIP, testName + " ==SKIPPED==");
        UtilityClassObject.getTest().log(Status.SKIP, result.getThrowable());
    }
//public class ListImpClass implements ITestListener,ISuiteListener
//{
//	public ExtentSparkReporter spark;
//	public ExtentReports report;
//	public static ExtentTest test;
//	
//	public void onStart(ISuite suite) {
//		System.out.println("Report configuration");
//		String time=new Date().toString().replace(" ", "_").replace(":", "_");
//		
//		//Spark report config
//    	ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
//    	spark.config().setDocumentTitle("CRM Test Suite Results");
//    	spark.config().setReportName("CRM Report");
//    	spark.config().setTheme(Theme.DARK);
//    	
//    //add Env information and create test
//    	 report=new ExtentReports();
//    	report.attachReporter(spark);
//    	report.setSystemInfo("OS", "Windows-10");
//    	report.setSystemInfo("BROWSER", "CHROME-100");
//	}
//
//	public void onFinish(ISuite suite) {
//		System.out.println("Report backup");
//		report.flush();
//	}
//
//	public void onTestStart(ITestResult result) {
//		System.out.println("===="+result.getMethod().getMethodName()+"====START====");
//		 test=report.createTest(result.getMethod().getMethodName());
//		 UtilityClassObject.setTest(test);
//		 test.log(Status.INFO, result.getMethod().getMethodName()+"==STARTED===");
//		
//	}
//
//	public void onTestSuccess(ITestResult result) {
//        System.out.println("===="+result.getMethod().getMethodName()+"====END====");
//        test.log(Status.PASS, result.getMethod().getMethodName()+"==COMPLETED===");
//	}
//
//	public void onTestFailure(ITestResult result) {
//        String testName=result.getMethod().getMethodName();
//EventFiringWebDriver edriver=new EventFiringWebDriver(BaseClass.sdriver);
//        TakesScreenshot eDriver=(TakesScreenshot) BaseClass.sdriver;
//        String filePath=eDriver.getScreenshotAs(OutputType.BASE64);
//		
//		String time=new Date().toString().replace(" ", "_").replace(":", "_");
//		test.addScreenCaptureFromBase64String(filePath,testName+"_"+time);
//		test.log(Status.FAIL, result.getMethod().getMethodName()+"==FAIL===");
//	}
//		try {
//			FileUtils.copyFile(srcFile, new File("./screenshot/"+testName+ "+"+time+".png"));
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
	

//	public void onTestSkipped(ITestResult result) {
// 
//	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	public void onTestFailedWithTimeout(ITestResult result) {

	}

	public void onStart(ITestContext context) {

	}

	public void onFinish(ITestContext context) {

	}

}
