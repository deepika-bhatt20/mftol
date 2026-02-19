
package com.helper;


import static org.junit.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Base {
 public static WebDriver driver;  ////humne access modifer public lga diya tki outside pckge b use ho ans static tki obj indepndnt rhe
 public static Properties prop;   //// same

 static {
	 FileInputStream file;
	 try {
		file = new FileInputStream(System.getProperty("user.dir")+"/src/test/java/resources/env.properties");
		////user.dir hmari currnet proj define karta h or uske aage humne btaya kis folder k ander hia
		  prop=new Properties();
		  prop.load(file);
	 } catch (FileNotFoundException e) {   ////IF Dbt see 15 mins 23july
		// TODO Auto-generated catch block
		e.printStackTrace();
	 } catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
 }
 
public WebElement waitforElement(By ele) {//// mai yaha by locator use kr rhi hu for more flexibilty see in chtgpt
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));
	 return wait.until(ExpectedConditions.visibilityOfElementLocated(ele));
	 ///return wait. likha mene yaaha retn dala esly vo mje yahi retrn kr rha webelmnet esly i removed void by webelemennt in line 46
}
	public void SelectByvisibletext(WebElement ele, String value) {
		Select s=new Select(ele); ////jese previos class mai mene ele ka name dopdown rkha tha esly bracket mai dopdown 
      s.selectByVisibleText(value);	
	}
	public void selectbyindex(WebElement ele, int num) {
		Select s=new Select(ele);
		s.selectByIndex(num);
	}
	public void selectbyvalue(By ele,String val) {
		Select s =new Select(driver.findElement(ele));
		s.selectByValue(val);
	}
	public void mousehovera(WebElement ele) {
		Actions a =new Actions(driver);
		a.moveToElement(ele).build().perform();
	}

	public void selectbootstepdropdownvalue(List<WebElement> list, String value) {
	for(WebElement ele:list) {
		String actualText= ele.getText();
		if(actualText.equals(value)) {
			ele.click();
			break;
			}
		}
	}
	public void windowHandle(Set<String>windows, String expectedTitle) {
		for(String s:windows) {
			driver.switchTo().window(s);  ////Jesi window switch hui or uska expected title hau toh loop break 
		String actualTitle=	driver.getTitle();
		if(actualTitle.contains(expectedTitle)) {
			break;
			
		}
		}
		
	}
public void selectAlertpopup() {
	Alert a= driver.switchTo().alert();
	a.accept();
}
public void selectframework(String name) {
	driver.switchTo().frame(name);      ////agar frame index sai choose krna h toh perimeter mai int n pass kr ddneg
}	

public void validatetext(WebElement ele, String expectedText) {/////mere yha error aa raha tha mene junit ki dependency sai<tst> remove kiya that is not standard way so check it in future
		
		String actualText= ele.getText();
		assertEquals(expectedText,actualText);	

}

 public void clearandentertext(By ele, String value) {
driver.findElement(ele).click();

	 driver.findElement(ele).sendKeys(value);
 }
 public void clickOnElement(By by) {
	 try {
	 driver.findElement(by).click(); //// if ysi vlick na chala toh try catch mao catch ho jayga and java vala click chalega ab
	 } catch(Exception e) {
 JavascriptExecutor js =(JavascriptExecutor)driver;
 js.executeScript("argument[0].click;",driver.findElement(by));
	 }
 }
	

			
 }
 