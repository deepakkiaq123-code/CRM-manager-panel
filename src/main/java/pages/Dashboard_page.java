package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
//import antlr.collections.List;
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
	private By addNewCRMHeading     = By.xpath("//h2[text()='Add New CRM Record']");
	
	//Dynamic Locator : for 6 Record cards 
    private By matchingCRM(String crmName) {
    	return By.xpath("//h3[normalize-space(.)='" + crmName +"']");
    }
	
	//Buttons on Add New CRM Record Division
	private By allRecordsBtn        = By.xpath("//button[text()='All Records']");
	private By salesAndPipelineBtn  = By.xpath("//button[text()='Sales & Pipeline']");
	private By accountAndCareBtn    = By.xpath("//button[text()='Accounts & Care']");
	
	
	
    //New Lead DivisionBox
	private By newLeadDivision      = By.xpath("//h3[normalize-space()='New Lead']/ancestor::div[contains(@class,'group')]");
	private By addNewLeadFormpage   = By.xpath("//h2[text()='Add New Lead']");
	private By leadContactName      = By.xpath("//input[@name='leadName']");
	private By contactNumber        = By.xpath("//input[@type='tel']");
	private By company              = By.xpath("//input[@name='companyName']");
	private By emailAddress         = By.xpath("//input[@name='email']");
	private By leadValue            = By.xpath("//input[@name='estimatedLeadValue']");
	private By assignedRepDropdown  = By.xpath("//select[@name='assignTo']");
	private By assignedRepDdOptions = By.xpath("//select[@name='assignTo']/option");//-------- 
	private By leadSourceChannel_dd = By.xpath("//select[@name='leadSource']");
	private By leadSourceOptions    = By.xpath("//select[@name='leadSource']/option");//------
	private By requirmentSummaryBox = By.xpath("//textarea[@name='requirement']");
	private By internalSalesNotes   = By.xpath("//textarea[@name='managerNotes']");
	private By addLeadBtn           = By.xpath("//button[text()='Add Lead']");
	private By leadCancelBtn        = By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
		
	
	//New Deal DivisionBox
	private By newDealDivision      = By.xpath("//h3[normalize-space()='New Deal']/ancestor::div[contains(@class,'group')]");
	private By addNewDealFormpage   = By.xpath("//h2[text()='Add New Deal']");
	private By customerEntityDD     = By.xpath("//select[@name='customerentity']");
	private By dealNameBox          = By.xpath("//input[@name='dealname']");
	private By dealValueBox         = By.xpath("//input[@name='dealvalue']");
	private By stageDropdown        = By.xpath("//select[@name='stage']");
	private By probabilityBox       = By.xpath("//input[@name='probability']");
	private By selectDate           = By.xpath("//input[@placeholder='Select Date']");  //Date picker
	private By notesBox             = By.xpath("//input[@name='notes']");
	private By validationErrorMsg   = By.xpath("//p[@class='text-red-400 text-sm mt-1']");
	private By addDealBtn           = By.xpath("//button[text()='Add Deal']");
	private By dealCancelBtn        = By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	//New Quotation DivisionBox
	private By newQuotationDivision = By.xpath("//h3[normalize-space()='New Quotation']/ancestor::div[contains(@class,'group')]");
	private By createNewQuotation   = By.xpath("//h2[text()='Create New Quotation']");
	private By customerNameDD       = By.xpath("//select[@name='leadId']"); 
	private By quotationOwner       = By.xpath("//input[@name='address']");
	private By initialStatusTierDD  = By.xpath("//select[@name='initialStatus']");
	private By lineItemBreakdown    = By.xpath("//h3[normalize-space()='Line Item Pricing Breakdown']");
	private By addItem              = By.xpath("//button[text()='Add Item']");
	private By newLineItem          = By.xpath("//select[@name='lineItems.0.productId']");
	private By quantityBox          = By.xpath("//input[@placeholder='Qty']");
	private By priceBox             = By.xpath("//input[@placeholder='Unit price']");
	private By subTotalBox          = By.xpath("//span[@class='w-24 text-right text-sm font-bold text-blue-800']");
	private By deleteIcon           = By.xpath(""); //need to findxpath 	
	private By generateQuotationBtn = By.xpath("//button[text()='Genearate Quotation']");
	private By newQuotationCancelBtn= By.xpath("//button[text()='Cancel']");
//  x (close icon) svg element -- locators ????
	
	
	
	//New Order Box is not clickable !!
	
	
   //Add new customer 
	private By newCustomerDivision  = By.xpath("//h3[normalize-space()='New Customer Account']/ancestor::div[contains(@class,'group')]");
	private By addNewCustomerForm   = By.xpath("//h2[text()='Add New Customer']");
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
	
	//////////////Methods////////////////
	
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
	
	public void clickNewLeadContainer() {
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
	
/*	public boolean isAssignedRepOptionsDisplayed() {
		List<WebElement> opt = driver.findElements(assignedRepDdOptions);
		for (WebElement option:opt) {
			Assert.assertTrue(option.isDisplayed(), "Options are not displayed");
		}
		return
	}
	*/
	public void selectLeadSourceChannelDD() {
		utils.click(leadSourceChannel_dd);
	}
	
/*	public boolean isLeadSourceOptionsDisplayed() {
		Select sel_sourceOptions = new Select(driver.findElement(leadSourceChannel_dd));
		return sel_sourceOptions.getOptions().size()>1;
	}
*/
//------------------------------------------------
	
	public boolean isFilterRecordBoxDisplayed() {
		return utils.isDisplayed(crmRecordSearchBox);
	}
	
	public void enterFilterRecordText(String text) {
		utils.clear(crmRecordSearchBox);
		utils.sendKeys(crmRecordSearchBox, text);
	}
	
//	public boolean isMatchingCRMDisplayed(String crmName) {
//		return utils.isDisplayed(m)
//	}
	
//---------------=======================-------------------
	
	public boolean isAddNewCRMHeadingDisplayed() {
		return utils.isDisplayed(addNewCRMHeading);
	}
	
	public boolean isAddNewLeadFormDisplayed() {
		return utils.isDisplayed(addNewLeadFormpage);
	}
	
//------------------------------------------------------------------------
	
	public void clickNewDealContainer() {
		utils.click(newDealDivision);
	}
	
	public boolean isNewDealFormDisplayed() {
		return utils.isDisplayed(addNewDealFormpage);
	}
	
	public boolean isdealNameTextboxDisplayed() {
		return utils.isDisplayed(dealNameBox);
	}
	public boolean isDealValueTextboxDisplayed() {
		return utils.isDisplayed(dealValueBox);
	}
	public boolean isProbabilityTextboxDisplayed() {
		return utils.isDisplayed(probabilityBox);
	}
	public boolean isDateFieldDisplayed() {
		return utils.isDisplayed(selectDate);
	}
	public boolean isNotesTextboxDisplayed() {
		return utils.isDisplayed(notesBox);
	}
	public boolean isAddDealButtonDisplayed() {
		return utils.isDisplayed(addDealBtn);
	}
	public boolean isCancelButtonDisplayed() {
		return utils.isDisplayed(dealCancelBtn);
	}
	
	
//------------------------------
	
	public void clickCustomerEntityDropdown() {
		utils.click(customerEntityDD);
	}
	
	public void selectCustomerEntityOptions(String option) {
		Select sel = new Select(driver.findElement(customerEntityDD));
		sel.selectByVisibleText(option);
	}
	
	public boolean isCustomerEntityDD_displayed() {
		Select sel = new Select(driver.findElement(customerEntityDD));
		
		List<WebElement> options = sel.getOptions();
		for(WebElement customerEntityDD_options : options) {
			if(customerEntityDD_options.getText().trim().isEmpty()) {
				return false;
			}
		}
		return !options.isEmpty();
	}
	
	public void clickStagedDropdown() {
		utils.click(stageDropdown);
	}
	public boolean isStagedDropdownDisplayed() {
		Select sel = new Select(driver.findElement(stageDropdown));
		
		List<WebElement> options = sel.getOptions();
		for(WebElement stagedropdown_options : options) {
			if(stagedropdown_options.getText().trim().isEmpty()) {
				return false;
			}
		}
		return !options.isEmpty();
	}
	
	public void enterTextInDealname(String text) {
		utils.clear(dealNameBox);
		utils.sendKeys(dealNameBox, text);
	}
	
	public String getDealnameText() {
		return utils.getAttribute(dealNameBox, "value");
	}
	
	public void enterTextInDealvalue(String text) {
		utils.clear(dealValueBox);
		utils.sendKeys(dealValueBox, text);
	}
	
	public String getDealvalueText() {
		return utils.getAttribute(dealValueBox, "value");
	}
	
	public void enterTextInProbabilityTextbox(String text) {
		utils.clear(probabilityBox);
		utils.sendKeys(probabilityBox, text);
	}
	
	public String getProbabilityText() {
		return utils.getAttribute(probabilityBox, "value");
	}
	
	public void enterTextInNotesbox(String text) {
		utils.clear(notesBox);
		utils.sendKeys(notesBox, text);
	}
	
	public String getNotesText() {
		return utils.getAttribute(notesBox, "value");
	}
	
	public void clickCloseDate() {
		utils.click(selectDate);
	}
	
	public void clickAddNewDealBtn() {
		utils.click(addDealBtn);
	}
	
	public boolean isErrorMsgDisplayed() {
		return utils.isDisplayed(validationErrorMsg);
	}
	
	public void clickCancelBtn_DealContainer() {
		utils.click(dealCancelBtn);
	}
	
	public boolean isAddNewDealFormDisplayed() {
		return utils.isDisplayed(addNewDealFormpage);
	}
	
	public void clickCloseBtn() {
		//pending -- locator of close svg element
	}
	
	
	
	
	
	
	
	
	
	
//--------------===========---------------------====================----------------  
	
	//QUOTATION Container
	
	
	public void clickNewQuotationContainer() {
		utils.click(newQuotationDivision);
	}
	
	public boolean isQuotation_CustomerNameDropdownDisplayed() {
		return utils.isDisplayed(customerNameDD);
	}
	
	public boolean isQuotationOwnerTextboxDisplayed() {
		return utils.isDisplayed(quotationOwner);
	}
	
	public boolean isInitialStatusDropdownDisplayed() {
		return utils.isDisplayed(initialStatusTierDD);
	}
	
	public boolean isLineItemBreakdownDisplayed() {
		return utils.isDisplayed(lineItemBreakdown);
	}
	
	public boolean isAddItemBtnDisplayed() {
		return utils.isDisplayed(addItem);
	}
	
	public boolean isGenerateQuotationBtnDisplayed() {
		return utils.isDisplayed(generateQuotationBtn);
	}
	
	public boolean isQuotation_CancelBtnDisplayed() {
		return utils.isDisplayed(newQuotationCancelBtn);
	}
	
//-------------------------------------------------------------
	
	public void enterQuotationOwnerTextBox(String name) {
		utils.clear(quotationOwner);
		utils.sendKeys(quotationOwner, name);
	}
	
	public String getOwnerName_inQuotationOwnerTextbox() {
		return utils.getAttribute(quotationOwner, "value");
	}
	
	public void click_quotationAddItemBtn() {
		utils.click(addItem);
	}
	
	public boolean isNewLineItemDisplayed() {
		return utils.isDisplayed(newLineItem);
	}
	
	public void clickCustomerNameDD() {
		utils.click(customerNameDD);
	}
	
	public void selectDropdownOption(String option_1) {
		Select sel = new Select(driver.findElement(customerNameDD));
		
		sel.selectByContainsVisibleText(option_1);	
	}
	
	public String getSelectedOption() {
		return utils.getAttribute(customerNameDD, "value");
	}
	
	public void selectInitialStatusDD(String option_2) {
		Select sel = new Select(driver.findElement(initialStatusTierDD));
		
		sel.selectByContainsVisibleText(option_2);
	}
	
	public String getSelectedInitialStatusOption() {
		return utils.getAttribute(initialStatusTierDD, "value");
	}
	
	public boolean isCreateNewQuotationDisplayed() {
		return utils.isDisplayed(createNewQuotation);
	}

	public void selectNewLineItemOption(String option_3) {
		Select sel = new Select(driver.findElement(newLineItem));
		
		sel.selectByContainsVisibleText(option_3);
	}
	
	public String getSelectedLineItemOption() {
		return utils.getAttribute(newLineItem, "value");
	}
	
	
	public void enterPriceBoxValue(int num1) {
		utils.clear(quantityBox);
		utils.sendkeys(quantityBox, num1);
	}
	
	public String getPriceBoxValue() {
		return utils.getAttribute(priceBox, "value");
	}
	
	 public void enterQtyBoxValue(int num2) {
		 utils.clear(priceBox);
		 utils.sendkeys(priceBox, num2);
    }
	 
	 public String getQtyBoxValue() {
			return utils.getAttribute(quantityBox, "value");
	}
	 
	 
	 public String getSubTotalBoxValue() {
		 return utils.getAttribute(subTotalBox, "value");
	 }
	 
	 public void clickGenerateQuotationBtn() {
		 utils.click(generateQuotationBtn);
	 }
	 
	 public void clickQuotationCancelBtn() {
		 utils.click(newQuotationCancelBtn);
	 }
//-------------------------------------------------------------------
	 
	 public void clickAddNewCustomerContainer() {
		 utils.click(newCustomerDivision);
	 }
	 
	 public void selectAccTierDropdown(String option) {
		 Select sel = new Select(driver.findElement(accountTier));
		 sel.selectByContainsVisibleText(option);
	 }
	 
	 public String getSelectedAccTierDropdown() {
		 Select sel = new Select(driver.findElement(accountTier));
		 return sel.getFirstSelectedOption().getText();
	 }
	 
	 public boolean isSelectedAccTierDD_displayed() {
		 Select sel = new Select(driver.findElement(accountTier));
		
		 List<WebElement> options = sel.getOptions();
		 for(WebElement accountTierDD_options : options) {
			 if(accountTierDD_options.getText().trim().isEmpty()) {
				 return false;
			 }
		 }
		 return !options.isEmpty();
     }
	 
	 public void clickCancelBtn_addNewCustomer() {
		 utils.click(newCustomerCancelBtn);
	 }
	
	 
	 
	 public boolean isCustomerFormPageDisplayed() {
		 return utils.isDisplayed(addNewCustomerForm);
	 }
	 
	 public boolean isAccOrganizationNameDisplayed() {
		 return utils.isDisplayed(accountName);
	 }
	 
	 public boolean isIndustrySubtitleDisplayed() {
		 return utils.isDisplayed(industrySubtitle);
	 }
	 
	 public boolean isAnnualContractTextboxDisplayed() {
		 return utils.isDisplayed(annualContractValue);
	 }
	 
	 public boolean isPrimaryContactTextboxDisplayed() {
		 return utils.isDisplayed(primaryContactPerson);
	 }
	 
	 public boolean isPrimaryContactEmailTextboxDisplayed() {
		 return utils.isDisplayed(primaryContactEmail);
	 }
	 
	 public boolean isPhoneNumTextboxDisplayed() {
		 return utils.isDisplayed(directContactPhone);
	 }
	 
	 public boolean isInitialNotesTextboxDisplayed() {
		 return utils.isDisplayed(initialNotesAcc);
	 }
	 
	 public boolean isAddCustomerBtnDisplayed() {
		 return utils.isDisplayed(addCustomerBtn);
	 }
	 
	 public boolean isNewCustomerCancelBtnDisplayed() {
		 return utils.isDisplayed(newCustomerCancelBtn);
	 }
	 

	 public void selectAccHealthDropdown(String option) {
	   Select sel = new Select(driver.findElement(acc_HealthProjection));
	   sel.selectByContainsVisibleText(option);
	 }

	 
	 public String getSelectedHealthDD_Option() {
		 return utils.getAttribute(acc_HealthProjection, "value"); 
	 }
	 
	
	 public void enterAccOrganizationName(String name) {
		 utils.clear(accountName);
		 utils.sendKeys(accountName, name);
	 }
	 
	 public void enterIndustryText(String text) {
		 utils.clear(industrySubtitle);
		 utils.sendKeys(industrySubtitle, text);
	 }
	 
	 public void enterAnnualContractValue(String value) {
		 utils.clear(annualContractValue);
		 utils.sendKeys(annualContractValue, value);
	 }
	 public void enterPrimaryContactText(String contact) {
		 utils.clear(primaryContactPerson);
		 utils.sendKeys(primaryContactPerson, contact);
	 }
	 
	 public void enterPrimaryContactEmail(String email) {
		 utils.clear(primaryContactEmail);
		 utils.sendKeys(primaryContactEmail, email);
	 }
	 
	 public void enterPHnumber(int num) {
		 utils.clear(directContactPhone);
		 utils.sendkeys(directContactPhone, num);
	 }
	 
	 public void enterInitialNotesTextBox(String text) {
		 utils.clear(initialNotesAcc);
		 utils.sendKeys(initialNotesAcc, text);
	 }
	 
	 public void clickAddCustomerBtn() {
		 utils.click(addCustomerBtn);
	 }
	 
	 
	 
	 
	 public void clickNewCustomerContainer() {
		 utils.click(newCustomerDivision);
	 }
	 
	 public boolean isAddNewCustomerFormDisplayed() {
		 return utils.isDisplayed(addNewCustomerForm);
	 }
	
//-----------=====================----------=========---------=========---------=====-=-=-=-=-====--------==-----
	
	
	
	
	
	
	
	

	
	
	
	
	
}
