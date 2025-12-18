package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartScreen {

    private AndroidDriver driver;

    public CartScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Botão remover
    private By botaoRemover =
            By.id("com.saucelabs.mydemoapp.android:id/removeBt");

    private By botaoCheckout =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    public void irParaCheckout() {
        driver.findElement(botaoCheckout).click();
    }

    public void removerPrimeiroItem() {
        driver.findElements(botaoRemover).get(0).click();
    }
}
