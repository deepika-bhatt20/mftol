package com.stepdefinitions;

import com.pages.Loginpage;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loginpagesteps {
	
	Loginpage login= new Loginpage(); ////loginpage clASS KA OBJ BANAYA TAki vaha ki method call kr sk
	////mene code mai agge jaa jaake bhut changes kiye esly must study from notebook then do laptop or for best uderstanding do farmeworks classes again
	
	////mene given vala code hata diya kuki usko precondn bana diya

	@When("user enter username and password")
	public void user_enter_username_and_password() {
login.enterusernameandpaswword();	}

	@When("user click on login button")
	public void user_click_on_login_button() {
		login.clickonloginbtn();


	}

	@Then("Validate user is sucessfully loggedIn")
	public void validate_user_is_sucessfully_logged_In() {
    
	}

}
