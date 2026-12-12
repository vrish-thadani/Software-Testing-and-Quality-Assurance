package com.tunerequest.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

/**
 * Configures ExtentReports HTML output under stqa/reports/.
 */
public class ExtentManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            File reportsDir = new File("../reports");
            if (!reportsDir.exists()) {
                reportsDir.mkdirs();
            }
            ExtentSparkReporter spark = new ExtentSparkReporter("../reports/ExtentReport.html");
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("TuneRequest STQA Report");
            spark.config().setReportName("TuneRequest Automated Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "TuneRequest");
            extent.setSystemInfo("Browser", "Google Chrome");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
        return extent;
    }
}
