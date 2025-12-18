package screens;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsScreen {

    private AndroidDriver driver;

    public ProductsScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Botões "Add to cart"
    private By botoesAdicionarCarrinho =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    // Ícone do carrinho
    private By botaoCarrinho =
            By.id("com.saucelabs.mydemoapp.android:id/cartIV");


    public void abrirCarrinho() {
        driver.findElement(botaoCarrinho).click();
    }

    public void abrirProdutoPorIndice(int indice) {
        By produto =
                MobileBy.AndroidUIAutomator(
                        "new UiSelector()" +
                                ".resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\")" +
                                ".instance(" + indice + ")"
                );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(produto)).click();
    }

}
