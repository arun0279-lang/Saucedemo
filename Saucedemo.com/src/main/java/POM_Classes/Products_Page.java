package POM_Classes;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products_Page {
	public Products_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement AddToCart;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement Cart;
	
	@FindBy(xpath="//select[@class='product_sort_container']")
	WebElement dropdown;
	
	@FindBy(xpath="//span[@class='select_container']")
	List<WebElement> allitems;

	public WebElement getAddToCart() {
		return AddToCart;
	}
	
	public WebElement getCart() {
		return Cart;
	}
	
	public WebElement getdropdown() {
		return dropdown;
	}
	
	public List<WebElement> getallitems() {
		return allitems;
	}
}
