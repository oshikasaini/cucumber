package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import shareData.ShareValue;

public class ShareStepA {
	@Given("variable comes here first")
	public void variable_comes_here_first() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("COFORGE");
	    System.out.println("INITIAL VALUE" + ShareValue.getCompanyName());
	    ShareValue.setObj("NIIT");
	}
	
}
