package com.ecommerce.basetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.AccesspropertyFiles;
import com.ecommerce.browserfactory.BrowserManager;
import com.ecommerce.pageobjects.Loginpage;

public class BaseTest {
	private WebDriver driver;
	protected Loginpage lp;
	private AccesspropertyFiles propFile;
        @BeforeMethod
		public void precondition() {
		BrowserManager manager = new BrowserManager();
		driver =manager.browserInit("CHROME");
		driver.manage().window().maximize();
		porFile new AccesspropertyFile();
		String wait= propFile.prop.getproperty("minWait");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(wait)));
		driver.manage().deleteAllCookies();
		String url= propFile.prop.getproperty("testurl");
		driver.get(url);
		lp = new Loginpage(driver);
	}
	@AfterMethod
	public void postcondition() {
		driver.quit();
	}

}
