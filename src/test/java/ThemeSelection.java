import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class ThemeSelection {
    AndroidDriver driver;

    // Constructor: driver initialize karta hai
    public ThemeSelection(AndroidDriver androidDriver) {
        this.driver = androidDriver;
    }

    // Method to open Themes screen and select a theme
    public void selectTheme() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            // Click on Theme button
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_theme")
            )).click();
            System.out.println("Theme screen opened…");
            Thread.sleep(500); // short pause

            // Select the first available theme
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("(//android.view.View[@resource-id=\"com.thecoder.fitnesstimer:id/progress_bar_total\"])[7]")
            )).click();
            System.out.println("Theme selected…");
            Thread.sleep(800);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
