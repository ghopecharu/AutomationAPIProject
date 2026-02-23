package com.ContactList.Utils;


import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
 

    public static ExtentReports getExtent() {

        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/APIReport.html");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            spark.config().setReportName("Contact List API Automation");
            spark.config().setDocumentTitle("API Test Results");
        }

        return extent;
       
    }

    public static void createTest(String testName) {
        ExtentTest extentTest = getExtent().createTest(testName);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void flush() {
        getExtent().flush();
    }
}
