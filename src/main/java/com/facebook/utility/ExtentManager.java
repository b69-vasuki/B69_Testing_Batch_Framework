package com.facebook.utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
    
            ExtentSparkReporter spark = new ExtentSparkReporter("B69_Framework/reports/ExtentReport.html");
            spark.config().setReportName("Automation Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("abc", "Senior Software Engineer");
        }
        return extent;
    }

}
