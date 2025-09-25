package steps;
import com.example.demo.pages.HomePage;
import com.example.demo.pages.LoginPage;
import com.example.demo.pages.PracticePage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class Steps {

    private static final Logger log = LoggerFactory.getLogger(Steps.class);
    @Autowired
    LoginPage loginPage;

    @Autowired
    HomePage homePage;

    @Autowired
    Page page;

    @Autowired
    PracticePage practicePage;

    @Autowired
    Hooks hooks;

    @Value("${playwright.url}")
    private String url;

    @Given("I navigate to the login page")
    public void iNavigateToTheLoginPage() {
        Page page= hooks.getPage();
        page.navigate(url);
    }

    @And("I enter the following for Login")
    public void iEnterTheFollowingForLogin() {
        loginPage.performLogin("admin","password");

    }

    @And("I click login button")
    public void iClickLoginButton() {
        homePage.clickLogin();
    }

    @Then("I should see the userform page")
    public void iShouldSeeTheUserformPage() {
        System.out.println("PASS");
    }

    @Then("I should see the userform page wrongly")
    public void iShouldSeeTheUserformPageWrongly() {
    }
}

