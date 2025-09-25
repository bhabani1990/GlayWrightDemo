package com.example.demo.TestCases;

import com.example.demo.Utility.ExtentListener;
import com.example.demo.Utility.ScreenshotUtils;
import com.example.demo.Utility.StepLogger;
import com.example.demo.pages.EmployeeDetailsPage;
import com.example.demo.pages.HomePage;
import com.example.demo.pages.LoginPage;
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
public class LoginTest extends AbstractTestNGSpringContextTests {

	private static final Logger logger = LoggerFactory.getLogger(LoginTest.class);


	@Value("${playwright.url}")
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

	String actualName;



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

//	@Test
//	public void LogTest() {
//		homePage.clickLogin();
//		loginPage.performLogin("admin", "password");
//		logger.info("Done");
//		ExtentListener.getExtent().info("Login Successful: " + url);
//		ExtentListener.getExtent().info("Login Successful: " + url);
//		ScreenshotUtils.logWithScreenshot(page, "Logged in URL successfully with screenshot: " + url);
//		employeeDetailsPage.clickEmployeeList();
//		ExtentListener.getExtent().info("Employee List link clicked");
//
//	}

	@Test
	public void createEmployee(){
		homePage.clickLogin();
		loginPage.performLogin("admin", "password");
		logger.info("Done");
		ExtentListener.getExtent().info("Login Successful: " + url);
		ScreenshotUtils.logWithScreenshot(page, "Logged in URL successfully with screenshot: " + url);
		employeeDetailsPage.clickEmployeeList();
		ExtentListener.getExtent().info("Employee List link clicked");
		createEmp();
		ExtentListener.getExtent().info("Employee Added successfully");
	}

	public void createEmp(){
		try {
			employeeDetailsPage.clickEmployeeList();
			employeeDetailsPage.createNew();
			employeeDetailsPage.enterUsername("Test9");
			employeeDetailsPage.enterEmail("test987@gmail.com");
			employeeDetailsPage.enterSalary("9000");
			employeeDetailsPage.enterDurationHours("10");
			employeeDetailsPage.clickCreateEmployee();
			//actualName = employeeDetailsPage.empNameAssertText();
			//Assert.assertEquals(actualName,"Test9");
			ScreenshotUtils.logWithScreenshot(page, "Employee Added successfully ");

		} catch (Exception e) {
			System.err.println("Failed in method createEmp: " + e.getMessage());
			e.printStackTrace();
		}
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
