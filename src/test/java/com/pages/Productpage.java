package com.pages;

import org.openqa.selenium.By;

import com.helper.Base;

public class Productpage extends Base {
	
	By addtocart =By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]");
	 By cartIcon= By.xpath("//a[@class='shopping_cart_link']") ;
	 By checkout= By.xpath("//button[@id='checkout']");
	
public void Addtocart() {
	waitforElement(addtocart);
clickOnElement(addtocart);	}
	
	public void clickoncartIcon() {
		waitforElement(cartIcon);
clickOnElement(cartIcon);
	}
	public void checkout() {
		waitforElement(checkout);
		clickOnElement(checkout);
		
		
		
		
		
		
	}
	
}


