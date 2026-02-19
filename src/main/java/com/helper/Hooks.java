package com.helper;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends Base {
	
	
	 @Before
	 public void browsersetup() {
	 	String browserName= prop.getProperty("browser");
	 	if(browserName.equals("chrome")) {
	 		ChromeOptions options= new ChromeOptions();
	 		options.addArguments("--disable-features=PasswordLeakDetection");
	 		options.addArguments("--disable-notifiactions");
	 		options.addArguments("--incognito");
	 		driver=new ChromeDriver(options);
	 	}else if(browserName.equals("firefox")) {
	 	driver= new FirefoxDriver();
	 }else if (browserName.equals("edge")) {
	 	driver= new EdgeDriver();

	 	}
	 	
	 	driver.get(prop.getProperty("url"));
	 	driver.manage().window().maximize();
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	 }
	  @After
	 public void teardown(Scenario status ) {
	 	 if(status.isFailed()) {
	 			TakesScreenshot ts=(TakesScreenshot)driver;
	 			File src =ts.getScreenshotAs(OutputType.FILE);
	 			try {
	 				FileHandler.copy(src, new File(System.getProperty("user.dir")+"/Screenshot/"+status.getName()+".png"));
	 			} catch (IOException e) {
	 				// TODO Auto-generated catch block
	 				e.printStackTrace();
	 			}
	 	 }
	 	 
	 	 driver.quit();
	  }
}