package steps;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

@Component
public class Hooks {

    private Playwright playwright;
    private Browser browser;
    private Page page;

    @Value("${app.url}")
    private String appUrl;

    // Expose the page so step definitions can use it
    public Page getPage() {
        return page;
    }

    @BeforeMethod
    public void initializeTest(Scenario scenario) {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate(appUrl);

        System.out.println("Scenario started: " + scenario.getName());
    }

    @AfterMethod
    public void tearDownTest(Scenario scenario) {
        if (scenario.isFailed()) {
            // Take screenshot logic
            String screenshotPath = "screenshots/" + scenario.getName().replaceAll(" ", "_") + ".png";
            page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get(screenshotPath)));
            System.out.println("Screenshot saved at: " + screenshotPath);
        }

        browser.close();
        playwright.close();
        System.out.println("Scenario finished: " + scenario.getName());
    }

}
