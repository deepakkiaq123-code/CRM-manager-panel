Feature: Login functionality 


@login
Scenario Outline: verify login with different credentials
Given User launches the application 
When User enters username "<Email>"
And User enters password "<password>"
And User clicks on login button
Then User should see "<result>"


Examples:
|Email                     | password     | result        |
|ajithprabhakiaq@gmail.com | Mapa@123     |Dashboard      |
|ajithprabhakiaq@gmail.com | abc321       |Error message  |     
|abc@gmail.com             | Mapa@123     |Error message  |
|abc@gmail.com             | bhd437       |Error message  |
|                          | Mapa@123     |Error message  |
|ajithprabhakiaq@gmail.com |              |Error message  |
|                          |              |Error message  |
|!@$%^^&*(*(+))&           | Mapa@123     |Error message  |
|ajithprabhakiaq@gmail.com | !@$%^&*()_+  |Error message  |



















