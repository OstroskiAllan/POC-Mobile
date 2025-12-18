package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutReviewScreen {
    private AndroidDriver driver;

    private By botaoConfirmar =
            By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    public CheckoutReviewScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    public void confirmarCompra() {
        driver.findElement(botaoConfirmar).click();
    }

    public void aguardarTelaFinal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.saucelabs.mydemoapp.android:id/shoppingBT")
        ));
    }
}