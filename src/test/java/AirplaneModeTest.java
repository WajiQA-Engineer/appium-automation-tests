import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class AirplaneModeTest {
    public AndroidDriver driver;
    @BeforeTest
    public void setUp() throws MalformedURLException {
        String appiumServerUrl = "http://127.0.0.1:4723";

        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "uiautomator2");
        dc.setCapability("appium:appPackage", "com.android.settings");
        dc.setCapability("appium:appActivity", ".settings");

        driver = new AndroidDriver(new URL(appiumServerUrl),dc);
    }
    @Test
    public void Test(){
       driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Network & internet\")")).click();
       driver.findElement(AppiumBy.id("android:id/switch_widget")).click();
       Assert.assertTrue(driver.findElements(AppiumBy.id("new UiSelector().resourceId(\"android:id/switch_widget\")")).getFirst().isDisplayed());
    }
    @AfterTest
    public void close(){
        driver.quit();
    }
}
