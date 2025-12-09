package com.framework.utils;

import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

//    public static ExtentReports getInstance() {
//        if (extent == null) {
//            ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("reports/extent.html");
//            htmlReporter.config().setTheme(Theme.STANDARD);
//            extent = new ExtentReports();
//           // extent.attachReporter(htmlReporter);
//        }
//        return extent;
//    }
}
