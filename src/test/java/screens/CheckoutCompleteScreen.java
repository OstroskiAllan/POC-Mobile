package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompleteScreen {
    private AndroidDriver driver;

    private By botaoContinueShopping =
            By.id("com.saucelabs.mydemoapp.android:id/shoopingBt");

    public CheckoutCompleteScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    public void aguardarTelaFinal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(botaoContinueShopping));
    }

    public void continuarComprando() {
        driver.findElement(botaoContinueShopping).click();
    }
}
