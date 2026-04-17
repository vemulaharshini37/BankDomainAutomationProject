package testClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.DefectPage;
import utilities.BaseClass;
import utilities.RetryAnalyzerImplementation;

public class Defect_Test extends BaseClass {
	@BeforeMethod
	@Parameters({"browser"})
	public void setUp(String browser) {
		launchBrowser(browser);
	}
	@Test( priority = 0,description = "Defect_retest1", groups = {"regression"}, enabled = false, retryAnalyzer = RetryAnalyzerImplementation.class)
	  public void Defect1() throws Exception
	  {
		FundTransferTest FT = new FundTransferTest();
		FT.fundtransfer();
		DefectPage dp = new DefectPage(getDriver());
		dp.AccountBalancelink();
		dp.IDlink();
		WebElement availableBalance = getDriver().findElement(By.xpath("//td[text()='$515.50']"));
		scrollToAnElement(availableBalance);
	Assert.assertEquals(availableBalance.getText(), "$515.50");

	}

@AfterMethod
		  public void closeBrowser()
		  {
	       getDriver().close();
	       removeDriver();
		  }
		 
	

}
