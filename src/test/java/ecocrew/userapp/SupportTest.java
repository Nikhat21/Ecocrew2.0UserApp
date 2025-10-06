package ecocrew.userapp;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class SupportTest extends BaseTest {
	@Test
	public void supportForm() {
		
		WebElement fullName=driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.FullName\")"));
		fullName.sendKeys("Nikhat desai");
		
		
		WebElement emailAddress=driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.EmailAddress\")"));
		emailAddress.sendKeys("nikhat.mantiqh@gmail.com");
		
		
		WebElement phoneNumber=driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.PhoneNumber\")"));
		phoneNumber.sendKeys("8197125150");
		
		
		WebElement description=driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.Description\")"));
		description.sendKeys("Testing");
		

		driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='Submit']")).click();
		
		
		boolean isImageDisplayed = driver.findElement(
			    AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.PopupCard\")")
			).isDisplayed();

			System.out.println("Image displayed: " + isImageDisplayed);
			Assert.assertTrue(isImageDisplayed, "Image is not displayed!");
 
			
	    WebElement closePopup=driver.findElement(AppiumBy.androidUIAutomator(
			"new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.Support.CloseModalAfterSubmit\")"));
	    closePopup.click();
		
	}

}
