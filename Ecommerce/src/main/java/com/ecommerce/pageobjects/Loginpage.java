package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	private WebDriver driver;
	 private By emailTf = By.id("email");
	private By pswTf =By.id("passwd");
	 private By signBtn =By.id("SubmitLogin");
	 
	 public Loginpage(WebDriver driver) {
		 this.driver = driver;
	 }
	 public void enteremailvalue(String emailvalue) {
		 driver.findElement(emailTf).sendKeys(emailvalue);
	 }
	 public void enterpswvalue(String pswvalue) {
		 driver.findElement(pswTf).sendKeys(pswvalue);
    }
	 public void clicksinbtn() {
		 driver.findElement(pswTf).click();
	 }
	 public void dologin(String emailvalue,String pswvalue) {
		 driver.findElement(emailTf).sendKeys(emailvalue);
		 driver.findElement(pswTf).sendKeys(pswvalue);
		 driver.findElement(pswTf).click();
	 }
}