package testClasses;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.Fundtransferpage;
import utilities.BaseClass;
import utilities.ListenerImplementation;
import utilities.RetryAnalyzerImplementation;

@Listeners(ListenerImplementation.class)
public class FundTransferTest extends BaseClass
	{
		//RegistrationonPage homepage;
		
		@BeforeMethod
		@Parameters({"browser"})
		public void setUp(String browser)
		{
			launchBrowser(browser);
		}
		 
		@Test(priority = 1, description = "Fund Transfer", groups = {"regression","smoke"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
		public void fundtransfer() throws Exception
	     {
			RegisterTest test = new RegisterTest();
	        test.registeringtheuser();
	          Thread.sleep(2000);

			Fundtransferpage ff = new Fundtransferpage(getDriver());
			ff.Transfer_Fund();
			Thread.sleep(300);
			ff.amountfield(123);
			Thread.sleep(300);
			ff.Transferbutton();
			Thread.sleep(300);
			ff.TransferComplete();
          Thread.sleep(300);

		}
		@AfterMethod public void closeBrowser()
		 {
			 getDriver().close();
			 removeDriver();
		 }
		 
}

