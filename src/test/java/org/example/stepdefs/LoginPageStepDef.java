package org.example.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class LoginPageStepDef {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp(){
        driver = new ChromeDriver();
    }

    @After
    public void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }

    @Given("I am on the OpenCart login page")
    public void iAmOnTheOpenCartLoginPage() {
        driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        loginPage = new LoginPage(driver);
    }

    @Given("I have entered a valid username and password")
    public void i_have_entered_a_valid_username_and_password(){
        loginPage.enterEmail("qatestertest@gmail.com");
        loginPage.enterPass("Test@123");
    }

    @Given("I have entered invalid {string} and {string}")
    public void i_have_entered_invalid_and(String username, String password){
        loginPage.enterEmail(username);
    }

    @When("I click on the login button")
    public void iClickOnTheLoginButton() {
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        //Assert.assertEquals(loginPage.checkLogoutLink(), );
    }

    @Then("I should see an error message indicating {string}>")
    public void iShouldSeeAnErrorMessageIndicating(String arg0) {
    }

    @When("I click on the {string} link")
    public void iClickOnTheLink(String arg0) {
    }

    @Then("I should be redirected to the password reset page")
    public void iShouldBeRedirectedToThePasswordResetPage() {
    }
}
