package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductDetailScreen {

    private AndroidDriver driver;

    public ProductDetailScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    private By botaoAddToCart =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    private By botaoVoltar =
            By.xpath("//android.widget.ImageButton");

    public void adicionarAoCarrinho() {
        driver.findElement(botaoAddToCart).click();
    }

    public void voltarParaProdutos() {
        driver.findElement(botaoVoltar).click();
    }
}
