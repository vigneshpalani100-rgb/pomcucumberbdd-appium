package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class HomeScreen extends BaseScreen{

	
	
	
	public HomeScreen(AppiumDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}



	public void gotoVillas() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(ExpectedConditions.presenceOfElementLocated(
		        AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.gms:id/cancel\")")))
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
	}
	
	
	
	public void gotoHotels() {
		
		
	}
	
	
	public void gotoFlights() {
		
		
		
	}
	
	
}
