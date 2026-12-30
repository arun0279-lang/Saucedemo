package POM_Classes;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page {
	public Cart_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="checkout")
	WebElement checkout;
	
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	WebElement saucelabBag;
	
	@FindBy(id="remove-sauce-labs-backpack")
	WebElement remove;
	
	@FindBy(xpath="//div[@class='cart_item']")
	List<WebElement> cartlist;
	
	public WebElement getcheckout() {
		return checkout;	
	}
	public WebElement getsaucelabBag() {
		return saucelabBag;
	}
	public WebElement getremove() {
		return remove;
		
	}public List<WebElement> getcartlist() {
		return cartlist;
	}
}
