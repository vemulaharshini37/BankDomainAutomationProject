package testClasses;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.RegistrationonPage;
import pages.UpdatedInnfoPage;
import utilities.BaseClass;
import utilities.RetryAnalyzerImplementation;

public class UpdatedInfoTest extends BaseClass
{
	@BeforeMethod
	@Parameters({"browser"})
	public void setUp(String browser) throws Exception
	{
		launchBrowser(browser);
		
	}
	 
	@Test(priority = 1, description = "UpdatedInfoTest", groups = {"smoke","regression"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
	public void UpdatedInfo() throws Exception
     {
		RegisterTest test = new RegisterTest();
		 test.registeringtheuser();
        Thread.sleep(2000);
		UpdatedInnfoPage UP = new UpdatedInnfoPage(getDriver());
	  UP.updateinfolink();
	  Thread.sleep(2000);
	  System.out.print("step1");
	  UP.updatedAddress1();
	  Thread.sleep(2000);
	  UP.updatedAddress("UpdatedA");
	  System.out.print("step2");
	  Thread.sleep(2000);
	  UP.Zipcode1();
	  Thread.sleep(2000);
	  UP.Zipcode("ZipcodeA");
	  System.out.print("step3");
	  UP.UpdateProfilebutton();
	  Thread.sleep(3000);

	  // Verify profile updated message before proceeding
	  Assert.assertTrue(getDriver().getPageSource().contains("Profile Updated"));

	  UP.updateinfolink();
	  Thread.sleep(3000);
		  String updatedData1 = UP.customername();
		   String updatedData2 = UP.Zipcodename();
		  System.out.println("Address: " + updatedData1);
		  System.out.println("Zipcode: " + updatedData2);
		  Assert.assertEquals(updatedData1,"UpdatedA", "Address update failed");
		  Assert.assertEquals(updatedData2,"ZipcodeA", "Zipcode update failed");

}
	@AfterMethod public void closeBrowser()
	 {
		 getDriver().close();
		 removeDriver();
	 }
	 
}