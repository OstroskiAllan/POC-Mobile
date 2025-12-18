package screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailScreen {

    private AndroidDriver driver;

    public ProductDetailScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    private By botaoAddToCart =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    public void adicionarAoCarrinho() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(botaoAddToCart)).click();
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
