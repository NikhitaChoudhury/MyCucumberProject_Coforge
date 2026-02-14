package pageObjects;

import org.openqa.selenium.*;
import org.testng.Assert;
import exceptions.FormSubmissionException;

public class FormPage {

	WebDriver driver;
	public FormPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By firstName= By.id("firstName");
	By lastName= By.id("lastName");
	By email= By.id("userEmail");
	
	By gender = By.xpath("//label[text() = 'Female']") ;
	By mobile = By.id("userNumber");

	By hobby1= By.xpath("//*[text()='Reading']");
	By hobby2= By.xpath("//*[text()='Music']");
	
	By submitButton = By.id("submit");
	
	By popUp= By.className("modal-body");
	
	
//	public void methodFormFill(String fn, String ln, String mail) throws InterruptedException {
//	driver.findElement(firstName).sendKeys(fn);
//	driver.findElement(lastName).sendKeys(ln);
//	driver.findElement(email).sendKeys(mail);
				
	public void methodFormFill() throws InterruptedException {
		driver.findElement(firstName).sendKeys("Vedant");
		driver.findElement(lastName).sendKeys("Choudhury");
		driver.findElement(email).sendKeys("Vedant.Choudhury@Coforge.com");

		Thread.sleep(2000);
		
		driver.findElement(gender).click();
		driver.findElement(mobile).sendKeys("8700070721");
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(2000);
		driver.findElement(hobby1).click();
		driver.findElement(hobby2).click();
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,300)");

	}
	
	public void submitForm() throws InterruptedException {
		driver.findElement(submitButton).click();
		Thread.sleep(2000);
	}
	
	public void validatePopup() {
		try {
			WebElement popupElement= driver.findElement(popUp);
			
			if (!popupElement.isDisplayed()) {
				throw new FormSubmissionException("pop up not displayed");
			}
		}catch(Exception e) {
			throw new FormSubmissionException("popup validation failed!!!", e);
		}
	}
	
	public void validatePopupTitle() {
		String actualTitle= driver.findElement(By.id("example-modal-sizes-title-lg")).getText();
		
		String expectedTitle= "Thanks for submitting the form";
		
		Assert.assertEquals(actualTitle, expectedTitle, "popup title doesn't match");
								
	}
}
