import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class SplashToHomeTest {

    AndroidDriver driver; // driver will control to app UI elements

    // Constructor:  initialize the driver
    public SplashToHomeTest(AndroidDriver androidDriver) {
        this.driver = androidDriver;
    }
    // Tap the guide container repeatedly  until visible on screen ,parameters
    private void tapGuideContainerUntilGone(WebDriverWait wait, String containerPath) {
        while (true) {  // Infinite loop, run until break
            try {
                // Wait for guide container to visible ,then click
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.xpath(containerPath)
                )).click();

                Thread.sleep(200);

            } catch (Exception e) { // Agar element nahi milain (guide khatam ho jaye)
                System.out.println("Guide through finished .");
                break;  //exist loop
            }
        }
    }

    void startNow() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // Maximum 20 seconds wait for elements

        // Guide container xpath which show on screen
        String containerPath =
                "//android.widget.FrameLayout[@resource-id=\"com.thecoder.fitnesstimer:id/guideContainer\"]/android.widget.FrameLayout";

        try {
            // tap Guide screen until disappear
            tapGuideContainerUntilGone(wait, containerPath);
            // Workout start button click
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_start")
            )).click();
            System.out.println("Workout started…");
            Thread.sleep(200);

            // Workout pause button click (same button, toggle functionality)
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_start")
            )).click();
            System.out.println("Workout paused.");
            Thread.sleep(1000);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_start")
            )).click();
            System.out.println("Workout resumed.");
            Thread.sleep(1000);

            // Workout reset button click
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_reset")
            )).click();
            System.out.println("Workout reset.");
            Thread.sleep(1000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
