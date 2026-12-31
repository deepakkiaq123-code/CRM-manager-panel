Feature: CRM Manager Dashboard page validation

Background:
Given user is logged into the CRM application 
When user navigates to the dashboard page


Scenario: verify dashboard page is displayed
Then CRM manager dashboard page should be displayed 


Scenario: verify search records functionality
When user enters the text in search records box
Then entered text should be displayed in search record box 


Scenario: verify week button functionality 
When user clicks on week button
Then week button should be clickable 


Scenario: verify month button functionality 
When user clicks on month button 
Then month button should be clickable 


Scenario: verify year button functionality 
When user clicks on year button
Then year button should be clickable 


Scenario: verify Add button functionality 
When user clicks on add icon 
Then Add New CRM Record page should be displayed


#-------------------------------------------



Scenario Outline: verify filter record type textBox 
When user clicks plus icon 
Then Filter Record Type Textbox should be displayed     
When user enters "<searchText>" in filter Record Type textbox     
Then "<CRMName>" should be displayed 

Examples:
| searchText  | CRMName               |
| Lead        | New Lead              |
| Deal        | New Deal              |
| Quotation   | New Quotation         |
| Order       | New Order             |
| Customer    | New Customer Account  |
| Support     | Support Ticket        |

   

Scenario Outline: verify CRM Record category buttons
When user clicks plus icon button on dashboard 
Then Add New CRM popup should be displayed     
And "<category>" button should be displayed    
When user clicks "<category>" button   
Then "<category>" button should be displayed    

Examples:
| category         |
| All Records      |
| Sales & Pipeline |
| Accounts & Care  |


Scenario: verify New Lead Card 
When user clicks the plus icon    
Then Add New CRM Record should be displayed   
When user clicks Create Form under New Lead Card    
Then Add New Lead form should be displayed    



Scenario: verify New Lead textboxes 
When user clicks the plus icon on dashboard 
And user clicks Create Form under New Lead 
Then Lead Contact Name textbox should be displayed    
And contact number textbox shoulde be displayed
And company organization textbox shoulde be displayed
And Email address textbox should be displayed
And Estimated lead value textbox shoulde be displayed
And Requirements summary textbox shoulde be displayed
And internal sales notes textbox shoulde be displayed     
And Assigned representative dropdown should be displayed    
And Lead source channel dropdown should be displayed
And Add Lead buton should be displayed     
Then Cancel button should be displayed    


Scenario: verify input functionality of textboxes
When user clicks the plus icon on dashboard page        
And user enters "John" in lead Contact Name textbox 
And user enters "6369435292" in contact number textbox     
And user enters "kiaq technologies" in company organization textbox        
And user enters "abc@gmail.com" in Email address textbox         
And user enters "45000" in estimated lead value textbox   
And user enters "Looking for software services" in requirements summary textbox 
And user enters "customer has showed interest in the product" in internal sales notes
And user clicks Add Lead button 
Then all entered textbox values should be displayed correctly   


Scenario: verify Add New Lead dropdown functionality
When user clicks Asigned Representative dropdown   
Then Asigned Representative dropdown options should be displayed  
When user clicks Lead Source Channel dropdown   
Then Lead Source Channel dropdown options should be visible    


#-----------==================-------------------------------===============------------------------======--------------



Scenario: verify New Deal Create Form 
When user clicks the plus icon on dashboard and clicks New Deal Container    
Then New Deal Form should be displayed 


Scenario: verify all fields in New Deal Form      
Then Deal name textbox should be displayed     
And Deal value textbox should be displayed          
And Probability textbox should be displayed 
And Expected close date field should be displayed      
And Notes textbox should be displayed     
And Add Deal button should be displayed
And Cancel button should be displayed        


Scenario: verify dropdown 
When user clicks on customer entity dropdown 
Then customer entity dropdown options should be displayed 
When user clicks on stage dropdown    
Then stage dropdown options should be displayed    


Scenario: verify Deal Name TextBox 
When user enters "CRM application Project" in Deal Name 
Then Deal Name should contain "CRM application Project"


Scenario: verify Deal Value textbox   
When user enters "43000" in Deal Value textbox   
Then Deal Value should contain "43000" 


Scenario: verify Probability textbox   
When user enters "75" in probability textbox              
Then probability textbox should contain "75" 


Scenario: verify Notes textbox 
When user enters "Initial negotiation started" in Notes textbox     
Then notes textbox should contain "Initial negotiation started"


Scenario: verify Expected close date field 
When user clicks on Expected Close Date  
Then Date Picker should be displayed 


Scenario: verify Add New Deal button without mandatory fields  
When user clicks the Add New Deal button without entering mandatory fields  
Then Deal should not be created  
And appropriate validation message should be displayed  


Scenario: verify Cancel button 
When user clicks on Cancel button 
Then Add New Deal form should be closed 


Scenario: verify close button 
When user clicks on close button 
Then Add New Deal form should be closed 

@dashboard
Scenario: verify Add New button with mandatory fields entered  
When user enters all mandatory fields 

|Customer Entity      | Ravi                   |
|Deal Name            | Retail crm solutions   |
|Deal Value           | 50000                  |
|Stage                | Select                 |
|Probability          | 5                      |
|Expected close date  | 31-01-2027             |
|Notes                | Initial process starts |   

And user clicks Add Deal button
Then Deal should be created successfully 


#---------------========================------------------------========================---------------=============----------


Scenario: verify Create New Quotation Form is displayed 
When user clicks the plus icon on dashboard and clicks New Quotation container 
Then create new quotation form should be displayed 


Scenario: verify quotation form fields
When user clicks on create new quotation container
Then customer name entity dropdown should be displayed 
And quotation owner created by field should be displayed 
And initial status tier dropdown should be displayed 
And line item pricing breakdown section should be displayed 
And add item button should be displayed 
And generate quotation button should be displayed 
Then Cancel button in quotation form should be displayed 


Scenario: verify quotation owner / created by textbox 
When user clicks on create new quotation container    
And user enters "Jack" in textbox 
Then "Jack" should be displayed on textbox   


Scenario: verify customer dropdown functionality 
When user clicks on create new quotation container
And user selects a customer name from dropdown    
Then selected customer name should be displayed 


Scenario: verify initial status tier dropdown functionality 
When user clicks on create new quotation container
And user selects initial status tier dropdown 
Then selected status tier should be displayed 


Scenario: verify add item button functionality 
When user clicks on create new quotation container
And user clicks on add item button in create new quotation form   
Then new line item should be displayed 


Scenario: verify delete item functionality 
When user clicks on create new quotation container
And user clicks on add item button 
Then item should be added         
And user clicks on delete item button 
Then item should be removed   


Scenario: verify mandatory field validation
When user clicks on create new quotation container
And user clicks on generate quotation button
Then mandatory field validation messages should be displayed 


Scenario: verify quotation total calculation 
When user clicks on create new quotation container   
And user enters line item details 
Then subtotal should be calculated correctly 
And executive discount should be calculated correctly   


Scenario: verify Cancel button functionality 
When user clicks on create new quotation container
And user user clicks on cancel button 
Then create new quotation container must be closed 


Scenario: verify close icon functionality 
When user clicks on create new quotation container
And user clicks on close icon 
Then create new quotation container must be closed 


#---------------========================------------------------========================---------------=============----------




Scenario: verify add new customer form is displayed 
When user clicks clicks the plus icon on dashboard and clicks New Customer Account container     
Then Add new customer form is displayed    


Scenario: verify Add New Customer form fields 
When user clicks on Add New Customer container 
Then Account Organization name textbox should be displayed 
And Industry department subtitle textbox should be displayed
And Annual contract value textbox should be displayed    
And Primary contact person textbox should be displayed
And Primary contact Email textbox should be displayed     
And Direct contact phone number textbox should be displayed     
And Initial notes textbox should be displayed    
And Add Customer button should be displayed    
Then Cancel-button be displayed 
 

Scenario: verify Account Tier dropdown functionality 
When user clicks on Add New Customer container 
And user selects account tier dropdown    
Then selected account tier should be displayed   


Scenario: verify Account Health Projection dropdown functionality 
When user clicks on Add New Customer container 
And user selects account health projection dropdown
Then selected selected health projection option should be displayed    
 

Scenario: verify input functionality of textboxes 
When user clicks on Add New Customer container 
And user enters "9866555" in Account Organization name textbox and it should be displayed the same
And user enters "cloud security & devops" in Industry / Department Subtitle textbox and it should be displayed the same
And user enters "$75,000" in Annual contract value textbox and it should be displayed the same
And user enters "Mike" in Primary contact person textbox and it should be displayed the same  
And user enters "abc@gmail.com" in Primary contact Email textbox and it should be displayed the same     
And user enters "6365164738" in Direct contact phone number textbox and it should be displayed the same    
And user enters "Add details regarding sales" in Initial notes textbox and it should be displayed the same    
Then user clicks Add Customer button   


Scenario: verify add customer button 
When user clicks on Add New Customer container 
And user clicks Add Customer button without entering mandatary fields    
Then user should see mandatory field validation message    


Scenario: verify Cancel button    
When user clicks on Add New Customer container 
And user clicks Cancel button on Add New Customer formpage     
Then Add New Customer Container should be closed 


#---------------========================------------------------========================---------------=============----------




Scenario: verify Log Support Form is displayed 
When user clicks on Support Ticket container     
Then Log Support Form is displayed     


Scenario: verify Log Support Ticket form fields 
When user clicks on Support Ticket container and support ticket container is displayed   
And Company/Enterprise Account textbox should be displayed    
And Contact Email textbox should be displayed  
And contact phone textbox should be displayed    
And Detailed Incident Description textbox should be displayed   
And Internal Team Diagnostics/Next Steps textbox should be displayed 
And Send Automatic email acknowledgment checkbox should be displayed
And Executive Escalation Alert checkbox should be displayed    
And Submit & dispatch ticket button should be displayed    
Then user should see Cancel button     


Scenario: verify input functionality of textboxes    
When user clicks on Support Ticket container and support ticket container is displayed 
And user enters "Global Corp" in Company/Enterprise Account textbox and it should be displayed the same
And user enters "alex@gmail.com" in contact Email textbox and it should be displayed the same
And user enters "9345633254" in contact phone textbox and it should be displayed the same
And user enters "Detailed technical behaviour and steps to reproduce" in Detailed incident description textbox and it should be displayed the same
And user enters "contacted cloud engineering" in internal Team Diagnostics/Next Steps textbox and it should be displayed the same
Then user clicks submit and dispatch ticket button    


Scenario: verify Customer/Contact Name dropdown functionality 
When user clicks on Support Ticket container and support ticket container is displayed    
And user selects Customer/Contact Name dropdown 
Then selected name should be displayed 


Scenario: verify Issue Category dropdown functionality 
When user clicks on Support Ticket container and support ticket container is displayed    
And user selects Issue Category dropdown  
Then selected category should be displayed     


Scenario: verify Assigned Support Specialist dropdown  
When user clicks on Support Ticket container and support ticket container is displayed 
And user selects assigned support specialist dropdown 
Then selected name person should be displayed     


Scenario: verify checkboxes 
When user clicks on Support Ticket container and support ticket container is displayed 
And user clicks Send Automatic email acknowledgment checkbox 
Then Send Automatic email acknowledgment checkbox is selected 
When user clicks Executive Escalation Alert checkbox 
Then Executive Escalation Alert checkbox is selected    


Scenario: verify submit and dispatch ticket button  
When user clicks on Support Ticket container and support ticket container is displayed 
And user clicks submit and dispatch ticket button without entering mandatary fields  
Then user should see field validation message   


Scenario: verify Cancel button
When user clicks on Support Ticket container and support ticket container is displayed 
And user clicks the Cancel button on Log Support Ticlket formpage 
Then Log support ticket form should be closed    


#---------------========================------------------------========================---------------=============----------




















 
 


