package stepdefinitions;

import hooks.Context;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {

    private static final String BASE_URL = "http://localhost:4200/";

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user is on the Product Catalog login page")
    public void the_user_is_on_the_login_page() {
        loginPage = new LoginPage(Context.getPage());
        loginPage.navigate(BASE_URL);
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in(String userName, String password) {
        loginPage.login(userName, password);
    }

    @Then("the user should be navigated to the home screen")
    public void the_user_should_be_on_the_home_screen() {
        dashboardPage = new DashboardPage(Context.getPage());
        Assert.assertTrue(dashboardPage.isLoaded(), "Dashboard/home screen did not load after login");
        Context.getPage().waitForTimeout(60000);
    }
}
