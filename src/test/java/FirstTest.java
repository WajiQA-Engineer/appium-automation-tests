import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class FirstTest {

    public AndroidDriver driver;

    @BeforeTest
    public void setUp() throws MalformedURLException {

        String appiumServerUrl = "http://127.0.0.1:4723";

        String byZoneApk = "ByZone.apk";

        DesiredCapabilities dc = new DesiredCapabilities();

        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "uiautomator2");
        dc.setCapability("appium:app", System.getProperty("user.dir") + "\\apps\\" + byZoneApk);

        // ✅ SAB KO appium: PREFIX KE SATH SET KIYA GAYA HAI — ERROR FIXED
        dc.setCapability("appium:adbExecTimeout", 120000);
        dc.setCapability("appium:uiautomator2ServerLaunchTimeout", 120000);
        dc.setCapability("appium:newCommandTimeout", 3600);
        dc.setCapability("appium:ensureWebviewsHavePages", true);
        dc.setCapability("appium:nativeWebScreenshot", true);
        dc.setCapability("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(new URL(appiumServerUrl), dc);
    }

    @Test
    public void Test() {

        SplashToHomeTest splashToHomeTest = new SplashToHomeTest(driver);
        ThemeSelection themeSelection = new ThemeSelection(driver);
        WatchAdApply watchAdApply = new WatchAdApply(driver);
        PedometerTab pedometerTab = new PedometerTab(driver);
        WorkoutSetting workout = new WorkoutSetting(driver);

        splashToHomeTest.startNow();
        themeSelection.selectTheme();
        watchAdApply.WatchAdApply();
        pedometerTab.openPedometer();

        workout.openWorkoutSettings();
        workout.openWorkoutTimePopup();
        workout.setWorkoutTime("00", "03");

        workout.openWorkoutSettings();
        workout.openWorkoutTimePopup();
    }

    @AfterTest
    public void close() {
        driver.quit();
    }
}
