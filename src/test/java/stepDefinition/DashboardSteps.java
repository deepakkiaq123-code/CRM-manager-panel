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
	
	@When("user clicks the plus icon")
	public void user_clicks_the_plus_icon() {
	   dp.clickAddBtn();
	}
	
	@Then("Add New CRM Record should be displayed")
	public void Add_New_CRM_Record_should_be_displayed() {
	    Assert.assertTrue(dp.isAddNewCRMHeadingDisplayed() , "Add New CRM Record is not displayed");
	}
	
	@When("user clicks Create Form under New Lead Card")
	public void user_clicks_create_form_under_new_lead_card() {
	      dp.clickNewLeadContainer();
	}
	
	@Then("Add New Lead form should be displayed")
	public void add_new_lead_form_should_be_displayed() {
	   Assert.assertTrue(dp.isAddNewLeadFormDisplayed() , "Add new Lead Formpage is not displayed");
	}
	
//-------------------------------------------------------------------------------------------------------------------
	
	@When("user clicks the plus icon on dashboard")
	public void user_clicks_the_plus_icon_on_dashboard() {
	    dp.clickAddBtn();
	}
	
	@When("user clicks Create Form under New Lead")
	public void user_clicks_create_form_under_new_lead() {
	   dp.clickNewLeadContainer();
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
	  // Assert.assertTrue(dp.isAssignedRepOptionsDisplayed() , "Assigned rep dropdown is not displayed");
	}
	
	@When("user clicks Lead Source Channel dropdown")
	public void user_clicks_lead_source_channel_dropdown() {
	   dp.selectLeadSourceChannelDD();
	}
	
	@Then("Lead Source Channel dropdown options should be visible")
	public void lead_source_channel_dropdown_options_should_be_visible() {
	  //  Assert.assertTrue(dp.isLeadSourceOptionsDisplayed() , "Lead source options not displayed");
	}

	
//------------------------------------------------------------------------------------------------------------------------
	
	 	
	@When("user clicks plus icon")
	public void user_clicks_plus_icon() {
	   // Need to get locator ?
	}
	
	@Then("Filter Record Type Textbox should be displayed")
	public void filter_record_type_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isFilterRecordBoxDisplayed() , "Filter bos is not displayed");
	}
	
	@When("user enters {string} in filter Record Type textbox")
	public void user_enters_in_filter_record_type_textbox(String text) {
	   dp.enterFilterRecordText(text);
	}
	
	@Then("{string} should be displayed")
	public void crm_should_be_displayed(String crmName) {
	   // need to find dynamic locators
	}

//------------------------------------------------------------------------------------------------------------------


	
	@When("user clicks the plus icon on dashboard and clicks New Deal Container")
	public void user_clicks_the_plus_icon_on_dashboard_and_clicks_new_deal_container() {
	    dp.clickNewDealContainer();
	}
	
	@Then("New Deal Form should be displayed")
	public void new_deal_form_should_be_displayed() {
	    Assert.assertTrue(dp.isNewDealFormDisplayed() , "New Deal Form is not displayed");
	}
//-----------------------------------------------------
	
	
	@Then("Deal name textbox should be displayed")
	public void deal_name_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isdealNameTextboxDisplayed() , "New Deal Name Textbox is not displayed");
	}
	
	@Then("Deal value textbox should be displayed")
	public void deal_value_textbox_should_be_displayed() {
	   Assert.assertTrue(dp.isDealValueTextboxDisplayed() , "Deal value textbox is not displayed");
	}
	
	@Then("Probability textbox should be displayed")
	public void probability_dropdown_should_be_displayed() {
	    Assert.assertTrue(dp.isDealValueTextboxDisplayed() , "Deal value textbox is not displayed");
	}
	
	@Then("Expected close date field should be displayed")
	public void expected_close_date_field_should_be_displayed() {
	   Assert.assertTrue(dp.isDateFieldDisplayed() , "Date field is not displayed");
	}
	
	@Then("Notes textbox should be displayed")
	public void notes_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isNotesTextboxDisplayed() , "Notes textbox is not displayed");
	}
	
	@Then("Add Deal button should be displayed")
	public void add_deal_button_should_be_displayed() {
	    Assert.assertTrue(dp.isAddDealButtonDisplayed() , "Add deal button is not displayed");
	}
//-------------------------------------------------------------------------------------------------------------
	
	@When("user clicks on customer entity dropdown")
	public void user_clicks_on_customer_entity_dropdown() {
	    dp.clickCustomerEntityDropdown();
	}
	
	@Then("customer entity dropdown options should be displayed")
	public void customer_entity_dropdown_options_should_be_displayed() {
	    Assert.assertTrue(dp.isCustomerEntityDD_displayed() , "Customer entity dropdown options are not displayed");
	}
	
	@When("user clicks on stage dropdown")
	public void user_clicks_on_stage_dropdown() {
	    dp.clickStagedDropdown();
	}
	
	@Then("stage dropdown options should be displayed")
	public void stage_dropdown_options_should_be_displayed() {
	    Assert.assertTrue(dp.isStagedDropdownDisplayed() , "Staged dropdown is not displayed");
	}
	
//--------------------------------------------------------------------------------------------------------------------	
	
	@When("user enters {string} in Deal Name")
	public void user_enters_in_deal_name(String text) {
	     dp.enterTextInDealname(text);
	}
	
	@Then("Deal Name should contain {string}")
	public void deal_name_should_contain(String expectedText) {
	    String actualText   = dp.getDealnameText();
	    
	//  Assert.assertEquals(actualText,expectedText);
	    Assert.assertTrue(actualText.contains(expectedText));
	}
	
//---------------------------------------------------------------------------
	
	@When("user enters {string} in Deal Value textbox")
	public void user_enters_in_deal_value_textbox(String text) {
	    dp.enterTextInDealvalue(text);
	}
	
	@Then("Deal Value should contain {string}")
	public void deal_value_should_contain(String expectedValue) {
	   
	   String actualValue = dp.getDealvalueText(); 
	   Assert.assertTrue(actualValue.contains(expectedValue));
	}
	
//-------------------------------------------------------------------------------
	
	@When("user enters {string} in probability textbox")
	public void user_enters_in_probability_textbox(String text) {
	    dp.enterTextInProbabilityTextbox(text);
	}
	
	@Then("probability textbox should contain {string}")
	public void probability_textbox_should_contain(String expectedText) {
		
		String actualText = dp.getProbabilityText();
	    Assert.assertTrue(actualText.contains(expectedText));
	}
	
//---------------------------------------------------------------------------------
	
	@When("user enters {string} in Notes textbox")
	public void user_enters_in_notes_textbox(String text) {
	    dp.enterTextInNotesbox(text);
	}
	
	@Then("notes textbox should contain {string}")
	public void notes_textbox_should_contain(String expectedText) {
	    
		String actualText = dp.getNotesText();
		Assert.assertTrue(actualText.contains(expectedText));
	}

//-----------------------------------------------------------------------------------
	
	@When("user clicks on Expected Close Date")
	public void user_clicks_on_expected_close_date() {
	    
	}
	
	@Then("Date Picker should be displayed")
	public void date_picker_should_be_displayed() {
	    
	}

//-----------------------------------------------------------------------------------
	
	@When("user clicks the Add New Deal button without entering mandatory fields")
	public void user_clicks_the_add_new_deal_button_without_entering_mandatory_fields() {
	    dp.clickAddNewDealBtn();
	}
	
	@Then("Deal should not be created")
	public void deal_should_not_be_created() {
		Assert.assertTrue(dp.isErrorMsgDisplayed() , "Deal was created even though mandatory fields are empty");
	}
	
	@Then("appropriate validation message should be displayed")
	public void appropriate_validation_message_should_be_displayed() {
	    Assert.assertTrue(dp.isErrorMsgDisplayed() , "Deal was created even though mandatory fields are empty");
	}
	
//-----------------------------------------------------------------------------------------
	
	@When("user clicks on Cancel button")
	public void user_clicks_on_cancel_button() {
	    dp.clickCancelBtn_DealContainer();
	}
	
	@Then("Add New Deal form should be closed")
	public void add_new_deal_form_should_be_closed() {
	    Assert.assertFalse(dp.isAddNewDealFormDisplayed(),"New deal form is not closed even after clicking cancel button");
	}

//----------------------------------------------------------------------------------------
	
	@When("user clicks on close button")
	public void user_clicks_on_close_button() {
	  
	}
	
	@Then("Add New Deal form must be closed")
	public void add_new_deal_form_must_be_closed() {
		Assert.assertFalse(dp.isAddNewDealFormDisplayed(),"New deal form is not closed even after clicking close icon");
	}

//---------------------------------------------------------------------------------
	
/*	@When("user enters all mandatory fields")
	public void user_enters_all_mandatory_fields(String opt) {
	    dp.clickCustomerEntityDropdown();
	    dp.selectCustomerEntityOptions(opt);
	    dp.enterTextInDealname("Retail crm solutions");
	    dp.enterTextInDealvalue("50000");
	    dp.enterTextInProbabilityTextbox("5%");
	    dp.enterTextInNotesbox("Initial process starts");
	 
	}
	    
	@When("user clicks Add Deal button")
	public void user_clicks_add_deal_button() {
	   dp.clickAddNewDealBtn();
	}
	
	@Then("Deal should be created successfully")
	public void deal_should_be_created_successfully() {
	  
	}
*/
//-----------------------------------------------------------------------------------------------------------
//-----------------------------------------------------------------------------------------------------------	
//-------------------------------------------------------------------------------------------------------------	
	  //New Quotation container 
	
	
	
	
	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	    dp.clickNewQuotationContainer();
	}
	
	@Then("customer name entity dropdown should be displayed")
	public void customer_name_entity_dropdown_should_be_displayed() {
	    Assert.assertTrue(dp.isQuotation_CustomerNameDropdownDisplayed() , "Customer name dropdown is not displayed");
	}
	
	@Then("quotation owner created by field should be displayed")
	public void quotation_owner_created_by_field_should_be_displayed() {
		Assert.assertTrue(dp.isQuotationOwnerTextboxDisplayed() , "Quotation owner textbox is not displayed");
	}
	
	@Then("initial status tier dropdown should be displayed")
	public void initial_status_tier_dropdown_should_be_displayed() {
		Assert.assertTrue(dp.isInitialStatusDropdownDisplayed() , "Initial status tier dropdown is not displayed");
	}
	
	@Then("line item pricing breakdown section should be displayed")
	public void line_item_pricing_breakdown_section_should_be_displayed() {
		Assert.assertTrue(dp.isLineItemBreakdownDisplayed() , "Line item pricing breakdown is not displayed");
	}
	
	@Then("add item button should be displayed")
	public void add_item_button_should_be_displayed() {
		Assert.assertTrue(dp.isAddItemBtnDisplayed() , "Add item button is not displayed");
	}
	
	@Then("generate quotation button should be displayed")
	public void generate_quotation_button_should_be_displayed() {
		Assert.assertTrue(dp.isGenerateQuotationBtnDisplayed() , "Generate quotation button is not displayed");
	}
	
	@Then("Cancel button in quotation form should be displayed")
	public void cancel_button_in_quotation_form_should_be_displayed() {
		Assert.assertTrue(dp.isQuotation_CancelBtnDisplayed() , "Cancel button is not displayed");
	}
//-----------------------------------------------------------------------------------------------------------

	
/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	    
	}
*/	
	@When("user enters {string} in textbox")
	public void user_enters_in_textbox(String name) {
	    dp.enterQuotationOwnerTextBox(name);
	}
	
	@Then("{string} should be displayed on textbox")
	public void should_be_displayed_on_textbox(String expectedText) {
	    String actualText = dp.getOwnerName_inQuotationOwnerTextbox();
	    
	    Assert.assertEquals(actualText, expectedText , "Text does not match");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	   
	}
*/	
	@When("user clicks on add item button in create new quotation form")
	public void user_clicks_on_add_item_button_in_create_new_quotation_form() {
	   dp.click_quotationAddItemBtn();
	}
	
	@Then("new line item should be displayed")
	public void new_line_item_should_be_displayed() {
	   Assert.assertTrue(dp.isNewLineItemDisplayed() , "New line Item is not displayed");
	}
	
//------------------------------------------------------------------------------------------------------------	
	@When("user clicks on add item button")
	public void user_clicks_on_add_item_button() {
	    dp.click_quotationAddItemBtn();
	}
	
	@Then("item should be added")
	public void item_should_be_added() {
	    Assert.assertTrue(dp.isNewLineItemDisplayed() , "New Line Item is not displayed");	
	}
	
	@When("user clicks on delete item button")
	public void user_clicks_on_delete_item_button() {
	    // to find delete svg locator 
	}
	
	@Then("item should be removed")
	public void item_should_be_removed() {
	    boolean actualResult = dp.isNewLineItemDisplayed();
	    
	    Assert.assertTrue(actualResult,"New line item still exist after clicking delete icon");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	  
	}
*/	
	@When("user selects a customer name from dropdown")
	public void user_selects_a_customer_name_from_dropdown(String option) {
	    dp.selectDropdownOption(option);
	}
	
	@Then("selected customer name should be displayed")
	public void selected_customer_name_should_be_displayed(String expectedText) {
	   String actualText = dp.getSelectedOption();
	   
	   Assert.assertTrue(expectedText.contains(actualText),"customer name does not match");
	// Assert.assertEquals(actualText, expectedText , "customer name does not match");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	   
	}
*/	
	@When("user selects initial status tier dropdown")
	public void user_selects_initial_status_tier_dropdown(String option) {
	      dp.selectInitialStatusDD(option);
	}
	
	@Then("selected status tier should be displayed")
	public void selected_status_tier_should_be_displayed(String expectedText) {
	    String actualText = dp.getSelectedInitialStatusOption();
		
	    Assert.assertTrue(expectedText.contains(actualText));
	//  Assert.assertEquals(actualText, expectedText , "Selected option does not match");
	}

//-----------------------------------------------------------------------------------------------------------


/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	    
	}
*/	
	@When("user clicks on close icon")
	public void user_clicks_on_close_icon() {
	   // to find xpath for close icon
	}
	
	@Then("create new quotation container should be closed")
	public void create_new_quotation_container_should_be_closed() {
	   Assert.assertFalse(dp.isCreateNewQuotationDisplayed() , "Still create new quotation form is displayed even after clicking close button");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	   
	}
*/	
	@When("user enters line item details")
	public void user_enters_line_item_details(String option) {
	  dp.selectNewLineItemOption(option);
	  
	}
	
	@Then("subtotal should be calculated correctly")
	public void subtotal_should_be_calculated_correctly() {
	   
		int quantity       = Integer.parseInt(dp.getQtyBoxValue());
		int price          = Integer.parseInt(dp.getPriceBoxValue());
		
		int expectedTotal  = quantity*price;
		int actualSubTotal = Integer.parseInt(dp.getSubTotalBoxValue()); 
		
		Assert.assertEquals(actualSubTotal, expectedTotal , "Subtotal calculation is incorrect");
	}
	
	@Then("executive discount should be calculated correctly")
	public void executive_discount_should_be_calculated_correctly() {
	  // Already written assertion 
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	   
	}
*/	
	@When("user clicks on generate quotation button")
	public void user_clicks_on_generate_quotation_button() {
	    dp.clickGenerateQuotationBtn();
	}
	
	@Then("mandatory field validation messages should be displayed")
	public void mandatory_field_validation_messages_should_be_displayed() {
	    
	}

//-----------------------------------------------------------------------------------------------------------		

	@When("user clicks the plus icon on dashboard and clicks New Quotation container")
	public void user_clicks_the_plus_icon_on_dashboard_and_clicks_new_quotation_container() {
	    // need to find locator yet
	}
	
	@Then("create new quotation form should be displayed")
	public void create_new_quotation_form_should_be_displayed() {
	    Assert.assertTrue(dp.isCreateNewQuotationDisplayed() , "Create New Quotation form is not displayed");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on create new quotation container")
	public void user_clicks_on_create_new_quotation_container() {
	    
	}
*/	
	@When("user user clicks on cancel button")
	public void user_user_clicks_on_cancel_button() {
	   dp.clickQuotationCancelBtn();
	}
	
	@Then("create new quotation container must be closed")
	public void create_new_quotation_container_must_be_closed() {
		Assert.assertFalse(dp.isCreateNewQuotationDisplayed() , "Still create new quotation form is displayed even after clicking close button");
	}

	
//-----------------------------------------------------------------------------------------------------------	
//-----------------------------------------------------------------------------------------------------------
//-----------------------------------------------------------------------------------------------------------
      
	        // ADD NEW CUSTOMER CONTAINER 	
	

	
	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	    dp.clickAddNewCustomerContainer();
	}
	
	@When("user selects account tier dropdown")
	public void user_selects_account_tier_dropdown(String option) {
	    dp.selectAccTierDropdown(option);
	}
	
	@Then("selected account tier should be displayed")
	public void selected_account_tier_should_be_displayed(String expectedText) {
	    String actualText = dp.getSelectedAccTierDropdown();
	    
	    Assert.assertTrue(expectedText.contains(actualText));
	}

//-----------------------------------------------------------------------------------------------------------

/*  Repeated Method :-
	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	    
	}
*/	
	@When("user clicks Cancel button on Add New Customer formpage")
	public void user_clicks_cancel_button_on_add_new_customer_formpage() {
	    dp.clickCancelBtn_addNewCustomer();
	}
	
	@Then("Add New Customer Container should be closed")
	public void add_new_customer_container_should_be_closed() {
	    Assert.assertFalse(dp.isCustomerFormPageDisplayed(),"Customer container is not closed even though cancel button was clicked");
	}

//-----------------------------------------------------------------------------------------------------------

/*
	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	    
	}
*/		
	@Then("Account Organization name textbox should be displayed")
	public void account_organization_name_textbox_should_be_displayed() {
	   Assert.assertTrue(dp.isAccOrganizationNameDisplayed(),"Account Organization name textbox is not displayed");
	}
	
	@Then("Industry department subtitle textbox should be displayed")
	public void industry_department_subtitle_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isIndustrySubtitleDisplayed(),"Industry department subtitle textbox is not displayed");
	}
	
	@Then("Annual contract value textbox should be displayed")
	public void annual_contract_value_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isAnnualContractTextboxDisplayed(),"Annual contract value textbox is not displayed");
	}
	
	@Then("Primary contact person textbox should be displayed")
	public void primary_contact_person_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isPrimaryContactTextboxDisplayed(),"Primary contact person textbox is not displayed");
	}
	
	@Then("Primary contact Email textbox should be displayed")
	public void primary_contact_email_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isPrimaryContactEmailTextboxDisplayed(),"Primary contact Email textbox is not displayed");
	}
	
	@Then("Direct contact phone number textbox should be displayed")
	public void direct_contact_phone_number_textbox_should_be_displayed() {
	   Assert.assertTrue(dp.isPhoneNumTextboxDisplayed(),"Direct contact phone number textbox is not displayed");
	}
	
	@Then("Initial notes textbox should be displayed")
	public void initial_notes_textbox_should_be_displayed() {
	    Assert.assertTrue(dp.isInitialNotesTextboxDisplayed(),"Initial notes textbox is not displayed");
	}
	
	@Then("Add Customer button should be displayed")
	public void add_customer_button_should_be_displayed() {
	    Assert.assertTrue(dp.isAddCustomerBtnDisplayed(),"Add Customer button is not displayed");
	}
	
	@Then("Cancel-button be displayed")
	public void cancel_button_be_displayed() {
	    Assert.assertTrue(dp.isNewCustomerCancelBtnDisplayed(),"Cancel button is not displayed");
	}

//-----------------------------------------------------------------------------------------------------------

/*	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	 
	}
*/	
	@When("user selects account health projection dropdown")
	public void user_selects_account_health_projection_dropdown(String option) {
	    dp.selectAccHealthDropdown(option);
	}
	
	@Then("selected selected health projection option should be displayed")
	public void selected_selected_health_projection_option_should_be_displayed(String expectedText) {
	    String actualText = dp.getSelectedHealthDD_Option();
	    
	    Assert.assertTrue(expectedText.contains(actualText));
	}
	
//-----------------------------------------------------------------------------------------------------------
/*
	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	    
	}
*/	
	@When("user enters {string} in Account Organization name textbox and it should be displayed the same")
	public void user_enters_in_account_organization_name_textbox_and_it_should_be_displayed_the_same(String name) {
	    dp.enterAccOrganizationName(name);
	}
	
	@When("user enters {string} in Industry / Department Subtitle textbox and it should be displayed the same")
	public void user_enters_in_industry_department_subtitle_textbox_and_it_should_be_displayed_the_same(String text) {
	    dp.enterIndustryText(text);
	}
	
	@When("user enters {string} in Annual contract value textbox and it should be displayed the same")
	public void user_enters_in_annual_contract_value_textbox_and_it_should_be_displayed_the_same(String value) {
	    dp.enterAnnualContractValue(value);
	}
	
	@When("user enters {string} in Primary contact person textbox and it should be displayed the same")
	public void user_enters_in_primary_contact_person_textbox_and_it_should_be_displayed_the_same(String contact) {
	    dp.enterPrimaryContactText(contact);
	}
	
	@When("user enters {string} in Primary contact Email textbox and it should be displayed the same")
	public void user_enters_in_primary_contact_email_textbox_and_it_should_be_displayed_the_same(String email) {
	    dp.enterPrimaryContactEmail(email);
	}
	
	@When("user enters {string} in Direct contact phone number textbox and it should be displayed the same")
	public void user_enters_in_direct_contact_phone_number_textbox_and_it_should_be_displayed_the_same(int num) {
	   dp.enterPHnumber(num);
	}
	
	@When("user enters {string} in Initial notes textbox and it should be displayed the same")
	public void user_enters_in_initial_notes_textbox_and_it_should_be_displayed_the_same(String text) {
	    dp.enterInitialNotesTextBox(text);
	}
	
	@Then("user clicks Add Customer button")
	public void user_clicks_add_customer_button() {
	    dp.clickAddCustomerBtn();
	}
	
//-----------------------------------------------------------------------------------------------------------

/*
	@When("user clicks on Add New Customer container")
	public void user_clicks_on_add_new_customer_container() {
	    
	}
*/	
	@When("user clicks Add Customer button without entering mandatary fields")
	public void user_clicks_add_customer_button_without_entering_mandatary_fields() {
	    dp.clickAddCustomerBtn();
	}
	
	@Then("user should see mandatory field validation message")
	public void user_should_see_mandatory_field_validation_message() {
	    
	}

//-----------------------------------------------------------------------------------------------------------

 
	@When("user clicks clicks the plus icon on dashboard and clicks New Customer Account container")
	public void user_clicks_clicks_the_plus_icon_on_dashboard_and_clicks_new_customer_account_container() {
	    //yet to find locator for +icon
		dp.clickNewCustomerContainer();
	}
	
	@Then("Add new customer form is displayed")
	public void add_new_customer_form_is_displayed() {
	    Assert.assertTrue(dp.isAddNewCustomerFormDisplayed(),"Add new customer form is not displayed");
	}
	
//-----------------------------------------------------------------------------------------------------------
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	

}
