package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class ListenerImplementation implements ITestListener {
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName());
		System.out.println("Test Started");
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
		System.out.println(result.getName());

	}

	@Override
	public void onTestFailure(ITestResult result) {
	    try {
	        Object testClass = result.getInstance();
	        if (testClass instanceof BaseClass) {
	            WebDriver driver = ((BaseClass) testClass).getDriver();
	            if (driver != null) {
	                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	                File destFile = new File("./Screenshots/" + result.getName() + "_" + System.nanoTime() + ".png");
	                Files.copy(src, destFile);
	                System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
	            } else {
	                System.out.println("Driver is null, cannot capture screenshot for: " + result.getName());
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped");

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
	{
		System.out.println(result.getName());

	}

	@Override
	public void onStart(ITestContext context)
	{
	    System.out.println("Execution Started");

	}

	@Override
	public void onFinish(ITestContext context)
	{
	    System.out.println("Execution Completed");

	}
}