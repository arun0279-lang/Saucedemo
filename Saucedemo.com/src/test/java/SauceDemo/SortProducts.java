package SauceDemo;
//Scenario 3: Verify that user can sort the products by Name (A to Z).
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import POM_Classes.Login_page;
import POM_Classes.Products_Page;
import Utility.PropertyFileUtility;
import Utility.WebdriverUtilities;

public class SortProducts extends BaseClass{
	@Test(groups="smoke")
	public void sortproducts() throws IOException {
	
//Select Name (A to Z) from the sorting dropdown.
		Products_Page options=new Products_Page(driver);
		webdriver.select(options.getdropdown(),3);
		//verify
		List<WebElement> allnames = options.getallitems();
		for(WebElement ele : allnames) {
			System.out.println(ele.getText());
		}
		webdriver.implicitlywait(driver);
		
	}

}
