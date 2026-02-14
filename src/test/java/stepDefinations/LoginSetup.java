package stepDefinations;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.Given;

public class LoginSetup {

	@Given("user is on the home screen")
	public void user_is_on_the_home_screen() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("GIVEN A");
		
	}
	@Given("account is already created")
	public void account_is_already_created() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("GIVEN B");
	    
	}
	@When("correct usrname is enetered")
	public void correct_usrname_is_enetered() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("WHEN A");
	    
	}
	@When("correct password is enetered")
	public void correct_password_is_enetered() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("WHEN B");
	    
	}
	@Then("user is succesfully logged in")
	public void user_is_succesfully_logged_in() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("THEN A");
	    
	}


}
