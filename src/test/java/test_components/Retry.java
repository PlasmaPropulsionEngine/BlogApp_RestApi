package test_components;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer{

	int count=0;
	int maxtry=1;
	
	@Override
	public boolean retry(ITestResult arg0) 
	{
		if(count<maxtry)
		{
			return true;

		}
		
		return false;
	}

}
