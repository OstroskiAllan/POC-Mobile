package screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductListScreen {
    private AndroidDriver driver;

    public ProductListScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    private By primeiroProduto =
            MobileBy.AndroidUIAutomator(
                    "new UiSelector()" +
                            ".resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\")" +
                            ".instance(0)"
            );

    public void abrirPrimeiroProduto() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(primeiroProduto)).click();
    }
}
