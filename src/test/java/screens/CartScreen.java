package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartScreen {

    private AndroidDriver driver;

    public CartScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Itens no carrinho
    private By itensCarrinho =
            By.id("com.saucelabs.mydemoapp.android:id/titleTV");

    // Botão remover
    private By botaoRemover =
            By.id("com.saucelabs.mydemoapp.android:id/removeBt");

    public int quantidadeDeItensNoCarrinho() {
        return driver.findElements(itensCarrinho).size();
    }

    public void removerPrimeiroItem() {
        driver.findElements(botaoRemover).get(0).click();
    }
}
