package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;
import io.appium.java_client.android.AndroidDriver;
import utilities.ScrollUtil;

public class VillasScreen extends BaseScreen {

	



	public VillasScreen(AppiumDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public void searchProperty(String area) {

		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait2.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"hourly_landing_searched_text\")")))
		    .click();
		
		try {
		    if (((AndroidDriver) driver).isKeyboardShown()) {
		        ((HidesKeyboard) driver).hideKeyboard();
		    }
		} catch (Exception e) {
		    System.out.println("Keyboard already hidden");
		}finally {
		
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(30));

		/*List<WebElement> searchtext=wait3.until(ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"edtSearch\")")));
		((WebElement) searchtext).sendKeys(area);
		
		driver.findElements(By.id("com.goibibo/locationTitle")).get(0).click();*/
		
		WebElement searchbox = wait3.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"" + area + "\")")));
		searchbox.click();
		}
	}


	public void selectCheckinAndCheckoutDates() throws InterruptedException {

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
		
	}


	public void clickViewStays() {
		WebDriverWait property1 = new WebDriverWait(driver, Duration.ofSeconds(30));

		property1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"seeOtherProperties\"]"))).click();
	
		WebDriverWait skip = new WebDriverWait(driver, Duration.ofSeconds(30));

		skip.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.androidUIAutomator("new UiSelector().text(\"SKIP\")")))
		    .click();

	}

	public void scrollToHotelApartment(String apartmentName) {

		try {
			ScrollUtil.scrollToTextByAndroidUIAutomator("apartments", driver).click();
			}catch (Exception e) {
			    System.out.println("No hotel found");
			}finally {
				for (WebElement e : driver.findElements(
				        By.className("android.widget.TextView"))) {

				    String txt = e.getText();

				    if (!txt.isEmpty()) {
				        System.out.println(txt);
				    }
				}
				}
				
					}

	public void gotoRecentSearches() {

	}

}
