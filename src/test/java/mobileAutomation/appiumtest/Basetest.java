package mobileAutomation.appiumtest;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import mobileAutomation.appium.ReadConfigFile;
import org.openqa.selenium.interactions.Sequence;
import mobileAutomation.appium.Timely_Reports_Struture;
import org.openqa.selenium.Dimension;

public class Basetest {

	ReadConfigFile readConfig = new ReadConfigFile();
	public static Logger logger;
	static LocalDate currentDate;
	public static LocalDate currentMin;
	public static LocalTime currentTime;

	String deviceplatform = readConfig.getDevicePlatform();
	String userNamelambda = readConfig.getUsernameLambda();
	String accessKeyLambda = readConfig.getAccessKeyLambda();
	String gridURL = "https://" + userNamelambda + ":" + accessKeyLambda + "@mobile-hub.lambdatest.com/wd/hub";

	String DestinationFileLogs = generateDestinationFilepathForLogs();
	String path;

	public static AppiumDriver<MobileElement> driver;;
	public WebDriverWait wait;

	@BeforeClass
	public void Configuration() {
		System.out.println("in before class");
		{

			DesiredCapabilities capabilities = new DesiredCapabilities();
			capabilities.setCapability("build", "AndroidDemo");
			capabilities.setCapability("name", "IPRU Edge");
			capabilities.setCapability("deviceName", "Galaxy S24 Ultra");
			capabilities.setCapability("platformName", deviceplatform);
			capabilities.setCapability("platformVersion", "14");
			capabilities.setCapability("isRealMobile", true);
			capabilities.setCapability("app", "lt://APP10160532321714044990911916");
			// capabilities.setCapability("deviceOrientation", "PORTRAIT");
			// capabilities.setCapability("console", true);
			// capabilities.setCapability("network", true);
			// capabilities.setCapability("visual", true);
			// capabilities.setCapability("devicelog", true);
			// System.out.println("android cap read");
//			--------------------------------For IOS-----------------------------------------------------
			DesiredCapabilities capabilities1 = new DesiredCapabilities();
			capabilities1.setCapability("build", "IOSDemo");
			capabilities1.setCapability("name", "IPRU Edge IOS");
			capabilities1.setCapability("deviceName", "iPhone 14");
			capabilities1.setCapability("platformVersion", "16");
			capabilities1.setCapability("platformName", deviceplatform);
			capabilities1.setCapability("isRealMobile", true);
			capabilities1.setCapability("app", "lt://APP10160411651737018821639625");
			capabilities1.setCapability("deviceOrientation", "PORTRAIT");
			capabilities1.setCapability("console", true);
			capabilities1.setCapability("network", false);
			capabilities1.setCapability("visual", true);
			capabilities1.setCapability("devicelog", true);
			// System.out.println("IOS cap read");
//			 Check if the platform is iOS or Android and initialize the driver accordingly
			if (capabilities1.getCapability("platformName").toString().equalsIgnoreCase("iOS")) {
				try {
					System.out.println("IOS");
					driver = new IOSDriver<>(new URL(gridURL), capabilities1);
				} catch (MalformedURLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("IOS Driver stated");
			} else {
				try {
					System.out.println("Android");
					driver = new AndroidDriver<>(new URL(gridURL), capabilities);
					System.out.println("hello1");
				} catch (MalformedURLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					System.out.println("hello");
				}
				System.out.println("Android Driver stated");

			}

			driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			wait = new WebDriverWait(driver, 10);
			System.out.println(DestinationFileLogs);
			String path = System.setProperty("log.file.path",
					System.getProperty("user.dir") + "/" + DestinationFileLogs);

			logger = LogManager.getLogger("appium");
			logger.info("Appium Started Successfully!");
			// System.out.println("Appium Started Successfully!");

		}
	}

	@AfterClass
	public void tearDown() {
		driver.quit();

	}

//	*********************************************************************************************************

	public void clickMe(By by) {
		// TODO Auto-generated method stub
		driver.findElement(by).click();
	}

	public void sendKeys(By by, String text) {
		// TODO Auto-generated method stub
		driver.findElement(by).sendKeys(text);
	}

	public boolean isElementVisible(By locator) {
		try {
			// Wait until the element is visible
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

			return element.isDisplayed(); // Return true if visible, false otherwise

		} catch (Exception e) {
			// If element is not found or not visible, return false
			System.out.println(e);
			return false;
		}
	}

	public String GetScreenShot(AppiumDriver<MobileElement> driver, String TeatcaseName) throws IOException {
		currentMin = LocalDate.MIN;
		currentTime = LocalTime.now();
		File SourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		createReportDirectories();
		currentMin = LocalDate.MIN;
		currentTime = LocalTime.now();
		generateDestinationFilePath(TeatcaseName);
		String DestinationFile = generateDestinationFilePath(TeatcaseName);
		FileUtils.copyFile(SourceFile, new File(DestinationFile));
		System.out.println("Screenshot saved to: " + DestinationFile);
		return DestinationFile;
	}

	public String takess64(AppiumDriver<MobileElement> driver, String teatcaseName) {
		// TODO Auto-generated method stub
		String base64ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
		return base64ss;

	}

	public static void createReportDirectories() {
		currentDate = LocalDate.now();
		currentTime = LocalTime.now();
		Timely_Reports_Struture.createReportDirectories(currentDate.getYear(), currentDate.getMonthValue(),
				currentDate.getDayOfMonth());
	}

	public static String generateDestinationFilePath(String TeatcaseName) {
		createReportDirectories();
		String DestinationFileReport = "Reports/" + currentDate.getYear() + "/"
				+ String.format("%02d", currentDate.getMonthValue()) + "/"
				+ String.format("%02d", currentDate.getDayOfMonth());
		String DestinationFile = DestinationFileReport + "/" + TeatcaseName + currentTime.getMinute()
				+ currentTime.getSecond() + ".png";
//		System.out.println(DestinationFile);
		return DestinationFile;
	}

	public static String generateDestinationFilepathForLogs() {
		createReportDirectories();
		String DestinationFileReport = "Logs/" + LocalDate.now().getYear() + "/"
				+ String.format("%02d", LocalDate.now().getMonthValue()) + "/"
				+ String.format("%02d", LocalDate.now().getDayOfMonth());

		String DestinationFile = DestinationFileReport + "/" + currentTime.getMinute() + "_" + currentTime.getSecond()
				+ "_appium.log";
		return DestinationFile;
	}

	// ****************************************** Android Actions
	// ************************************************

	public static void swipeDown(AppiumDriver<MobileElement> driver) {
		Dimension dimension = driver.manage().window().getSize();
		int startX = dimension.width / 2;
		int startY = (int) (dimension.height * 0.8);
		int endX = dimension.width / 2;
		int endY = (int) (dimension.height * 0.2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1)
				.addAction(
						finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY))
				.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
				.addAction(
						finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY))
				.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(swipe));
	}

	public static void swipeRight() {
		Dimension dimension = driver.manage().window().getSize();
		int startX = (int) (dimension.width * 0.1);
		int endX = (int) (dimension.width * 0.9);
		int y = dimension.height / 2;

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1)
				.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, y))
				.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
				.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endX, y))
				.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(swipe));
	}

	public static void swipeLeft() {
		Dimension dimension = driver.manage().window().getSize();
		int startX = (int) (dimension.width * 0.9);
		int endX = (int) (dimension.width * 0.1);
		int y = dimension.height / 2;

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1)
				.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, y))
				.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
				.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endX, y))
				.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(swipe));
	}

	public static void swipeUp() {
		Dimension dimension = driver.manage().window().getSize();
		int startX = dimension.width / 2;
		int startY = (int) (dimension.height * 0.8);
		int endY = (int) (dimension.height * 0.2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1)
				.addAction(
						finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY))
				.addAction(finger.createPointerDown(0))
				.addAction(
						finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY))
				.addAction(finger.createPointerUp(0));

		driver.perform(Arrays.asList(swipe));
	}

	public void tapElement(AppiumDriver<MobileElement> driver, By locator) {
		WebElement element = driver.findElement(locator);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1)
				.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(),
						element.getLocation().getX(), element.getLocation().getY()))
				.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
				.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(tap));
	}
public static void tapAction(AppiumDriver<MobileElement> driver,WebElement ele) {
		
		int x=ele.getRect().getX()+(ele.getRect().getWidth()/2);
		int y = ele.getRect().getY()+(ele.getRect().getHeight()/2);
		
		PointerInput finger=new PointerInput(PointerInput.Kind.TOUCH,"finger");
		org.openqa.selenium.interactions.Sequence tap = new org.openqa.selenium.interactions.Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ofMillis(10), PointerInput.Origin.viewport(), x, y));
		tap.addAction(finger.createPointerDown(0));
		tap.addAction(finger.createPointerUp(0));
		
		driver.perform(Collections.singletonList(tap));
	}

}
