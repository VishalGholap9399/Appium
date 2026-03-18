import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.functions.ExpectedCondition;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.net.MalformedURLException;

public class Demo1 {
	
   public static AndroidDriver driver;
    public static void main(String[] args) throws MalformedURLException {
        // Set the Desired Capabilities
    	   System.out.println("start capabilities");
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "6c7190c7");
//        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "VishalDevice:5554"); // Device name or emulator name
        capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
       // capabilities.setCapability(MobileCapabilityType.APP, "/path/to/your/app.apk"); // Path to the APK file
        System.out.println("In capabilities");
        // Set appPackage and appActivity if needed
        capabilities.setCapability("appPackage", "com.android.settings");
        capabilities.setCapability("appActivity", "com.android.settings.Settings");
        System.out.println("end capabilities");
        // Initialize the driver with the Appium server URL and capabilities
         driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), capabilities);

        System.out.println("In Driver");
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        WebDriverWait wait = new WebDriverWait(driver, 10);
//        Click(By.xpath("//android.widget.TextView[@text='Network & internet']"));
//        Click(By.xpath("//android.widget.ImageButton[@content-desc=\"Navigate up\"]"));
//        Click(By.xpath("//android.widget.TextView[@text='Connected devices']"));
//        Click(By.xpath("//android.widget.ImageButton[@content-desc=\"Navigate up\"]"));
//        Click(By.xpath("//android.widget.TextView[@text='Apps']"));
//        Click(By.xpath("//android.widget.ImageButton[@content-desc=\"Navigate up\"]"));
       
        
        
        Click(By.xpath("//android.widget.TextView[@text='Connections']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Sounds and vibration']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Notifications']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Display']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Wallpaper']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Themes']"));
        try {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//android.widget.TextView[@text='Themes']")));
        }catch (Exception e) {
			e.printStackTrace();
		}
        AndroidBackButton();
        swipeDown();
        System.out.println("Swipdown done");
        Click(By.xpath("//android.widget.TextView[@text='Privacy']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Location']"));
        AndroidBackButton();
        Click(By.xpath("//android.widget.TextView[@text='Accounts and backup']"));
        AndroidBackButton();
        
        //driver.quit();
    }
    public static void Click(By by) {
		driver.findElement(by).click();
	}
    public static void AndroidBackButton() {
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
	}
    public static void swipeDown() {
        Dimension dimension = driver.manage().window().getSize();
        int startX = dimension.width / 2;
        int startY = (int) (dimension.height * 0.8);
        int endX = dimension.width / 2;
        int endY = (int) (dimension.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Arrays.asList(swipe));
    }
    
    private void TabOnElement(WebElement ele) {
		
    	TouchAction<?> action = new TouchAction(driver);
    	action.tap(TapOptions.tapOptions().withElement(ElementOption.element(ele))).perform();

	}
    
}
