package com.example.demo.Utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.springframework.stereotype.Component;
import org.testng.*;

import java.util.Date;

@Component
public class ExtentListener implements ITestListener, ISuiteListener {
    public static ExtentTest test;
    public static ThreadLocal<ExtentTest> testReport = new ThreadLocal<>();
    static Date d = new Date();
    static String fileName = "Extent_" + d.toString().replace(":", "_").replace(" ", "_") + ".html";
    private static ExtentReports extent = ExtentManager.createInstance(".\\reports\\" + fileName);

    public static ExtentTest getExtent() {
        return testReport.get();
    }

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName() + result.getMethod().getMethodName());
        testReport.set(test);
    }


    public void onTestSuccess(ITestResult result) {

        String methodName = result.getMethod().getMethodName();
        String logText = "<b>" + "TEST CASE:- " + methodName.toUpperCase() + " PASSED" + "</b>";
        Markup m = MarkupHelper.createLabel(logText, ExtentColor.GREEN);
        getExtent().pass(m);

    }


    public void onConfigurationStart(ITestResult itr) {
        if (testReport.get() == null) {
            test = extent.createTest(itr.getTestClass().getName()
                    + " (config: " + itr.getMethod().getMethodName() + ")");
            testReport.set(test);
        }
    }

//    public void onTestFailure(ITestResult result) {
//
//        /// test.fail(result.getThrowable().getMessage());
//        try {
//            ExtentManager.captureScreenshot();
//        } catch (IOException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//        String methodName = result.getMethod().getMethodName();
//        String logText = "<b>" + "TEST CASE:- " + methodName.toUpperCase() + " FAILED" + "</b>";
//
//        getExtent().fail("<b><font color=red>" + "Screenshot of failure" + "</font></b><br>",
//                MediaEntityBuilder.createScreenCaptureFromPath(ExtentManager.fileName).build());
//
//        Markup m = MarkupHelper.createLabel(logText, ExtentColor.RED);
//        getExtent().log(Status.FAIL, m);
//
//    }

    public void onTestSkipped(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        String logText = "<b>" + "Test Case:- " + methodName + " Skipped" + "</b>";
        Markup m = MarkupHelper.createLabel(logText, ExtentColor.YELLOW);
        getExtent().skip(m);

    }

    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }

    }

    public void onStart(ISuite suite) {
        // TODO Auto-generated method stub

    }

    // String messageBody;
//    public void onFinish(ISuite suite) {
//
//
//        MonitoringMail mail = new MonitoringMail();
//
//
//        try {
//            messageBody = "http://" + InetAddress.getLocalHost().getHostAddress()
//                    + ":8080/job/PlaywrightProject/Extent_20Reports/";
//        } catch (UnknownHostException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//
//        try {
//            mail.sendMail(TestConfig.server, TestConfig.from, TestConfig.to, TestConfig.subject, messageBody);
//        } catch (AddressException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (MessagingException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//
//
//    }
}

