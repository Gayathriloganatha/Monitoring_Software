package Stepdefinitions;

import BaseClass.baseclass;
import Pages.loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.JsonReader;

public class loginpagestepdef extends baseclass {

    loginpage page;

    @Given("User launch the Axion Url")
    public void user_launch_the_axion_url() {

        page = new loginpage();

        System.out.println("Application launched successfully");
    }

    @When("User enter {string} and {string}")
    public void user_enter_and(String username, String password) {

        page.entercredentials(
                JsonReader.getData(username),
                JsonReader.getData(password)
        );
    }

    @When("user click on signin button")
    public void user_click_on_signin_button() {

        page.clicksignin();
    }

    @Then("User should navigate to homepage")
    public void user_should_navigate_to_homepage() {

    }
}