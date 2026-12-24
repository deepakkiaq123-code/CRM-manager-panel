package stepDefinition;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Dashboard_page;

public class DashboardSteps {
	
	WebDriver driver;                                //initialize web driver
	Dashboard_page dp = new Dashboard_page(driver);  // Object creation
	
	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
		
		driver.get("https://d4g2taq7uceg8.cloudfront.net/dashboard");   
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    
	}
	
	@Then("CRM manager dashboard page should be displayed")
	public void crm_manager_dashboard_page_should_be_displayed() {
	    Assert.assertTrue(dp.isDashboardpageDisplayed() , "Dashboard page is not displayed" );
	}
	
//---------------------------------------------------------------------------------------------------------------------------------

/*	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
		
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    dp.enterSearchText("");
	}
*/	
	@When("user enters the text in search records box")
	public void user_enters_the_text_in_search_records_box() {
	    dp.enterSearchText("CRM");
	}
	
	@Then("entered text should be displayed in search record box")
	public void entered_text_should_be_displayed_in_search_record_box() {
	    Assert.assertEquals(dp.getSearchText() , "CRM");
	}
//----------------------------------------------------------------------------------------------------------------------------	
//	@Given("user is logged into the CRM application")
//	public void user_is_logged_into_the_crm_application() {   
//	}
	
//	@When("user navigates to the dashboard page")
//	public void user_navigates_to_the_dashboard_page() {    
//	}
	
	@When("user clicks on week button")
	public void user_clicks_on_week_button() {
	    dp.clickWeekBtn();
	}
	
	@Then("week button should be clickable")
	public void week_button_should_be_clickable() {
	  Assert.assertEquals(dp.weekGraph(), "Mon");
	}
//----------------------------------------------------------------------------------------------------------------------------	
	
/*	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
		
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	   
	}
*/	
	@When("user clicks on month button")
	public void user_clicks_on_month_button() {
	    dp.clickMonthBtn();
	}
	
	@Then("month button should be clickable")
	public void month_button_should_be_clickable() {
	   Assert.assertEquals(dp.monthGraph(), "Jan");
	}
//-------------------------------------------------------------------------------------------------------------------------------	
	
	
/*	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {	    
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	}
*/
	
	@When("user clicks on year button")
	public void user_clicks_on_year_button() {
	    dp.clickYearBtn();
	}
	
	@Then("year button should be clickable")
	public void year_button_should_be_clickable() {
	    Assert.assertEquals(dp.yearGraph(), "2022");
	}
//----------------------------------------------------------------------------------------------------------------------------			
/*	
	@Given("user is logged into the CRM application")
	public void user_is_logged_into_the_crm_application() {
	    
	}
	
	@When("user navigates to the dashboard page")
	public void user_navigates_to_the_dashboard_page() {
	    
	}
*/	
	@When("user clicks on add icon")
	public void user_clicks_on_add_icon() {
	    dp.clickAddBtn();
	}
	
	@Then("Add New CRM Record page should be displayed")
	public void add_new_crm_record_page_should_be_displayed() {
	    Assert.assertTrue(dp.isCRMrecordPageDisplayed() , "CRM Record page is not displayed");
	}

//----------------------------------------------------------------------------------------------------------------------------	
	
	//scenario outline for All 3 buttons in Add New CRM Record popup 
	@When("user clicks plus icon button on dashboard")
	public void user_clicks_plus_icon_button_on_dashboard() {
	    dp.clickAddBtn();
	}
	
	@Then("Add New CRM popup should be displayed")
	public void add_new_crm_popup_should_be_displayed() {
	    Assert.assertTrue(dp.isCRMrecordPageDisplayed() , "Add new CRM popup is not displayed");
	}
	
	@Then("{string} button should be displayed")
	public void button_should_be_displayed(String category) {
	    Assert.assertTrue(dp.isButtonDisplayed(category));
	}
	
	@When("user clicks {string} button")
	public void user_clicks_button(String category) {
	    dp.clickCategoryBtn(category);
	}
	
//----------------------------------------------------------------------------------------------------------------------	
	
	@When("user clicks the plus icon on dashboard")
	public void user_clicks_the_plus_icon_on_dashboard() {
	    dp.clickAddBtn();
	}
	
	@When("user clicks Create Form under New Lead")
	public void user_clicks_create_form_under_new_lead() {
	   dp.clickNewDealContainer();
	}
	
	@Then("Lead Contact Name textbox should be displayed")
	public void lead_contact_name_textbox_should_be_displayed() {
	   Assert.assertTrue(dp.isLeadContactNameBoxDisplayed() , "Lead contact name box is not displayed");
	}
	
	@Then("contact number textbox shoulde be displayed")
	public void contact_number_textbox_shoulde_be_displayed() {
	    Assert.assertTrue(dp.isContactNumberBoxDisplayed() , "Contact number box is not displayed");
	}
	
	@Then("company organization textbox shoulde be displayed")
	public void company_organization_textbox_shoulde_be_displayed() {
	    Assert.assertTrue(dp.isCompanyTextboxDisplayed() , "Company textbox is not displayed");
	}
	
	@Then("Email address textbox should be displayed")
	public void email_address_textbox_should_be_displayed() {
		Assert.assertTrue(dp.isEmailBoxDisplayed() , "Email box is not displayed");
	}
	
	@Then("Estimated lead value textbox shoulde be displayed")
	public void estimated_lead_value_textbox_shoulde_be_displayed() {
		Assert.assertTrue(dp.isEstimatedLeadValueBoxDisplayed() , "Estimated lead value textbox is not displayed");
	}
	
	@Then("Requirements summary textbox shoulde be displayed")
	public void requirements_summary_textbox_shoulde_be_displayed() {
	    Assert.assertTrue(dp.isReqSummaryTextBoxDisplayed() , "Requirement summary textbox is not displayed");
	}
	
	@Then("internal sales notes textbox shoulde be displayed")
	public void internal_sales_notes_textbox_shoulde_be_displayed() {
	    Assert.assertTrue(dp.isInternalSalesNotesDisplayed() , "Internal sales notes textbox is not displayed");
	}
	
	@Then("Assigned representative dropdown should be displayed")
	public void assigned_representative_dropdown_should_be_displayed() {
	    Assert.assertTrue(dp.isRepresentativeDD_displayed() , "Assigned representative dropdown is not displayed");
	}
	
	@Then("Lead source channel dropdown should be displayed")
	public void lead_source_channel_dropdown_should_be_displayed() {
	    Assert.assertTrue(dp.isLeadSourceDD_displayed() , "Lead source dropdown is not displayed");
	}
	
	@Then("Add Lead buton should be displayed")
	public void add_lead_buton_should_be_displayed() {
	     Assert.assertTrue(dp.isAddLeadBtnDisplayed() , "Add lead button is not displayed"); 
	}
	
	@Then("Cancel button should be displayed")
	public void cancel_button_should_be_displayed() {
	   Assert.assertTrue(dp.isCancelBtDisplayed() , "Cancel button is not displayed");
	}
	
	
//--------------------------------------------------------------------------------------------------------------
	
	@When("user clicks the plus icon on dashboard page")
	public void user_clicks_the_plus_icon_on_dashboard_page() {
	    dp.clickAddBtn();
	}
	
	@When("user enters {string} in lead Contact Name textbox")
	public void user_enters_in_lead_contact_name_textbox(String name) {
	   dp.enterLeadContactText(name);
	}
	
	@When("user enters {string} in contact number textbox")
	public void user_enters_in_contact_number_textbox(String number) {
	   dp.enterContactNumber(number);
	}
	
	@When("user enters {string} in company organization textbox")
	public void user_enters_in_company_organization_textbox(String companyName) {
	   dp.enterCompanyName(companyName);
	}
	
	@When("user enters {string} in Email address textbox")
	public void user_enters_in_email_address_textbox(String Email) {
	   dp.enterEmailAddress(Email);
	}
	
	@When("user enters {string} in estimated lead value textbox")
	public void user_enters_in_estimated_lead_value_textbox(String lead_value) {
	   dp.enterEstimatedLeadValue(lead_value);
	}
	
	@When("user enters {string} in requirements summary textbox")
	public void user_enters_in_requirements_summary_textbox(String summary) {
	    dp.enterReqSummaryText(summary);
	}
	
	@When("user enters {string} in internal sales notes")
	public void user_enters_in_internal_sales_notes(String salesNote) {
	    dp.enterInternalSalesNotes(salesNote);
	}
	
	@When("user clicks Add Lead button")
	public void user_clicks_add_lead_button() {
	    dp.clickAddLeadBtn();
	}
	
	@Then("all entered textbox values should be displayed correctly")
	public void all_entered_textbox_values_should_be_displayed_correctly() {
	  
	}
	
//----------------------------------------------------------------------------------------------------------------------	
		
	@When("user clicks Asigned Representative dropdown")
	public void user_clicks_asigned_representative_dropdown() {
	    dp.selectAssignedRepDD();
	}
	
	@Then("Asigned Representative dropdown options should be displayed")
	public void asigned_representative_dropdown_options_should_be_displayed() {
	    dp.selectLeadSourceChannelDD();
	}
	
	@When("user clicks Lead Source Channel dropdown")
	public void user_clicks_lead_source_channel_dropdown() {
	   
	}
	
	@Then("Lead Source Channel dropdown options should be visible")
	public void lead_source_channel_dropdown_options_should_be_visible() {
	    
	}

	
//------------------------------------------------------------------------------------------------------------------------
	/*
	 	
	@When("user clicks plus icon")
	public void user_clicks_plus_icon() {
	   
	}
	
	@Then("Filter Record Type Textbox should be displayed")
	public void filter_record_type_textbox_should_be_displayed() {
	    
	}
	
	@When("user enters {string} in filter Record Type textbox")
	public void user_enters_in_filter_record_type_textbox(String string) {
	 
	}
	
	@Then("matching CRM should be displayed")
	public void matching_crm_should_be_displayed() {
	   
	}

//------------------------------------------------------------------------------------------------------------------------

	@When("user clicks plus icon button on dashboard")
	public void user_clicks_plus_icon_button_on_dashboard() {
	    
	}
	
	@Then("Add New CRM popup should be displayed")
	public void add_new_crm_popup_should_be_displayed() {
	    
	}
	
	@Then("{string} button should be displayed")
	public void button_should_be_displayed(String string) {
	   
	}
	
	@When("user clicks {string} button")
	public void user_clicks_button(String string) {
	    
	}

//----------------------------------------------------------------------------------------------------------------------

	@When("user clicks plus icon button on dashboard")
	public void user_clicks_plus_icon_button_on_dashboard() {
	    
	}
	
	@Then("Add New CRM popup should be displayed")
	public void add_new_crm_popup_should_be_displayed() {
	    
	}
	
	@Then("{string} button should be displayed")
	public void button_should_be_displayed(String string) {
	    
	}
	
	@When("user clicks {string} button")
	public void user_clicks_button(String string) {
	    
	}

//----------------------------------------------------------------------------------------------------------------------

	@When("user clicks the plus icon")
	public void user_clicks_the_plus_icon() {
	   
	}
	
	@Then("New Lead Card should be displayed")
	public void new_lead_card_should_be_displayed() {
	    
	}
	
	@When("user clicks Create Form under New Lead Card")
	public void user_clicks_create_form_under_new_lead_card() {
	    
	}
	
	@Then("Add New Lead form should be displayed")
	public void add_new_lead_form_should_be_displayed() {
	   
	}


*/


	
	
	
//	@When("user clicks plus icon button on dashboard")
//	public void user_clicks_plus_icon_button_on_dashboard() {
//	    dp.clickAddBtn();
//	}
//	
//	@Then("Add New CRM popup should be displayed")
//	public void add_new_crm_popup_should_be_displayed() {
//	   Assert.assertTrue(dp.isCRMrecordPageDisplayed() , "CRM Record page is not displayed");
//	}
//	
//	@Then("{string} button should be displayed")
//	public void button_should_be_displayed(String string) {
//	    
//	}

	
	

	
	

}
