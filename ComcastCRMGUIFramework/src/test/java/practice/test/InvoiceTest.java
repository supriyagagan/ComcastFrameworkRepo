package practice.test;

import org.testng.annotations.Test;

public class InvoiceTest  {
		@Test(retryAnalyzer = com.comcast.crm.listenerutility.RetryListenerImp.class)
		public void activateSim() {
			System.out.println("execute activateSim");
			//Assert.assertEquals("", "login");
			System.out.println("step-1");
			System.out.println("step-2");
			System.out.println("step-3");
			System.out.println("step-4");
			
		}
}
