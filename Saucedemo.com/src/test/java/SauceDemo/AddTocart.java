package SauceDemo;
//Scenario 1:
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import POM_Classes.Cart_Page;
import POM_Classes.Login_page;
import POM_Classes.Products_Page;
import Utility.PropertyFileUtility;
import Utility.WebdriverUtilities;

public class AddTocart extends BaseClass{
	@Test
	public void addtocart() throws IOException {
		
//Select Sauce Labs Backpack from the Products page and Click on the Add to Cart button.
		Products_Page Product=new Products_Page(driver);
		Product.getAddToCart().click();
		Product.getCart().click();
		webdriver.implicitlywait(driver);
		
//Navigate to Shopping Cart and verify that the product is displayed.
		Cart_Page items=new Cart_Page(driver);
		String ActualProduct = items.getsaucelabBag().getText();
		System.out.println("Actual product in cart"+ActualProduct);
		driver.close();
		//The code is changed.
	}
}
