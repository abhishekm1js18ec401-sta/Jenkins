package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

@Listeners(com.comcast.crm.generic.listenerUtility.ListImpClass.class)
public class InvoiceTest extends BaseClass{
@Test
public void createInvoiceTest() {
	System.out.println("execute createInvoiceTest");
	String actTitle=driver.getTitle();
	Assert.assertEquals(actTitle,"Login");
	System.out.println("step-1");
	System.out.println("step-2");
	System.out.println("step-3");
	System.out.println("step-4");
}

@Test
public void createInvoiceWithCantactTest() {
	System.out.println("execute createInvoiceWithCantactTest");
	System.out.println("step-1");
	System.out.println("step-2");
	System.out.println("step-3");
	System.out.println("step-4");
}
}
//	@Test(retryAnalyzer= com.comcast.crm.listenerUtility.RetryListenerImp.class)
//public void activateSim() {
//	System.out.println("execute createInvoiceTest");
//	Assert.assertEquals("", "Login");
//	System.out.println("step-1");
//	System.out.println("step-2");
//	System.out.println("step-3");
//	System.out.println("step-4");
//}

