package SauceDemo;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import POM_Classes.Cart_Page;
import POM_Classes.CheckOut_page;
import POM_Classes.Login_page;
import POM_Classes.Products_Page;
import Utility.ExcelFileUtility;
import Utility.PropertyFileUtility;
import Utility.WebdriverUtilities;

//Scenario 4: Checkout Test
public class Checkout extends BaseClass{
	@Test(groups="smoke")
	public void chkout() throws IOException {
		
//Select Sauce Labs Backpack from the Products page and Click on the Add to Cart button.
		Products_Page Product=new Products_Page(driver);
		Product.getAddToCart().click();
		Product.getCart().click();

//Navigate to Shopping Cart and verify that the product is displayed.
		Cart_Page items=new Cart_Page(driver);
		items.getcheckout().click();
		
		String FirstName = excel.ToReadDatafromExcel("sheet1", 1, 0);
		String LastName = excel.ToReadDatafromExcel("sheet1", 1, 1);
		int POSTALCODE = excel.ToReadNumDatafromExcel("sheet1", 1, 2);
		
		CheckOut_page checkout=new CheckOut_page(driver);
		checkout.getfirstname().sendKeys(FirstName);
		checkout.getlastname().sendKeys(LastName);
		checkout.getpostalcode().sendKeys(String.valueOf(POSTALCODE));
		
		checkout.getContinue().click();
		checkout.getfinish().click();
	}
}
