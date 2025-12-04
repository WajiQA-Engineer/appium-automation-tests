import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

    public class WatchAdApply {

        private AndroidDriver driver;
        private WebDriverWait wait;
        // Constructor
        public WatchAdApply(AndroidDriver driver) {
            this.driver = driver;
            // Wait 10 seconds max for element to appear
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(500));
        }

        // Method to perform Watch Ad and Apply action
        public void WatchAdApply() {
            try {
                // Wait for the "Watch Ad" button to be clickable
                WebElement watchAdButton = wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.id("com.thecoder.fitnesstimer:id/btnUnlock"))); // change to your app's id
                watchAdButton.click();
                System.out.println("Clicked Watch Ad button.");

                // Wait until the ad is finished: Check for cross button
                WebElement closeAdButton = wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.Button"))); // tumhara X button xpath
                closeAdButton.click();
                System.out.println("Clicked ad close (X) button.");

                // Wait until home screen appears (ad finished)
                WebElement homeScreen = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.thecoder.fitnesstimer:id/main")));
                System.out.println("Ad finished, Home screen loaded. Theme applied successfully.");

                Thread.sleep(5000);

            } catch (Exception e) {
                System.out.println("Error in WatchAdApply: " + e.getMessage());
            }
        }
    }



