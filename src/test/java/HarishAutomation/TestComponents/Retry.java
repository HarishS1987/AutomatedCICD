package HarishAutomation.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer{
	
	int count = 0;
	int maxTry = 1;          //re run this fail test case 1 more time

	@Override
	public boolean retry(ITestResult result) {
		if(count < maxTry) {
			
			count++;
			return true;
		}
		
		return false;
	}

}

//retry() method run failed test case until it return true