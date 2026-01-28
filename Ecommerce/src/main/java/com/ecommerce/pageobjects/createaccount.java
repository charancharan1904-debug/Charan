package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class createaccount {
	private WebDriver driver;
	 private By emailTf = By.id("email_create");
	 private By createbtn =By.id("SubmitCreate");
	 private By title =By.name("id_gender");
	 private By firsname =By.id("customer_firstname");
	 private By lastvalue =By.id("customer_lastname");
	 private By email =By.id("email");
	 private By pswtf = By.id("passwd");
	 private By reg = By.id("submitAccount");
	 public createaccount(WebDriver driver) {
		 this.driver = driver;
	 }
	 public void enteremailvalue(String emailvalue) {
		 driver.findElement(emailTf).sendKeys(emailvalue);
	 }
	    
	 public void clicksinbtn() {
		 driver.findElement(createbtn).click();
	 }
	 public void enterfirstvalue() {
		 driver.findElement(title).click();
	 }
	 public void enterfirstvalue(String firstvalue) {
		 driver.findElement(firsname).sendKeys(firstvalue);
	 }
	 public void enterlastvalue(String lasvalue) {
		 driver.findElement(lastvalue).sendKeys(lasvalue);
	 }
	 public void enteremail(String emailval) {
		 driver.findElement(pswtf).sendKeys(emailval);
	 }

	 public void enterpswvalue(String pswvalue) {
		 driver.findElement(pswtf).sendKeys(pswvalue);
	 }
	 public void clickreg() {
		 driver.findElement(reg).click();
	 }
	 public void dologin(String emailvalue,String ) {
		 driver.findElement(emailTf).sendKeys(emailvalue);
		 driver.findElement(pswTf).sendKeys(pswvalue);
		 driver.findElement(pswTf).click();

		
	}

}


