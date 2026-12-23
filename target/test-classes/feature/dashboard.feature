Feature: CRM Manager Dashboard page validation


Background:
Given user is logged into the CRM application 
When user navigates to the dashboard page

@dashboard
Scenario: verify dashboard page is displayed
Then CRM manager dashboard page should be displayed 

@dashboard
Scenario: verify search records functionality
When user enters the text in search records box
Then entered text should be displayed in search record box 

@dashboard
Scenario: verify week button functionality 
When user clicks on week button
Then week button should be clickable 

@dashboard
Scenario: verify month button functionality 
When user clicks on month button 
Then month button should be clickable 

@dashboard
Scenario: verify year button functionality 
When user clicks on year button
Then year button should be clickable 

@dashboard
Scenario: verify Add button functionality 
When user clicks on add icon 
Then Add New CRM Record page should be displayed

 


