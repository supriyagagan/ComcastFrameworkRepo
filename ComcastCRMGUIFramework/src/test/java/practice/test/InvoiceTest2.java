package practice.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.comcast.basetest.BaseClass;



public class InvoiceTest2 extends BaseClass {
		@Test
		public void createInvoiceTest() {
			System.out.println("execute activateSim");
			String acttitle= driver.getTitle();
			Assert.assertEquals(acttitle, "login");
			System.out.println("step-1");
			System.out.println("step-2");
			System.out.println("step-3");
			System.out.println("step-4");
			
		}
	
		@Test
		public void createInvoiceWithContactTest() {
			
			System.out.println("execute createInvoiceWithContactTest");
			System.out.println("step-1");
			System.out.println("step-2");
			System.out.println("step-3");
			System.out.println("step-4");
		}
}
