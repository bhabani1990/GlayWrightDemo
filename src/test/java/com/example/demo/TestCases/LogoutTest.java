package com.example.demo.TestCases;


import com.example.demo.Utility.ExtentListener;
import com.example.demo.Utility.ScreenshotUtils;
import com.example.demo.Utility.StepLogger;
import com.example.demo.pages.HomePage;
import com.example.demo.pages.LoginPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootTest
@Listeners(com.example.demo.Utility.ExtentListener.class)
public class LogoutTest extends AbstractTestNGSpringContextTests {

    private static final Logger logger = LoggerFactory.getLogger(LogoutTest.class);

    @Value("${playwright.url}")
    private String url;

    @Autowired
    private HomePage homePage;

    @Autowired
    private LoginPage loginPage;

    @Autowired
    private BrowserContext context;  // shared across all tests

    private Page page;                // page per test
    private Path traceFile;

    @BeforeMethod
    public void setUp() {
        context.clearCookies();
        // ✅ Create a new page per test
        page = context.newPage();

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

    @Test
    public void LogTest() {
        Locator loginButton = page.locator("button:has-text('Login')");
        loginButton.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(60000));
        homePage.clickLogin();
        loginPage.performLogin("admin", "password");
        logger.info("Done");
        ExtentListener.getExtent().info("Login Successful: " + url);
        ScreenshotUtils.logWithScreenshot(page, "Logged in URL successfully with screenshot: " + url);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (page != null) {
                // ✅ Close page to finalize video
                page.close();

                // ✅ Get recorded video
                Video video = page.video();
                if (video != null) {
                    Path videoPath = video.path();
                    logger.info("Test video saved at: {}", videoPath);

                    // Attach video to Extent Report
                    ExtentListener.getExtent().info("Test Video: " + videoPath.toAbsolutePath());
                    ExtentListener.getExtent().addScreenCaptureFromPath(videoPath.toAbsolutePath().toString());
                }
            }

            // ✅ Stop tracing & save to zip
            context.tracing().stop(new Tracing.StopOptions().setPath(traceFile));
            logger.info("Trace saved at: {}", traceFile);

            // Attach trace link to Extent Report
            ExtentListener.getExtent().info("Trace File: <a href='"
                    + traceFile.toAbsolutePath()
                    + "' target='_blank'>Open Trace</a>");

        } catch (Exception e) {
            logger.error("Error while saving video/trace: ", e);
        }
    }
}
