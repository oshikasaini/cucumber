package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HookFinal {
	@Given("testing given criteria")
	public void testing_given_criteria() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("givennnnnn");
	}
	@When("testing ehen ciretia")
	public void testing_ehen_ciretia() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("whennnnnn");
	}
	@Then("testing then criteria")
	public void testing_then_criteria() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("thennnnnnnnn");
	}


}
