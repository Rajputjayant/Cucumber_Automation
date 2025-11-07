package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainsSteps {

 
	@Given("User is Practise landing Page")
	public void user_is_practise_landing_page() {
	    // Write code here that turns the phrase above into concrete actions
	  System.out.println("User is Practise landing Page");
	//  Assert.assertTrue(false);
	}
	@When("User Signup into application")
	public void user_signup_into_application(List<String> data) {
        // driver.findElement(SenKeys(data.get(0)
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		System.out.println(data.get(3));
	}

//	@When("User login into application with {string} and password {string}")
//	public void user_login_into_application_with_and_password(String username, String password) {
//	    // Write code here that turns the phrase above into concrete actions
//		System.out.println(" username " + username + " password " + password);
//	}
	@When("^User login into application with (.+) and password (.+)$")
	public void user_login_into_application_with_and_password(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println(" username " + username + " password " + password);
	}
	@Then("Home Page is displayed")
	public void home_page_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Home Page is displayed");
	}
	@Then("Cards are displayed")
	public void cards_are_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Cards are displayed");
	}
	
	
/**	 To describe own stepDefinitions class file
 * 
	@Given("User is on NetBanking landing Page")
    public void getLandingPage()
    {
    	
    }**/
	
	
	@Given("setup the entries in database")
	public void setupEntries()
	{
		System.out.println("**************");
		System.out.println("setup the entries in database");
	}
	@When("launch the browser from congig variables")
	public void launchBrowser() 
	{
		System.out.println("launch the browser from congig variables");
	}
	@When("hit is on Netbanking landing page")
	public void hiturl() 
	{
		System.out.println("hit is on Netbanking landing page");
	}
}
