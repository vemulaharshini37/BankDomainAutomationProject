package testClasses;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.RegistrationonPage;
import utilities.BaseClass;
import utilities.ListenerImplementation;
import utilities.ReadExcelData;
import utilities.RetryAnalyzerImplementation;

@Listeners(ListenerImplementation.class)

public class LoginTest extends BaseClass 
{
	@BeforeMethod
	@Parameters({"browser"})
	public void setUp(String browser)
	{
		launchBrowser(browser);
		//homepage = new RegistraionPage(driver);
		//lp = new LoginPage(driver);
	}
	
	@Test( priority = 0,description = " verifying the login page", groups = {"regression"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
	  public void Registerandlogin() throws Exception
	  {
		RegisterTest test = new RegisterTest();
		String usernameforlogin = test.registeringtheuser();
          Thread.sleep(2000);
		int rowNum = 1;
		RegistrationonPage registrationPage = new RegistrationonPage(getDriver());
		registrationPage.homebutton();
		registrationPage.Logoutbutton();
        Thread.sleep(2000);
      //String usernameforloginp = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 8);
		registrationPage.usernamefieldforlogin(usernameforlogin);

		String passwordforloginp = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 9);
		registrationPage.pwdforlogin(passwordforloginp);
		registrationPage.loginlink();
		Thread.sleep(3000);

	 }
	
  @AfterMethod
		  public void closeBrowser()
		  {
	  getDriver().close();
		 removeDriver();
		  }
		 
		 
}
