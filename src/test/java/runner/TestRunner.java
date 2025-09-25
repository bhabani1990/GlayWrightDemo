package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/features", // path to your feature files
        glue = {"steps"},                     // package containing Hooks, Steps, and CucumberTestContextConfig
        plugin = {"pretty", "html:target/cucumber-reports.html"} // optional, for HTML report
)
public class TestRunner extends AbstractTestNGCucumberTests {
}