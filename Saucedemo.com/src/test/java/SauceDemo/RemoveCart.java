package SauceDemo;

import java.io.IOException; 
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;
import POM_Classes.Cart_Page;
import POM_Classes.Login_page;
import POM_Classes.Products_Page;
import Utility.PropertyFileUtility;
import Utility.WebdriverUtilities;

public class RemoveCart extends BaseClass{
	@Test(groups="smoke")
	public void romove() throws IOException {
//Add Sauce Labs Backpack to the shopping cart.
		Products_Page products=new Products_Page(driver);
		products.getAddToCart().click();
		products.getCart().click();
		
//Navigate to Shopping Cart and click on the Remove button.
		Cart_Page remove=new Cart_Page(driver);
		remove.getremove().click();
		
		boolean Removed = remove.getcartlist().isEmpty();
		 if(Removed) 
		 {
			 System.out.println("Product removed");
		 }
		 else 
		 {
			 System.out.println("Product not removed");
		 }
	}
}
