package appiumTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy.ByAndroidUIAutomator;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Test {
public static void main(String[] args) throws MalformedURLException {
	UiAutomator2Options options = new UiAutomator2Options();
	options.setPlatformName("Android");
	options.setAutomationName("UiAutomator2");
	options.setApp("C:\\Users\\Hp\\Downloads\\org-simple-clinic-staging-9139-68193701-10c706082a0c7d23ccde3ec6a2c73160.apk");
	options.setAutoGrantPermissions(true);
	options.setNewCommandTimeout(Duration.ofMinutes(10));
//	options.setAppPackage("org.simple.clinic.staging");
//	options.setAppActivity("org.simple.clinic.setup.SetupActivity");
	options.setNoReset(true);
	
//	options.setNoReset(true);
	
	AndroidDriver driver=new AndroidDriver(new URL("http://127.0.0.1:4723/"),options);
//	driver.findElement(By.id("org.simple.clinic.staging:id/nextButton")).click();
//	System.out.println(driver.findElement(By.id("org.simple.clinic.staging:id/introTwoTextView")).getText());
//	driver.findElement(By.className("android.widget.Button")).click();
//	driver.findElement(By.xpath("//android.widget.TextView[@text=\"AGREE AND CONTINUE\"]")).click();
//	driver.findElement(ByAndroidUIAutomator.androidUIAutomator("new UiSelector().text(\"India\")")).click();
	
	 Dimension size = driver.manage().window().getSize();
     int startX = size.width / 2;
     int startY = size.height * 4 / 5;
     int endX = size.width / 2;
     int endY = size.height / 5;

     PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
     Sequence swipe = new Sequence(finger, 1);
     swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY));
     swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
     swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY));
     swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
     driver.perform(Arrays.asList(swipe));
//     
//     driver.activateApp("com.flipkart.android");
//     
//     driver.terminateApp("com.flipkart.android");
//     
//     driver.quit();
	
}
}
