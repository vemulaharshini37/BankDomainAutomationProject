package testClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.RequestLoanPage;
import utilities.BaseClass;
import utilities.RetryAnalyzerImplementation;

public class RequestLoanApplicationTest extends BaseClass
{
	@BeforeMethod
	@Parameters({"browser"})
	public void setUp(String browser)
	{
		launchBrowser(browser);
	}
	 
	@Test(priority = 1, description = "Validating register Link", groups = {"regression"}, enabled = true, retryAnalyzer = RetryAnalyzerImplementation.class)
	public void LoanApp() throws Exception
     {
		RegisterTest test = new RegisterTest();
        test.registeringtheuser();
          Thread.sleep(2000);
          RequestLoanPage rlp = new RequestLoanPage(getDriver());
          rlp.Requestloanlink();
          rlp.LoanAmountField("10");
          rlp.downpaymentfield1("10");
          WebElement dropdownElement = getDriver().findElement(By.xpath("//Select[@id=\"fromAccountId\"]"));
          selectDropdownByIndex(dropdownElement, 0);
          rlp.applynowbutton();
          String lmsg = rlp.loansuccessmsg();
          System.out.print("jijijij "+lmsg);
          Assert.assertEquals(rlp.loansuccessmsg().trim(), "Approved");
          }

	@AfterMethod public void closeBrowser()
	 {
		 getDriver().close();
		 removeDriver();
	 }
	 
     }
	


