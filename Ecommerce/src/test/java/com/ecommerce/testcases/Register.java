package com.ecommerce.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.Loginpage;
import com.ecommerce.pageobjects.createaccount;

public class Register {
	WebDriver driver;
	@BeforeMethod
	public void precondition() {
		driver = new ChromeDriver();
		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		}
	@Test
	public void emptyfields() {
		createaccount ca =new createaccount(driver);
		ca.dologin("charan","chinna");
	}
	
	}




