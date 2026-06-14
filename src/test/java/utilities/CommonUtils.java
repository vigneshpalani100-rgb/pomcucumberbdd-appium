package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;


public class CommonUtils {

	public static AppiumDriver driver;
	private static URL serverUrl;

	private static UiAutomator2Options options;
	private static String APPIUM_PORT;
	private static int IMPLICIT_WAIT_TIME;
	private static int EXPLICIT_WAIT_TIME;
	private static String BASE_PKG;
	private static String APP_ACTIVITY;
	private static String APP_PATH;
	private static String BROWSER_NAME;
	private static String PLATFORM_NAME;
	private static String PLATFORM_VERSION;
	private static String DEVICE_NAME;
	private static String UDID;
	private static String BUNDLE_ID;
	private static String APP;
	private static boolean NO_RESET;

	private static Properties prop = new Properties();
	private static FileInputStream fis;

	public static void loadAndriodConfProp(String loadPropertyFile) {

		try {
			fis = new FileInputStream(
					System.getProperty("user.dir") + "/src/test/resources/properties/" + loadPropertyFile);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}

		IMPLICIT_WAIT_TIME = Integer.parseInt(prop.getProperty("implicit.wait"));
		EXPLICIT_WAIT_TIME = Integer.parseInt(prop.getProperty("explicit.wait"));
		BASE_PKG = prop.getProperty("base.pgk");
		APP_ACTIVITY = prop.getProperty("application.activity");
		APP_PATH = prop.getProperty("application.path");
		BROWSER_NAME = prop.getProperty("base.pgk");
		PLATFORM_NAME = prop.getProperty("platform.name");
		PLATFORM_VERSION = prop.getProperty("platform.version");
		DEVICE_NAME = prop.getProperty("device.name");
		APPIUM_PORT = prop.getProperty("appium.server.port");
		NO_RESET = Boolean.parseBoolean(prop.getProperty("noreset"));
	}

//setting android cap
	public static void setAndroidCapabilities() {
		 options=new UiAutomator2Options()
				.setUdid("emulator-5554")
                .setPlatformVersion(PLATFORM_VERSION)
                .setAppPackage(BASE_PKG)
                .setAppActivity(APP_ACTIVITY)
                .setDeviceName(DEVICE_NAME)
                .setNoReset(NO_RESET)
                .setAutomationName("UiAutomator2");
		 options.setPlatformName(PLATFORM_NAME);
		 
		 if (APP_PATH != null && !APP_PATH.equals("null")) {
		        options.setApp(APP_PATH);
		    }
	}

	public static void loadIOSConfProp(String loadPropertyFile) {
// TODO Auto-generated method stub

	}

	public static void setIOSCapabilities() {

	}

	public static AppiumDriver getAndroidDriver() {

		try {
			serverUrl = new URL("http://localhost:" + APPIUM_PORT);
		} catch (MalformedURLException e) {
// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver = new AndroidDriver(serverUrl, options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_TIME));
		return driver;

	}

	public static AppiumDriver getIOSDriver() {

		return driver;

	}

}
