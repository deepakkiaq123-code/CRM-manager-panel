package utilities;

	import java.io.File;
	import java.io.IOException;
	import java.sql.Date;
	import java.text.SimpleDateFormat;
	import java.time.Duration;
	import java.util.Set;

	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Dimension;
	import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchWindowException;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.TimeoutException;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class Elementutils {

		private WebDriver driver;
		private WebDriverWait wait;

		public Elementutils(WebDriver driver) {

			this.driver = driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
		}

	////////////////////////////Wait////////////////////////
	
		
	
	// Wait until element is invisible
		public boolean waitForInvisibility(By locator) {
			return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
		}

	// Wait until element is clickable
		public WebElement waitForClickable(By locator) {
			return wait.until(ExpectedConditions.elementToBeClickable(locator));
		}
		
	// Check weather element is visible 
		public boolean isDisplayed(By locator) {
			return driver.findElement(locator).isDisplayed();
		}

	// Wait until element is present
		public WebElement waitForPresence(By locator) {
			return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		}

	// Wait until element contains text
		public boolean waitForText(By locator, String text) {
			return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
		}

	/////////////////////Actions///////////////////////////
	 
	
//		Element CLick
		public void click(By locator) {
			wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		}
		
//---------------------------------------------		
//      Element enter button
		public void pressKey(By locator, Keys key) {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			element.sendKeys(key);
		}
//----------------------------------------------
		
//	    SendKeys
		public void sendKeys(By locator, String value) {
			
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			element.clear();
			element.sendKeys(value);
		}
		
		
		
		
		
//      I added this extra for string numbers		
//      sendkeys for int 
		public void sendkeys(By locator ,int value) {
			
			 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			 WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			 element.clear();
			 element.sendKeys(String.valueOf(value));
	    }

		
		
		
		
		
//	    Getting the text from element
		public String getText(By locator) {

			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
		}

//		Getting the value using DOM property
		public String getDomProperty(By locator, String value) {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getDomProperty(value);
		}

//		Getting the current url of the browser
		public String getCurrenURL() {
			return driver.getCurrentUrl();
		}

		// Clear input field
		public void clear(By locator) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).clear();
		}

		// Get attribute value
		public String getAttribute(By locator, String attribute) {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute(attribute);
		}

		// Get CSS property
		public String getCssValue(By locator, String propertyName) {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getCssValue(propertyName);
		}
		
		
		
		
		
		
		
		
		
		
		

}
