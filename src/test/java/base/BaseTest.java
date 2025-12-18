package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.time.Duration;


public class BaseTest {

    protected AndroidDriver driver;

    @BeforeEach
    void setUp() throws Exception {
        //DesiredCapabilities caps = new DesiredCapabilities();
        UiAutomator2Options caps = new UiAutomator2Options();

        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability(
                "app",
                "C:/DEV/Project/AutomacaoMobile-POC/apps/mda-2.2.0-25.apk");

        caps.setNoReset(false);
        caps.setFullReset(true);

        caps.setAppWaitActivity("*");
        caps.setAppWaitDuration(Duration.ofSeconds(30));

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                caps
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void tirarScreenshot(String nome) {
        try {
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String timestamp = String.valueOf(System.currentTimeMillis());
            File dest = new File("screenshots/" + nome  + "_" + timestamp +".png");
            dest.getParentFile().mkdirs();

            Files.copy(src.toPath(), dest.toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
