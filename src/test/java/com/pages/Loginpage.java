package com.pages;

import org.openqa.selenium.By;

import com.helper.Base;




public class Loginpage extends Base  {
	By username= By.xpath("//input[@id='user-name']");
	By password= By.xpath("//input[@id='password']");
	By loginbtn= By.xpath("//input[@id='login-button']");
	
	////public void Lauchurl() {
   ////browsersetup();    mene yai code hata diya kuki mene pre condition dedi before after
	
	
	public void enterusernameandpaswword() {
		clearandentertext(username, prop.getProperty("username"));
		clearandentertext(password, prop.getProperty("password"));
	}
////notebook mai if alag method ho toh mene yaha change kiya hai as mene clear method ko by locator sai banaya hai esly i chnaged here
	
	 
	public void clickonloginbtn() {
	///WebElement loginbutton= driver.findElement(loginbtn);
	///clickOnElement(loginbutton);    cuz mene click by locator sai bana diya toh error  dera h yai esly i will change it
	waitforElement(loginbtn);
	clickOnElement(loginbtn);
	
	
		 
	}
}
