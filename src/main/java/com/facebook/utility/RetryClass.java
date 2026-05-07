package com.facebook.utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryClass implements IRetryAnalyzer {

    int count = 0;
    int maxRetry = 2;

    @Override
    public boolean retry(ITestResult arg0) {

        if (count < maxRetry) {
            count++;
            return true;
        }
        return false;

    }
}
