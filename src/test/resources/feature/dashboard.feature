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


@dashboard 
Scenario: verify Add New CRM Record popup 
When user clicks plus icon on dashboard 
Then Add New CRM Record popup should be displayed 


@dashboard
Scenario: verify filter record type textBox 
When user clicks plus icon 
Then Filter Record Type Textbox should be displayed     
When user enters "Lead" in filter Record Type textbox     
Then matching CRM should be displayed 
   
@dashboard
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

@dashboard
Scenario: verify New Lead Card 
When user clicks the plus icon    
Then New Lead Card should be displayed   
When user clicks Create Form under New Lead Card    
Then Add New Lead form should be displayed    

@dashboard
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

@dashboard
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

@dashboard
Scenario: verify Add New Lead dropdown functionality
When user clicks Asigned Representative dropdown   
Then Asigned Representative dropdown options should be displayed  
When user clicks Lead Source Channel dropdown   
Then Lead Source Channel dropdown options should be visible    


#---------------------------------------------------------------



           
      

 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 


