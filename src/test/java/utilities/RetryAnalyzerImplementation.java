package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer{
	private int MaxCount = 1, retrycount = 2;
	@Override
	public boolean retry(ITestResult result) {
		if (!result.isSuccess()) {
			if(retrycount< MaxCount) {
				retrycount++;
				System.out.println(result.getName());
				return true;
			}
		}
		return false;
	}
}
