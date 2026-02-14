Feature: DemoQA Form Automation

Scenario: Successful form submission
	Given user opens demo form page
	When user fills all details
	And user submits the form
	Then screenschot is taken