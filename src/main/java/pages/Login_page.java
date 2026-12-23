package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Elementutils;

public class Login_page {
	
	WebDriver driver;
	//locators
	private Elementutils utils;
	private By CRM_system = By.xpath("//h2[text()=\"CRM System\"]");
	private By username = By.xpath("//input[@placeholder=\"Enter email\"]");
	private By Password = By.xpath("//input[@placeholder=\"Enter password\"]");
	private By LoginBtn= By.xpath("//button[normalize-space(.)]");
	private By Dashboard=By.xpath("//span[text()=\"CRM Manager Dashboard\"]");

	public Login_page(WebDriver driver) {   // 
		    this.driver=driver;
			this.utils= new Elementutils(driver);
	}
	
	public boolean isLoginpageDisplayed() {
		return utils.isDisplayed(CRM_system);
	}

	public void EnterUsername(String Email) {
		utils.sendKeys(username, Email);
	}

	public void EnterPassword(String password) {
		utils.sendKeys(Password, password);
	}
	
	public void ClickLogin() {
		utils.click(LoginBtn);
	}
	
	public void pressEnter() {
		utils.pressKey(Password, Keys.ENTER);
	}

	public boolean IsDashboardDisplayed() {
		return utils.isDisplayed(Dashboard);
	}
	
	
	
	
	
	
	
	
	

}
