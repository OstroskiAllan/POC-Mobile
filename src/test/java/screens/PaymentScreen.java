package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentScreen {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public PaymentScreen(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private By campoNome =
            By.id("com.saucelabs.mydemoapp.android:id/nameET");

    private By cardNumber =
            By.id("com.saucelabs.mydemoapp.android:id/cardNumberET");

    private By expirationDate =
            By.id("com.saucelabs.mydemoapp.android:id/expirationDateET");

    private By securityCode =
            By.id("com.saucelabs.mydemoapp.android:id/securityCodeET");

    private By botaoFinalizar =
            By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    public void aguardarTelaPagamento() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoNome));
    }

    public void preencherDadosPagamento(
            String nomeTitular,
            String numeroCartao,
            String validade,
            String codigoSeguranca
    ) {
        aguardarTelaPagamento();

        driver.findElement(campoNome).sendKeys(nomeTitular);
        driver.findElement(cardNumber).sendKeys(numeroCartao);
        driver.findElement(expirationDate).sendKeys(validade);
        driver.findElement(securityCode).sendKeys(codigoSeguranca);

    }
    public void finalizarCompra() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoFinalizar));
        driver.findElement(botaoFinalizar).click();
    }

}
