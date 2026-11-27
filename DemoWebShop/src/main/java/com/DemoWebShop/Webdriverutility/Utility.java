package com.DemoWebShop.Webdriverutility;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class Utility {
	
	public static ThreadLocal<ExtentTest> test=new ThreadLocal<ExtentTest>();
	public static ThreadLocal<WebDriver> driver=new ThreadLocal<WebDriver>();
	
	public static ExtentTest getTest() {
		//eventhough its static it will share the obj with help of threadlocal
		return test.get();
		
	}
	public static void setTest(ExtentTest acttest) {
		//eventhough its static it will share the obj with help of threadlocal
		test.set(acttest);
		
	}
	public static WebDriver getdriver() {
		//eventhough its static it will share the obj with help of threadlocal
		return driver.get();
		
	}
	public static void setdriver(WebDriver actdriver) {
		//eventhough its static it will share the obj with help of threadlocal
		driver.set(actdriver);
		
	}
}
