package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Authenticationpage {
	 private WebDriver driver;
	final private By emailTf = By.id("email");
	final private By pswTf =By.id("passwd");
	final private By signBtn =By.id("SubmitLogin");
	final private By carText =By.xpath("//b[.='cart']");
	final private By womenElement =By.xpath("//a[@title='women']");
	final private By dressesElement =By.xpath("//a[@title='Dresses']");
	final private By tshirtsElement =By.xpath("//a[@title='T-shirts']");
	final private By blogElement =By.xpath("//a[@title='Blog']");
	final private By searchButton =By.name("submit_search']");
	final private By searchTextfield =By.id("search_query_top");
	
	public void AuthenticationPage(WebDriver driver) {
		this.driver=driver;
	}
		public void enterEmailValue(String emailvalue) {
			driver.findElement(emailTf).sendKeys(emailvalue);
		}
		
		public void enterPswValue(String pswvalue) {
			driver.findElement(pswTf).sendKeys(pswvalue);
		}
		public void clickSignInBtn() {
			driver.findElement(signBtn).click();
		}

	
	public void doLogin(String emailvalue,String pswvalue) {
		driver.findElement(emailTf).sendKeys(emailvalue);
		driver.findElement(pswTf).sendKeys(pswvalue);
		driver.findElement(signBtn).click();
	}
	public String fetchcartText(){
	String cartTextValue  = driver.findElement(carText).getText();
    System.out.println("The text value is"+cartTextValue);
    return cartTextValue;
	}
	public boolean verifyWomenElement() {
		return driver.findElement(womenElement).isDisplayed();
	}
	public boolean verifyDressesElement() {
		return driver.findElement(dressesElement).isDisplayed();
	}
	public boolean verifytshirtsElement() {
		return driver.findElement(tshirtsElement).isDisplayed();
	}
	public boolean verifyBlogElement() {
		return driver.findElement(blogElement).isDisplayed();
	}
	public void verifysearchButton() {
		WebElement element = driver.findElement(searchButton);
		if(element.isEnabled()) {
			
			
		}
	}


}
