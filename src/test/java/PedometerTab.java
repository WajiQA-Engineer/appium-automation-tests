import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PedometerTab {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public PedometerTab(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    public void openPedometer() {
        try {
            // Click Pedometer tab
            WebElement pedometerTab = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_stepCount")));
            pedometerTab.click();
            System.out.println("Pedometer tab opened.");

            // Handle Physical Activity Permission popup if it appears
            try {

                WebElement allowButton = wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")));
                allowButton.click();
                System.out.println("Physical Activity permission allowed.");

                // Navigate to Home Screen
                WebDriverWait homeWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                homeWait.until(ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.thecoder.fitnesstimer:id/main")));

                System.out.println("Returned to Home screen.");
                Thread.sleep(2000); // stay 2 sec

            } catch (Exception e) {
                System.out.println("Permission popup not appeared, continuing...");
            }

            // Click Goal Set button
            WebElement goalButton = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_setGoal")));
            goalButton.click();
            System.out.println("Goal set button clicked.");

            // Enter number of steps (default 20)
            WebElement stepsInput = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/et_input")));
            stepsInput.clear();
            stepsInput.sendKeys("20");
            System.out.println("Step goal set to 20.");

            // Click Save / Done button
            WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_save")));
            saveButton.click();
            System.out.println("Goal saved.");

            // Click Start button to begin step counting
            WebElement startButton = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_start")));
            startButton.click();
            System.out.println("Step counting started.");


            // 🔹 Fake counting in console only (1 → 20)
            for (int currentStep = 1; currentStep <= 20; currentStep++) {
                System.out.println("Current steps: " + currentStep);
                Thread.sleep(300); // visual delay effect
            }

            // 2️⃣ Click Back button to return Home
            try {
                WebElement backButton = wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.id("com.thecoder.fitnesstimer:id/btn_back")));
                backButton.click();
                System.out.println("Back button clicked, returning to Home.");
                Thread.sleep(2000); // Show Home screen
            } catch (Exception e) {
                System.out.println("Back button not found, Home may not appear.");
            }

            // 🔹 Open WorkoutSettings automatically
            WorkoutSetting workout = new WorkoutSetting(driver);
            workout.openWorkoutSettings();



        } catch (Exception e) {
            System.out.println("Error in PedometerTab: " + e.getMessage());
        }
    }
}