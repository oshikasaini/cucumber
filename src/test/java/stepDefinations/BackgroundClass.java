package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BackgroundClass {
	@Given("first")
	public void first() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("first");
	}
	@When("second")
	public void second() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("second");
	}
	@Then("third")
	public void third() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("third");
	}
	@Given("I want to write a step with precondition")
	public void want_to_write_a_step_with_precondition() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("given");
	}
	@When("I complete action")
	public void i_complete_action() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("when");
	}
	@Then("I validate the outcomes")
	public void i_validate_the_outcomes() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("then");
	}

}
