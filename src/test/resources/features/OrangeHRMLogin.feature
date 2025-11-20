Feature: verify login functionality for OrangeHRM applictaion
	
   

  @TC001
  Scenario: User should be able to login when enter correct credential
  	Given fixture is loaded
    Given user navigate to login page
    When user enter credentials and login
   # When enter username in username field
   # And enter password in password field
   # And Click on Login button
   # Then Dashboard page should be displayed
    
#  @TC002
#	Scenario: verify if admin can add ESS user
#	Given user navigate to Admin page
# When user click on Add button
#	And user select UserRole
#	And user select EmployeeName from dropdown
#	And user selects status
#	And user enter username
#	And user enter password
#	And user enter confirmpassword
#	And click on Save button
#	Then new user should be displayed in Records Found table
	
