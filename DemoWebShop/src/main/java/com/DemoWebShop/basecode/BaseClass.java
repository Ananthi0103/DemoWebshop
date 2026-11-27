package com.DemoWebShop.basecode;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.DemoWebShop.Fileutility.ExcelUtility;
import com.DemoWebShop.Fileutility.FileUtility;
import com.DemoWebShop.Webdriverutility.JavaUtility;
import com.DemoWebShop.Webdriverutility.Utility;
import com.DemoWebShop.Webdriverutility.WebDriverUtility;
import com.DemoWebShop.objectrepoistory.HomePage;


public class BaseClass {
	public FileUtility fu = new FileUtility();
	public WebDriverUtility wu = new WebDriverUtility();
	public JavaUtility ju = new JavaUtility();
	public ExcelUtility eu = new ExcelUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	@BeforeSuite(groups="SmokeTest")
	public void configBS() {
		System.out.println("connect to db, Report config");
	}
	//@Parameters("Browser")

	@BeforeClass(groups="RegressionTest")
	//public void configBC(String Browser) throws Throwable {
	public void configBC() throws Throwable {
		String Browser = fu.getDataFromProperties("browser");

		if (Browser.equals("chrome")) {
			 ChromeOptions options = new ChromeOptions();

		        options.addArguments("--disable-extensions");
		        options.addArguments("--incognito");
			driver = new ChromeDriver(options);
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		//sdriver=driver;//for using in listenerimpl
		Utility.setdriver(driver);

		System.out.println("launch the browser");
	}

	@BeforeMethod(groups="RegressionTest")
	public void configbeforemethod() throws Throwable {
		String URL = fu.getDataFromProperties("url");
		//LoginPage lp = new LoginPage(driver);
		//lp.logintoApp(URL, UN, PWD);
		driver.get(URL);
		driver.manage().window().maximize();
		System.out.println("login");
	}

	@AfterMethod(groups="RegressionTest")
	public void configaftermethod() {
		
		HomePage hp = new HomePage(driver); 
		hp.getLogoutlink().click();
		System.out.println("logout");
	}

	@AfterClass(groups="RegressionTest")
	public void configAC() {
		driver.quit();
		System.out.println("close the browser");
	}

	@AfterSuite(groups="SmokeTest")
	public void configAS() {
		System.out.println("close db, report backup");
	}

}
