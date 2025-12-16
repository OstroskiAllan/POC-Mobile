package screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginScreen {

    private AndroidDriver driver;

    public LoginScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    private By campoUsername = AppiumBy.accessibilityId("Username input field");


    public boolean telaLoginVisivel() {
        return driver.findElement(campoUsername).isDisplayed();
    }
}
