package testClasses;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.BaseClass;
import utilities.ListenerImplementation;
import utilities.RetryAnalyzerImplementation;

@Listeners(ListenerImplementation.class)
public class LaunchTest extends BaseClass {
	@BeforeMethod
	public void setUp() {
		launchBrowser();
	}
	//BeforeClass, BeforeTest, BeforeMethod, Test , 
	@Test(retryAnalyzer = RetryAnalyzerImplementation.class)
	public void validateUrl() {
		//System.out.println("Application Launched");
		Assert.assertEquals(getPageTitle(), "Demo Web Shop1");
		Assert.assertEquals(getCurrentUrl(), "https://demowebshop.tricentis.com/");
		Assert.assertEquals(getCurrentUrl(), "https://demowebshop.tricentis.com/", "Did not match the actual and expected values");
	}
	
}
