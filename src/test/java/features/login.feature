@login
Feature: Testing Login Functionality

	Scenario: Testing positive test cases
		Given user is on the home screen
		And account is already created
		When correct usrname is enetered
		And correct password is enetered
		Then user is succesfully logged in
		
		