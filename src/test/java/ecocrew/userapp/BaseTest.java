package ecocrew.userapp;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {
	public AndroidDriver driver;
	
	@BeforeClass
	  public void ConfigureAppium() throws MalformedURLException, URISyntaxException {
//			AppiumDriverLocalService service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\HP-PC\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib"))
//			.withIPAddress("127.0.0.1").usingPort(4723).build();
//	service.start();

   UiAutomator2Options options = new UiAutomator2Options();
   options.setDeviceName("Ecocrewemulator"); // Replace with your emulator/device name
  
  //options.setApp("D:\\ecocrew2.0workspace\\ecocrewUserAPP\\src\\test\\java\\resources\\ApiDemos-debug.apk");
  options.setApp(""); // Path to your APK


   driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
		  }
	  
	  @AfterClass
	  public void tearDown() {
		    driver.quit();	
		    //service.stop();    

		  
	  }
}

