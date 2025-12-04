import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WorkoutSetting {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Constructor
    public WorkoutSetting(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // 1️⃣ Open Workout Settings Page
    public void openWorkoutSettings() {
        try {
            WebElement workoutBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_edit")));
            workoutBtn.click();
            System.out.println("Workout Setting page opened.");
        } catch (Exception e) {
            System.out.println("Error opening Workout Setting page: " + e.getMessage());
        }
    }

    // 2️⃣ Open Workout Time Popup
    public void openWorkoutTimePopup() {
        try {
            WebElement workTimeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_workTime")));
            workTimeBtn.click();
            System.out.println("Workout Time popup opened.");
        } catch (Exception e) {
            System.out.println("Error opening workout time popup: " + e.getMessage());
        }
    }

    // 3️⃣ Scroll or Click to Select Time
    public void setWorkoutTime(String minutes, String seconds) {
        try {
            // Minute wheel
            WebElement minutesWheel = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='" + minutes + "']")));
            minutesWheel.click();
            System.out.println("Minute selected: " + minutes);

            // Second wheel
            WebElement secondsWheel = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[@text='" + seconds + "']")));
            secondsWheel.click();
            System.out.println("Second selected: " + seconds);

        } catch (Exception e) {
            System.out.println("Error setting workout time: " + e.getMessage());
        }
    }

    // 4️⃣ Confirm by clicking Set button
    public void confirmWorkoutTime() {
        try {
            WebElement setBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/btn_set")));
            setBtn.click();
            System.out.println("Workout time confirmed by clicking Set button.");

            // Optional: Wait for time to display
            WebElement timeDisplay = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.id("com.thecoder.fitnesstimer:id/tv_work_time")));
            System.out.println("Time displayed on screen: " + timeDisplay.getText());

        } catch (Exception e) {
            System.out.println("Error confirming workout time: " + e.getMessage());
        }
    }
}
