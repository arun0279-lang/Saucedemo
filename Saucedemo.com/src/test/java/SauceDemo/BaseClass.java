package SauceDemo;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import POM_Classes.Login_page;
import Utility.ExcelFileUtility;
import Utility.PropertyFileUtility;
import Utility.WebdriverUtilities;

public class BaseClass {
	public WebDriver driver=null;
	public PropertyFileUtility property =new PropertyFileUtility();
	public WebdriverUtilities webdriver=new WebdriverUtilities();
	public ExcelFileUtility excel=new ExcelFileUtility();
	
	@BeforeSuite(groups="regression")
	public void configBS() {
		Reporter.log("DataBase Connected",true);
	}
	@Parameters("BROWSER")
	@BeforeClass(groups="regression")
	public void configBC(@Optional ("") String browser) throws IOException {
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-notifications");
		options.addArguments("--disable-save-password-bubble");

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);

		String BROWSER=browser;
		if(BROWSER.equals("")) {
			 BROWSER=property.getpropertyFile("browser");
		}
		if(BROWSER.equals("chrome")) {
		driver=new ChromeDriver(options);
		}
		if(BROWSER.equals("edge")) {
		driver=new EdgeDriver();
		}
		if(BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
		}
		webdriver.maximize(driver);
		webdriver.implicitlywait(driver);
	
   }
	@BeforeMethod (groups="regression")
	public void configBM() throws IOException {
		
		String BROWSER = property.getpropertyFile("browser");
		String URL = property.getpropertyFile("url");
		String  USERNAME= property.getpropertyFile("username");
		String  PASSWORD= property.getpropertyFile("password");
		driver.get(URL);
		
		Login_page login1=new Login_page(driver);
		login1.getUsername().sendKeys(USERNAME);
		login1.getPassword().sendKeys(PASSWORD);
		login1.getSubmit().click();
		webdriver.implicitlywait(driver);
	}
	
	@AfterMethod(groups="regression")
	public void configAM() {
		Reporter.log("Logout",true);
	}
	@AfterClass(groups="regression")
	public void configAC() {
		webdriver.quitTheBrowser(driver);
	}
	@AfterSuite(groups="regression")
	public void configAS() {
		Reporter.log("CLosed the database",true);
	}
	
}
