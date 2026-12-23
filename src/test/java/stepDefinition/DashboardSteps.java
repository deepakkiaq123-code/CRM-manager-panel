package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Dashboard_page;

public class DashboardSteps {
	
	WebDriver driver;
	Dashboard_page dp = new Dashboard_page(driver);
	
	
	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
		
		driver = driverFactory.initializeBrowser("chrome");
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    dp.enterSearchText("");
	}
	
	@When("user enters the text in search records box")
	public void user_enters_the_text_in_search_records_box() {
	    
	}
	
	@Then("entered text should be displayed in search record box")
	public void entered_text_should_be_displayed_in_search_record_box() {
	    
	}
	
	/*	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
		
	    
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	
	    
	}
	
	@When("user clicks on year button")
	public void user_clicks_on_year_button() {
	    
	}
	
	@Then("year button should be clickable")
	public void year_button_should_be_clickable() {
	    
	}
	





	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
	   
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    
	}
	
	@When("user clicks on week button")
	public void user_clicks_on_week_button() {
	    
	}
	
	@Then("week button should be clickable")
	public void week_button_should_be_clickable() {
	  
	}


	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
	    
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    
	}
	
	@When("user clicks on add icon")
	public void user_clicks_on_add_icon() {
	    
	}
	
	@Then("Add New CRM Record page should be displayed")
	public void add_new_crm_record_page_should_be_displayed() {
	    
	}


	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
	    
	}
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    
	}
	@Then("CRM manager dashboard page should be displayed")
	public void crm_manager_dashboard_page_should_be_displayed() {
	    
	}


	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
	  
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	   
	}
	
	@When("user clicks on month button")
	public void user_clicks_on_month_button() {
	    
	}
	
	@Then("month button should be clickable")
	public void month_button_should_be_clickable() {
	   
	}
*/
	
	

}
