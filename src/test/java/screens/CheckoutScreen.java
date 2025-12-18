package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutScreen {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ----------- ENDEREÇO -----------

    private By campoNome =
            By.id("com.saucelabs.mydemoapp.android:id/fullNameET");

    private By address1 =
            By.id("com.saucelabs.mydemoapp.android:id/address1ET");

    private By address2 =
            By.id("com.saucelabs.mydemoapp.android:id/address2ET");

    private By city =
            By.id("com.saucelabs.mydemoapp.android:id/cityET");

    private By state =
            By.id("com.saucelabs.mydemoapp.android:id/stateET");

    private By campoCep =
            By.id("com.saucelabs.mydemoapp.android:id/zipET");

    private By country =
            By.id("com.saucelabs.mydemoapp.android:id/countryET");

    private By botaoContinuar =
            By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    // ----------- SUCESSO -----------

    // Texto da tela de sucesso (ajuste se necessário)
    private By mensagemSucesso =
            By.id("com.saucelabs.mydemoapp.android:id/completeTV");

    // ----------- MÉTODOS -----------

    public void aguardarTelaEndereco() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoNome));
    }

    public void preencherEndereco(
            String nome,
            String endereco1,
            String endereco2,
            String cidade,
            String estado,
            String cep,
            String pais
    ) {
        aguardarTelaEndereco();

        driver.findElement(campoNome).sendKeys(nome);
        driver.findElement(address1).sendKeys(endereco1);
        driver.findElement(address2).sendKeys(endereco2);
        driver.findElement(city).sendKeys(cidade);
        driver.findElement(state).sendKeys(estado);
        driver.findElement(campoCep).sendKeys(cep);
        driver.findElement(country).sendKeys(pais);
    }

    public void continuarCompra() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoContinuar));
        driver.findElement(botaoContinuar).click();
    }

    public void aguardarTelaSucesso() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mensagemSucesso));
    }
}
