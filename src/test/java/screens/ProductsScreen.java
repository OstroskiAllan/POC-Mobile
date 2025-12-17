package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

import java.util.List;

public class ProductsScreen {

    private AndroidDriver driver;

    public ProductsScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Lista de produtos
    private By listaProdutos =
            By.id("com.saucelabs.mydemoapp.android:id/productRV");

    private By itensProduto =
            By.id("com.saucelabs.mydemoapp.android:id/titleTV");

    // Botões "Add to cart"
    private By botoesAdicionarCarrinho =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    // Ícone do carrinho
    private By botaoCarrinho =
            By.id("com.saucelabs.mydemoapp.android:id/cartIV");

    public boolean listaDeProdutosEstaVisivel() {
        return driver.findElement(listaProdutos).isDisplayed();
    }

    public int quantidadeDeProdutos() {
        return driver.findElements(botoesAdicionarCarrinho).size();
    }

    public void abrirProdutoPorIndice(int indice) {
        driver.findElements(itensProduto).get(indice).click();
    }

    public void adicionarProdutoPorIndice(int indice) {
        driver.findElements(botoesAdicionarCarrinho).get(indice).click();
    }

    public void abrirCarrinho() {
        driver.findElement(botaoCarrinho).click();
    }
}
