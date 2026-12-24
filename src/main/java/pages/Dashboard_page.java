package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import junit.framework.Assert;
import utilities.Elementutils;

public class Dashboard_page {
	
	WebDriver driver;
	
	//LOCATORS :
	private Elementutils utils; 
	private By dashboardPage        = By.xpath("//span[text()='CRM Manager Dashboard']");
	
	private By searchBox            = By.xpath("//input[@placeholder=\"Search records, quotes, leads...\"]");
	
	private By week_button          = By.xpath("//button[text()=\"W\"]");
	private By week_graph           = By.xpath("//*[local-name()='tspan' and normalize-space(.)='Mon']");
	private By month_button         = By.xpath("//button[text()=\"M\"]");
	private By month_graph          = By.xpath("//*[local-name()='tspan' and normalize-space(.)='Jan']");
	private By year_button          = By.xpath("//button[text()=\"Y\"]");
	private By year_graph           = By.xpath("//*[local-name()='tspan' and normalize-space(.)='2022']");
	
	private By crmRecordSearchBox   = By.xpath("//input[@placeholder='Filter record type (Deals,Leads,Quotati...']");

	
	//Buttons on Add New CRM Record Division
	private By allRecordsBtn        = By.xpath("//button[text()='All Records']");
	private By salesAndPipelineBtn  = By.xpath("//button[text()='Sales & Pipeline']");
	private By accountAndCareBtn    = By.xpath("//button[text()='Accounts & Care']");
	
	
	
	//New Lead DivisionBox
	private By newLeadDivision      = By.xpath("//h3[normalize-space()='New Lead']/ancestor::div[contains(@class,'group')]");
	private By leadContactName      = By.xpath("//input[@name='leadName']");
	private By contactNumber        = By.xpath("//input[@type='tel']");
	private By company              = By.xpath("//input[@name='companyName']");
	private By emailAddress         = By.xpath("//input[@name='email']");
	private By leadValue            = By.xpath("//input[@name='estimatedLeadValue']");
	private By assignedRepDropdown  = By.xpath("//select[@name='assignTo']");
	private By leadSourceChannel_dd = By.xpath("//select[@name='leadSource']");
	private By requirmentSummaryBox = By.xpath("//textarea[@name='requirement']");
	private By internalSalesNotes   = By.xpath("//textarea[@name='managerNotes']");
	private By addLeadBtn           = By.xpath("//button[text()='Add Lead']");
	private By leadCancelBtn        = By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	
	//New Deal DivisionBox
	private By addNewDealText       = By.xpath("//h2[text()='Add New Deal']");
	private By customerEntityDD     = By.xpath("//select[@name='customerentity']");
	private By dealNameBox          = By.xpath("//input[@name='dealname']");
	private By dealValueBox         = By.xpath("//input[@name='dealvalue']");
	private By stageDropdown        = By.xpath("//select[@name='stage']");
	private By probabilityBox       = By.xpath("//input[@name='probability']");
	private By selectDate           = By.xpath("//input[@placeholder='Select Date']");  //Date picker
	private By notesBox             = By.xpath("//input[@name='notes']");
	private By addDealBtn           = By.xpath("//button[text()='Add Deal']");
	private By dealCancelBtn        = By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	//New Quotation DivisionBox
	private By customerName         = By.xpath("//select[@name='leadId']"); 
	private By quotationOwner       = By.xpath("//input[@name='address']");
	private By initialStatusTier    = By.xpath("//select[@name='initialStatus']");
	private By addItem              = By.xpath("//button[text()='Add Item']");
	
// ADD ITEM , DELETE IEM , Check subTotal ..... pending 	
	
	private By generateQuotationBtn = By.xpath("//button[text()='Genearate Quotation']");
	private By newQuotationCancelBtn= By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	//New Order Box is not clickable !!
	
	
   //Add new customer 
	private By accountName          = By.xpath("//input[@placeholder='Enter Account Name']");
	private By industrySubtitle     = By.xpath("//input[@placeholder='e.g Cloud security & Devops']");
	private By accountTier          = By.xpath("//select[@name='accountTier']");
	private By annualContractValue  = By.xpath("//input[@name='annualContractValue']");
	private By primaryContactPerson = By.xpath("//input[@name='primaryContactName']");
	private By primaryContactEmail  = By.xpath("//input[@name='email']");
	private By directContactPhone   = By.xpath("//input[@type='tel']");
	private By acc_HealthProjection = By.xpath("//select[@name='healthProjection']");
	private By initialNotesAcc      = By.xpath("//textarea[@type='textg']");
	private By addCustomerBtn       = By.xpath("//button[text()='Add Customer']");
	private By newCustomerCancelBtn = By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	
	//Log Support Ticket Division
	private By logSupportTckCustomerName      = By.xpath("//select[@name='leadId']");
	private By logSupportTckCompanyAcc        = By.xpath("//input[@placeholder='e.g. Global Corp']");
	private By logSupportTckEmail             = By.xpath("//input[@placeholder='alex.sterling@gmail.com']");
	private By logSupportTckContactPhone      = By.xpath("//input[@type='tel']");
	private By logSupportTckIssueCategory     = By.xpath("//select[@name='issueCategory']");
	private By logSupportTckSupportSpecialist = By.xpath("//select[@name='assignedSupport']");
	private By logSupportTckDescription       = By.xpath("//textarea[@name='description']");
	private By logSupportTckDiagnostics       = By.xpath("//textarea[@name='notes']");
	private By logSupportTckCheckBox_1        = By.xpath("//input[@name='automatedMsg']");
	private By logSupportTckCheckBox_2        = By.xpath("//input[@name='executiveAlert']");
	private By submitAndDispatchBtn           = By.xpath("//button[text()='Submit & Dispatch Ticket']");
	private By logSupportTckCancelBtn         = By.xpath("//button[text()='Cancel']"); 
//  x (close icon) svg element -- locators ????
	

	
	
	
	
	public Dashboard_page(WebDriver driver) {
		this.driver=driver;
		this.utils= new Elementutils(driver);
	}
	
	public boolean isDashboardpageDisplayed() {
		return driver.getCurrentUrl().contains("dashboard");
	}
	
	public void enterSearchText(String text) {   // Enter text in search Box
		utils.clear(searchBox);
		utils.sendKeys(searchBox, text);
	}
	
	public String getSearchText() {              //Get what we entered in that search Box
		return utils.getText(searchBox);
	}

	public void clickWeekBtn() {
		utils.click(week_button);
	}
	
	public String weekGraph() {
		return utils.getText(week_graph);
	}
	
	public void clickMonthBtn() {
		utils.click(month_button);
	}
	
	public String monthGraph() {
		return utils.getText(month_graph);
	}
	
	public void clickYearBtn() {
		utils.click(year_button);
	}
	
	public String yearGraph() {
		return utils.getText(year_graph);
	}
	
	public void clickAddBtn() {
		//problem -- need to locate add button 
	}
	
	public boolean isCRMrecordPageDisplayed() {
		return utils.isDisplayed(crmRecordSearchBox);
	}
	
//---------------------------===================-------------------------
	public boolean isButtonDisplayed(String category) {
		
		switch (category) {
		case "All Records":
			return utils.isDisplayed(allRecordsBtn);
		case "Sales & Pipeline":
			return utils.isDisplayed(salesAndPipelineBtn);
		case "Accounts & Care":
			return utils.isDisplayed(accountAndCareBtn);
			
			default:
				throw new
				IllegalArgumentException("Invalid category: "+category);
		}
	}
	public void clickCategoryBtn(String category) {
		switch (category) {
		 case "All Records":
			 utils.click(allRecordsBtn);
			 break;
		 case "Sales & Pipelines":
			 utils.click(salesAndPipelineBtn);
			 break;
		 case "Accounts & Care":
			 utils.click(accountAndCareBtn);
			 break;
			 
		 default:
			 throw new
			 IllegalArgumentException("Invalid category : "+category);
		}
	}
//------------------------===================-------------------------	
	
	public void clickNewDealContainer() {
		utils.click(newLeadDivision);
	}
	
	public boolean isLeadContactNameBoxDisplayed() {
		return utils.isDisplayed(leadContactName);
	}
	
	public boolean isContactNumberBoxDisplayed() {
		return utils.isDisplayed(contactNumber);
	}
	
	public boolean isCompanyTextboxDisplayed() {
		return utils.isDisplayed(company);
	}
	
	public boolean isEmailBoxDisplayed() {
		return utils.isDisplayed(emailAddress);
	}
	
	public boolean isEstimatedLeadValueBoxDisplayed(){
		return utils.isDisplayed(leadValue);		
	}
	
	public boolean isReqSummaryTextBoxDisplayed() {
		return utils.isDisplayed(requirmentSummaryBox);
	}
	
	public boolean isInternalSalesNotesDisplayed() {
		return utils.isDisplayed(internalSalesNotes);
	}
	
	public boolean isRepresentativeDD_displayed() {
		return utils.isDisplayed(assignedRepDropdown);
	}
	
	public boolean isLeadSourceDD_displayed() {
		return utils.isDisplayed(leadSourceChannel_dd);
	}
	
	public boolean isAddLeadBtnDisplayed() {
		return utils.isDisplayed(addLeadBtn);
	}
	
	public boolean isCancelBtDisplayed() {
		return utils.isDisplayed(leadCancelBtn);
	}
	
	public void enterLeadContactText(String name) {
		utils.sendKeys(leadContactName,name);
	}
	
	public void enterContactNumber(String number) {
		utils.sendKeys(contactNumber, number);
	}
	
	public void enterCompanyName(String companyName) {
		utils.sendKeys(company, companyName);
	}
	
	public void enterEmailAddress(String Email) {
		utils.sendKeys(emailAddress, Email);
	}
	
	public void enterEstimatedLeadValue(String lead_value) {
		utils.sendKeys(leadValue, lead_value);
	}
	
	public void enterReqSummaryText(String summary) {
		utils.sendKeys(requirmentSummaryBox, summary);
	}
	
	public void enterInternalSalesNotes(String salesNote) {
		utils.sendKeys(internalSalesNotes, salesNote);
	}
	
	public void clickAddLeadBtn() {
		utils.clear(addLeadBtn);
	}
	
	
//-------------------------------------------
	
	public void selectAssignedRepDD() {
		utils.click(assignedRepDropdown);
	}
	
	public void selectLeadSourceChannelDD() {
		utils.click(leadSourceChannel_dd);
	}
	
	public void leadSourceDD_options() {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
