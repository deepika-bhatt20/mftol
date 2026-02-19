package com.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.helper.Base;

public class Paymentpage extends Base {
	
	
	By firstname= By.xpath("//input[@id='first-name']");
	By lastname = By.xpath("//input[@id='last-name']");
	By postalcode= By.xpath("//input[@id='postal-code']");
	By continuebtn=  By.xpath("//input[@id='continue']");
	By finish= By.xpath("//button[@id='finish']");
	By thankumsg= By.xpath("//h2[@class='complete-header']");
	


	public void enteruserdetails(String fname, String lname, String pcode) {
waitforElement(firstname).sendKeys(fname);

////dnt get confused mene wait lagaya to vo mje return kr rha web element uspe mene sendkeys dedi ya click dedu
  waitforElement(lastname).sendKeys(lname);
    
clearandentertext(postalcode, pcode); ////mene jo 23,26line mai bnaya vo logic bhi shi h and mai es tarah sai bhi bana skti huu
 waitforElement(continuebtn).click();
	}
  
 
 public void placeanorder() {
waitforElement(finish).click();
 }
  
 
 public void valoidateoirderconfirmation(String message) {
WebElement btn6=	 driver.findElement(thankumsg);

	 validatetext(btn6, message);

	 
	 
 }
}
		
	


	
	
