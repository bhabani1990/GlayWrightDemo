package com.example.demo.TestCases;

import com.example.demo.Utility.*;
import com.example.demo.pages.EmployeeDetailsPage;
import com.example.demo.pages.HomePage;
import com.example.demo.pages.LoginPage;
import com.example.demo.pages.PracticePage;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.Video;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootTest
@Listeners(com.example.demo.Utility.ExtentListener.class)
public class PracticeTest extends AbstractTestNGSpringContextTests {

    private static final Logger logger = LoggerFactory.getLogger(com.example.demo.TestCases.LoginTest.class);
    @Autowired
    PracticePage practicePage;
    String actualName;
    @Value("${practice.url}")
    private String url;
    @Autowired
    private Page page;
    @Autowired
    private HomePage homePage;
    @Autowired
    private LoginPage loginPage;
    @Autowired
    private EmployeeDetailsPage employeeDetailsPage;
    @Autowired
    private BrowserContext context;
    private Path traceFile;

    @BeforeMethod
    public void setUp() {

        // ✅ Start tracing for this test
        traceFile = Paths.get("traces", "trace-" + System.currentTimeMillis() + ".zip");
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true)
        );
        page.navigate(url);
        StepLogger.log("Navigated to URL: " + url);
        logger.info("All is well");

    }

    @Test(threadPoolSize = 2, invocationCount = 2)
    public void PracTest() {
        //practicePage.alertAcceptType();
        //practicePage.alertConformationAcceptType();
        practicePage.alertConformationAcceptType2();
        ExtentListener.getExtent().info("Alert is accepted");
    }

    @Test(threadPoolSize = 2, invocationCount = 2)
    public void PractestNew() throws InterruptedException {
        practicePage.validateTab2();

    }

    @Test
    public void Practest2() throws InterruptedException {
        practicePage.validateTab2();

    }

    @Test
    public void Practest3() throws InterruptedException {
        practicePage.validateWindow();

    }

    @Test
    public void Practest4() throws InterruptedException {
        practicePage.mouseOverTest();
        ExtentListener.getExtent().info("MouseHover successful");

    }

    @Test
    public void Practest5() throws InterruptedException {
        practicePage.mouseDoubleClick();
        ExtentListener.getExtent().info("Double CLick  successful");
        Thread.sleep(5000);

    }

    @Test
    public void dragAndDropTest() throws InterruptedException {
        practicePage.testDragDrop();
        ExtentListener.getExtent().info("Drag and Drop successful");
        Thread.sleep(5000);
        ScreenshotUtils.logWithScreenshot(page, "Drag and Drop successful with screenshot: ");

    }

    @Test
    public void testAlertAssert() {
        practicePage.alertExplore();
    }

    @Test
    public void testDropDownValues() throws InterruptedException {
        practicePage.testDropDown();
        Thread.sleep(10000);
    }

    @Test
    public void uploadFile() throws InterruptedException {
        practicePage.uploadFileTestNew();
    }

    @Test
    public void menuItems() throws InterruptedException {
        practicePage.testCheckBoxRadioButton();
        ExtentListener.getExtent().info("Radio Button and Checkboxes selected successfully");
        ScreenshotUtils.logWithScreenshot(page, "Capture screenshot");
    }

    @Test
    public void shadowDOMTest() {
        practicePage.shadoDOMTest();
    }

    @Test
    public void setCalenderTest() {
        practicePage.calenderTest();
    }

    @Test
    public void setColor() throws InterruptedException {

        practicePage.multiSelectColor();
        Thread.sleep(10000);
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (page != null) {
                // Close page so video gets finalized
                page.close();

                // Get recorded video
                Video video = page.video();
                if (video != null) {
                    Path videoPath = video.path();
                    logger.info("Test video saved at: {}", videoPath);

                    // Attach to Extent Report
                    ExtentListener.getExtent().info("Test Video: " + videoPath.toAbsolutePath());
                    ExtentListener.getExtent().addScreenCaptureFromPath(videoPath.toAbsolutePath().toString());
                }
            }

            // ✅ Stop tracing & save to zip
            context.tracing().stop(new Tracing.StopOptions().setPath(traceFile));
            logger.info("Trace saved at: {}", traceFile);

            // Add clickable link to report
            ExtentListener.getExtent().info("Trace File: <a href='"
                    + traceFile.toAbsolutePath()
                    + "' target='_blank'>Open Trace</a>");

        } catch (Exception e) {
            logger.error("Error while saving video: ", e);
        }
    }
}

