package Utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtilities {

	public  void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implicitlywait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	public void explicitlywait(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	//handling frames
	public void sswitchToFrameWithindex(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}
	public void sswitchToFrameWithString(WebDriver driver, String name) {
		driver.switchTo().frame(name);
	}
	public void sswitchToFrameWithref(WebDriver driver, WebElement frameelement) {
		driver.switchTo().frame(frameelement);
	}
	//Handling dropdown methods
	public void select(WebElement element,int index) {
		Select s=new Select(element);
		s.selectByIndex(index);
	}
	public void select(WebElement element,String value) {
		Select s=new Select(element);
		s.selectByValue(value);
	}
	public void selectByVisibleText(WebElement element, String text) {
		Select s=new Select(element);
		s.selectByVisibleText(text);
	}
	//Switching to Pop-Up
	public void SwitchToAlerrtandAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	public void SwitchToAlerrtandDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public void SwitchToAlerrtandSendData(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public String SwitchToAlerrtandGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}
	//Handling Mouse actions
	public void MouseOverOnWebeleent(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void ClickOnWebelement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void DoubleClickOnWebelement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).doubleClick().perform();
	}
	public void RightClickOnEllelement(WebDriver driver, WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).contextClick().perform();
	}
	public void quitTheBrowser(WebDriver driver) {
		driver.close();
	}
	//Switching control b/w window
	public void SwichToWindow(WebDriver driver) {
		String Parent = driver.getWindowHandle();
		Set<String> AllWindowID = driver.getWindowHandles();
		for(String Window:AllWindowID) {
			if(!Window.equals(Parent)) {
				driver.switchTo().window(Window);
				break;
			}
		}
			
	}


}
