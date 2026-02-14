package hooks;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import base.Base;
import io.cucumber.java.*;
import io.qameta.allure.Allure;

public class ProjectHooks extends Base{

	@Before
	public void setUp() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@After
	public void tearDown(Scenario scenario) {
		 if (!scenario.isFailed()) {
	            byte[] screenshot =
	                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

	            Allure.addAttachment(
	                    "Screenshot",
	                    new ByteArrayInputStream(screenshot)
	            );
	        }
		driver.quit();
	}
}
