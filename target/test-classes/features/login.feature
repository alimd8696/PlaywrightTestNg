

@test
Feature: Login Funtionality

@T1
Scenario: Login to the application
	Given login with creds
	
@T2
Scenario: Invalid
	Given Invalid creds login "Admin" and "Password"