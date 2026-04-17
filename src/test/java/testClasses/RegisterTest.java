package testClasses;
import utilities.ReadExcelData;
import pages.RegistrationonPage;


import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.RegistrationonPage;
import utilities.BaseClass;
import utilities.ListenerImplementation;
import utilities.RetryAnalyzerImplementation;

@Listeners(ListenerImplementation.class)
public class RegisterTest extends BaseClass
{
	//RegistrationonPage homepage;
	
	@BeforeMethod(alwaysRun = true)
	@Parameters({"browser"})
	public void setUp(String browser)
	{
		launchBrowser(browser);
	}
	@Test(priority = 1, description = "Validating register Link", groups = {"regression"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
	public void validatingRegistrationLink()
	{
		RegistrationonPage registrationPage = new RegistrationonPage(getDriver());
		registrationPage.registerlink();
		System.out.print(getCurrentUrl());
		Assert.assertTrue(getCurrentUrl().contains("https://parabank.parasoft.com/parabank/register.htm"));
		
	}
	
	@Test( priority = 0,description = "Registering into the page", groups = {"smoke"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
	public String registeringtheuser() throws Exception
	{
		int rowNum = 1;

		RegistrationonPage registrationPage = new RegistrationonPage(getDriver());
		registrationPage.registerlink();
		String FirstnameField = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 0);
		registrationPage.enterFirstName(FirstnameField );
		String Lastnamefield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 1);
		registrationPage.enterlastname(Lastnamefield);
		String adressfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 2);
		registrationPage.adress(adressfield);
		String cityfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 3);
		registrationPage.city(cityfield);
		String statefield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 4);
		registrationPage.state(statefield);
		String zipcodefield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 5);
		registrationPage.zipcode(zipcodefield);
		String phonenumberfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 6);
		registrationPage.phonenumber(phonenumberfield);
		String ssnfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 7);
		registrationPage.ssn(ssnfield);
		String usernamefield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 8);
		String usernameforlogin = usernamefield + System.currentTimeMillis();
		registrationPage.username(usernameforlogin);

		String pwdfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 9);
		registrationPage.pwd(pwdfield);
		String confirmpwdfield = ReadExcelData.getCellData("./TestData/TestData.xlsx", "Sheet1", rowNum, 10);
		registrationPage.confirmpwd(confirmpwdfield);
		registrationPage.submitbutton();
	   registrationPage.messageafterregister();
	   Assert.assertTrue(getDriver().getPageSource().contains("Your account was created successfully"));
	   return usernameforlogin;
	}
		 @AfterMethod public void closeBrowser() 
		 { 
			 getDriver().close();
			 removeDriver();
		 }
		 
	 
}