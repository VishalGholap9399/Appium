package mobileAutomation.appiumtest;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;

public class Demo extends Basetest {

	@Test
	private void pu() {
		// TODO Auto-generated method stub
		System.out.println("su");
		TouchAction<?> action = new TouchAction(driver);
		
		action.tap(TapOptions.tapOptions()
				.withElement(ElementOption.element(
						driver.findElement(By.xpath("//*[@name=\"Next\" and @type=\"XCUIElementTypeButton\"]")))))
				.perform();
		
		
		action.press(PointOption.point(100, 200)).moveTo(PointOption.point(200, 300)).release().perform();
	}

}
