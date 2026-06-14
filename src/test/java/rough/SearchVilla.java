package rough;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utilities.ScrollUtil;

public class SearchVilla {

	public static AndroidDriver driver;
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		// TODO Auto-generated method stub

		

		UiAutomator2Options options=new UiAutomator2Options()
				.setUdid("emulator-5554")
                .setPlatformName("Android")
                .setAppPackage("com.goibibo")
                .setAppActivity("com.goibibo.common.HomeActivity")
                .setDeviceName("Android")
                .setNoReset(false)
                .setAutomationName("UiAutomator2");
		URI uri=URI.create("http://127.0.0.1:4723");
		driver=new AndroidDriver(uri.toURL(),options);
		
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(ExpectedConditions.presenceOfElementLocated(
		        AppiumBy.accessibilityId("Cancel")))
		    .click();
		
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"SKIP\")")).click();
		
		WebDriverWait close = new WebDriverWait(driver, Duration.ofSeconds(30));

		close.until(ExpectedConditions.presenceOfElementLocated(
		        AppiumBy.accessibilityId("Close Button"))).click();
		
		
		WebDriverWait select = new WebDriverWait(driver, Duration.ofSeconds(30));

		select.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.goibibo:id/icon\").instance(4)"))).click();
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait1.until(ExpectedConditions.presenceOfElementLocated(
				By.id("com.goibibo:id/crossIcon")))
		    .click();
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait2.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"hourly_landing_searched_text\")")))
		    .click();
		
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(50));

		WebElement searchbox = wait3.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"Dubai\")")));
		searchbox.click();
		    		
		WebDriverWait checkin = new WebDriverWait(driver, Duration.ofSeconds(30));

		checkin.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(21)")))
		    .click();
		
		WebDriverWait date = new WebDriverWait(driver, Duration.ofSeconds(30));

		date.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"21\")")))
		    .click();
		
		driver.findElement(By.id("com.goibibo:id/btnCalendar")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(24)")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"1:00 PM\")")).click();
		driver.findElement(By.id("com.goibibo:id/doneText")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(6)")).click();
		
		/*WebDriverWait property = new WebDriverWait(driver, Duration.ofSeconds(30));

		property.until(ExpectedConditions.presenceOfElementLocated(
	             AppiumBy.androidUIAutomator(
	                     "new UiScrollable(new UiSelector().scrollable(true))"
	                             + ".scrollIntoView(new UiSelector().resourceId(\"seeOtherProperties\"))"))).click();*/
		
		WebDriverWait property1 = new WebDriverWait(driver, Duration.ofSeconds(30));

		property1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"seeOtherProperties\"]"))).click();
	
		WebDriverWait skip = new WebDriverWait(driver, Duration.ofSeconds(30));

		skip.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"SKIP\")")))
		    .click();
		
		/*WebDriverWait che = new WebDriverWait(driver, Duration.ofSeconds(30));

		che.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"Flexible Check-in/out\")")))
		    .click();
		
			driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().description(\"Close\")"))
	    .click();
	
			WebDriverWait view = new WebDriverWait(driver, Duration.ofSeconds(30));

			view.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@text=\"Flexible Check-in/out\"]"))).getText();
			
			WebDriverWait view1 = new WebDriverWait(driver, Duration.ofSeconds(30));

			view1.until(ExpectedConditions.presenceOfElementLocated(
			AppiumBy.androidUIAutomator("new UiSelector().text(\"View Properties\")"))).click();*/
			
			driver.findElement(By.xpath("//android.widget.TextView[@text=\"Park Regis Kris Kin Hotel Bur Dubai\"]")).click();				
		/*WebDriverWait hotel = new WebDriverWait(driver, Duration.ofSeconds(40));		
			
		WebElement hotelname = hotel.until(ExpectedConditions.presenceOfElementLocated(
				    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))"
			        + ".scrollIntoView("
			        + "new UiSelector().className(\"android.widget.TextView\")"
			        + ".text(\"Best Western Plus Pearl Creek\"))"
			    )
			));
		hotelname.click();
		
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
			        + ".scrollIntoView("
			        + "new UiSelector().className(\"android.widget.TextView\")"
			        + ".text(\"Best Western Plus Pearl Creek\"))"
			    )
			).click();*/
			
//			ScrollUtil.scrollToTextByAndroidUIAutomator("Best Western Plus Pearl Creek", driver).click();
	
	}


	}


