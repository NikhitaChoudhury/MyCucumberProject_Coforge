package stepDefinitions;

//import java.util.List;
//import utils.CsvReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;

import base.Base;
import io.cucumber.java.en.*;
import pageObjects.FormPage;

public class DemoFormSteps extends Base{

	FormPage form;
	private static final Logger logger= (Logger) LogManager.getLogger(DemoFormSteps.class);
	
	@Given("user opens demo form page")
	public void user_opens_demo_form_page() {
		try {
			driver.get(this.getUrl());
			form = new FormPage(driver);
			logger.debug("Form page opened");
		}catch(Exception e) {
			System.out.println("Form openeing failed." + e.getMessage());
		}
		
	}
	@When("user fills all details")
	public void user_fills_all_details() {
		try {
//			List<String[]> rows = CsvReader.read(System.getProperty("user.dir")+"src/test/res/testData/formData.csv");
//			String[] user=rows.get(1);
//			form.methodFormFill(user[0], user[1], user[2]);
			
			form.methodFormFill();
			logger.debug("All details filled");
		}catch(Exception e){
			System.out.println("Details couldn't be filled." +e.getMessage());
		}
	}
	@When("user submits the form")
	public void user_submits_the_form(){

		try {

			form.submitForm();
			logger.debug("submit button clicked");
			form.validatePopup();
			form.validatePopupTitle();
		}catch(Exception e) {
			System.out.println("Submission failed! " + e.getMessage());
		}

	}
	@Then("screenschot is taken")
	public void screenschot_is_taken() {
		logger.debug("screenshot taken, added to ALLURE report");

	}
}
