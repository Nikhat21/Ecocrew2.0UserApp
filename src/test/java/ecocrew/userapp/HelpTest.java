package ecocrew.userapp;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class HelpTest extends BaseTest{
	@Test
	public void helpUser() throws InterruptedException {
		
		System.out.println("✅ App launched successfully!");

	    String currentActivity = driver.currentActivity();
	    System.out.println("Current Activity: " + currentActivity);
	   
	    Thread.sleep(3000);
		driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='ecocrew.walk1']")).click();

	    driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='ecocrew.walk2']")).click();
	  
        driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='ecocrew.walk3']")).click();

	    driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc='ecocrew.walk4']")).click();
		
		driver.findElement(AppiumBy.className("android.widget.EditText")).sendKeys("8197125150");
		
		driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@content-desc='Continue']")).click();
		driver.hideKeyboard();

		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  WebElement helpLink = wait.until(ExpectedConditions.elementToBeClickable(
		   AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.VerifyOtp.Help\")")));
		  helpLink.click();

		  WebElement helpHeading=driver.findElement(AppiumBy.androidUIAutomator(
			    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.Heading\")"));
		  String helpHeadingText=helpHeading.getText();
		  System.out.println("Help Heading:"+helpHeadingText);
	      Assert.assertEquals(helpHeadingText.trim(), "I'm unable to login to the app");
	      
	      
		  WebElement helpStep1=driver.findElement(AppiumBy.androidUIAutomator(
				    "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.1\")"));
			  String helpStepText1=helpStep1.getText();
			  System.out.println("Help steps:"+helpStepText1);
		      Assert.assertEquals(helpStepText1.trim(), "Check your internet connection");
		      
		  WebElement helpStep2=driver.findElement(AppiumBy.androidUIAutomator(
		  "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.2\")"));
		  String helpStepText2=helpStep2.getText();
		  System.out.println("Help steps:"+helpStepText2);
		 Assert.assertEquals(helpStepText2.trim(), "Verify your phone number");
			        
		   WebElement helpStep3=driver.findElement(AppiumBy.androidUIAutomator(
		   "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.3\")"));
			String helpStepText3=helpStep3.getText();
		    System.out.println("Help steps:"+helpStepText3);
		    Assert.assertEquals(helpStepText3.trim(), "Wait for the OTP");
		      
			 WebElement helpStep4=driver.findElement(AppiumBy.androidUIAutomator(
			 "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.4\")"));
		     String helpStepText4=helpStep4.getText();
		     System.out.println("Help steps:"+helpStepText4);
			 Assert.assertEquals(helpStepText4.trim(), "Allow SMS permissions");
  
			 WebElement helpStep5=driver.findElement(AppiumBy.androidUIAutomator(
			 "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.5\")"));
		     String helpStepText5=helpStep5.getText();
		     System.out.println("Help steps:"+helpStepText5);
			 Assert.assertEquals(helpStepText5.trim(), "Restart the app");
			 
			 WebElement helpStep6=driver.findElement(AppiumBy.androidUIAutomator(
			 "new UiSelector().resourceId(\"com.ecocrew.app.sit.MainActivity.help.StepTitle.6\")"));
		     String helpStepText6=helpStep6.getText();
		     System.out.println("Help steps:"+helpStepText6);
			 Assert.assertEquals(helpStepText6.trim(), "Still not able to log in?");


	
	}
	
}
