package POM_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut_page {
	public CheckOut_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement lastname;
	
	@FindBy(id="postal-code")
	WebElement postalcode;
	
	@FindBy(id="continue")
	WebElement Continue;
	
	@FindBy(id="finish")
	WebElement finish;
	
	public WebElement getfirstname() {
		return firstname;	
	}
	public WebElement getlastname() {
		return lastname;	
	}
	public WebElement getpostalcode() {
		return postalcode;	
	}
	public WebElement getContinue() {
		return Continue;	
	}
	public WebElement getfinish() {
		return finish;	
	}

}
