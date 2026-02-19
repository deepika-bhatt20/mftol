package com.stepdefinitions;

import com.pages.Paymentpage;
import com.pages.Productpage;

import io.cucumber.java.en.Then;        ////yai prductpage sai link h
import io.cucumber.java.en.When;

public class Paymentpagestep {
	Productpage product= new Productpage();
	Paymentpage payment= new Paymentpage();
	
	
	
	@When("user add product into the basket")
	public void user_add_product_into_the_basket() {
		product.Addtocart();
	    
	}

	@When("user navigate to checkout")
	public void user_navigate_to_checkout() {
		product.clickoncartIcon();
		product.checkout();   ////yaha hum dono method call krnge tki user details vale step tk phuche
		}
 
	
	@When("user enter firstname {string} lastname {string} and postalcode {string}")
	public void user_enter_firstname_lastname_and_postalcode(String fname, String lname, String pcode) {
	    payment.enteruserdetails(fname, lname, pcode);
	}
	

	@When("userplace an order")
	public void userplace_an_order() {
		payment.placeanorder();
		

	}

	@Then("validate the sauce message {string}")
	public void validate_the_sauce_message(String message) {
payment.valoidateoirderconfirmation(message);	    
	}




}
