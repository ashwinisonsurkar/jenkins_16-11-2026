Feature: User Login Functionality
  As a registered user
  I want to log into the application
  So that I can access my account dashboard

  Background:    
    Given the application is running
    
    
@Homepage
Scenario:   Example of Homepage


    	#	Given the application is running and all process
    	    Then assert Home page
		    Then Click on logo to navigate to homepage
		    Then assert navigated to homepage
            Then click on back button		
		    Then assert navigated back to Automation page
		    Then Success message with scenario name                   

@HomepageWithSoftAssert

Scenario:   Example of Homepage with soft assert
    	#	Given the application is running and all process
    		Then soft assert Home page
		    Then Click on logo to navigate to homepage
		    Then soft assert navigated to homepage
            Then click on back button		
		    Then soft assert navigated back to Automation page
		    Then Success message with scenario name                   
			
@BlinkingHyperlink
Scenario:   Example of BlinkingHyperlink
    	#	Given the application is running and all process
			Then click on blynking link
		    Then assert navigated to page after blynk
            Then click on back button		
		    Then assert navigated back to Automation page		
			Then Success message with scenario name                   

			
@RadioButton
Scenario: Example of RadioButton
    	#Given the application is running and all process

		 Given Select option in radio button   
		 Then Success message with scenario name                   


@Dropdown
Scenario: Example of Dropdown

          Given Assert Dropdown
		  Given Select option in dropdown  
		  Then Success message with scenario name                   
		  
@Checkbox
Scenario: Example of Checkbox
          Given Assert Checkbox
		  Given Select option on checkbox 
		  Then Success message with scenario name                   
			
@InputBox
Scenario: Example of InputBox
          Given Enter text in input box  
          Then Assert TextBox 
		  Then Success message with scenario name                   
          
          
@SwitchToWindow
Scenario: Example of SwitchToWindow
      #    Given click on OpenWindow Button
          Then switch to new Window
          Then validate new window title
          Then close the new window
          Then switch to main window
          Then validate the title of main window
		  Then Success message with scenario name
		  
@SwitchToTab
Scenario: Example of SwitchToTab
          Given click on OpenTab Button
          Then switch to new tab
          Then validate new Tab title
          Then close the new Tab
          Then switch to main Tab
          Then validate the title of main Tab
		  Then Success message with scenario name                   

@SwitchToAlert
Scenario: Example of SwitchToAlert
          Given Enter text in input box
		  Given click on AlertButton
		  Then Accept alert by clicking on OK Button		  
		  Given click on ConfirmButton without entering text on textField
		  Then Success message with scenario name                   

@WebTable
Scenario: Example of WebTable
		  Given Display 3rd row data from table  
	   	  Then Success message with scenario name                   

@ElementDisplayedExample
Scenario: Example of ElementDisplayedExample
		  Given click on Show Button
		  Given click on Hide Button
		  Then Success message with scenario name                   

@WebTableExample
Scenario: Example of WebTableExample
		  Given Scroll till end of the table 
		  Given Display last record from table 
		  Then Success message with scenario name                   


@WebTableFixedHeader
Scenario: Example of  WebTableFixedHeader
		  Given click on WebTableFixedHeader  
		  Then Success message with scenario name                   

@MouseHoverExample
Scenario: Example of MouseHoverExample
		  Given Scroll the webpage
		  Given MouseHover on MouseHover Button   
		  Then Display text after MouseHover
		  Then Success message with scenario name                   


@IFrameExample
Scenario: Example of IFrameExample
		  Given Scroll till end of the table 
		  Given click on LearnMore 
		  Then Success message with scenario name                   

@BrokenLinkExampleFooter
Scenario: Example of BrokenLinkExampleFooter
		  Given Show entire text in footer section
		  Then find and display broken link in entire site   
		  Then Success message with scenario name                   

			