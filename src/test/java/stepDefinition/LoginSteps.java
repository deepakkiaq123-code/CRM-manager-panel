package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import DriverFactory.driverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Login_page;


public class LoginSteps {
	
	WebDriver driver;
	Login_page lp = new Login_page(driver);
	
	@Given("User launches the application")
	public void user_launches_the_application() {
	
		driver.get("https://d4g2taq7uceg8.cloudfront.net/");
		//driver = driverFactory.initializeBrowser("chrome"); 	
	}
	
	@When("User enters username {string}")
	public void user_enters_username(String Email) {
	   lp.EnterUsername(Email);
	}
	
	@When("User enters password {string}")
	public void user_enters_password(String password) {
	    lp.EnterPassword(password);
	}
	
	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
	    lp.ClickLogin();
	}
	
	@Then("User should see {string}")
	public void user_should_see(String string) {
	   Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}


}
