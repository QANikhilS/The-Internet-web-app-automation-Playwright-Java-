package com.Internet.Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;

    private static final int maxRetryCount = 2;

    @Override
    public boolean retry(ITestResult result) 
    {
        if (retryCount < maxRetryCount) 
        {
            retryCount++;

            System.out.println("Retrying Test Case: " + result.getName() + " | Retry Attempt: " + retryCount);
            return true;
        }
       return false;
    }
}