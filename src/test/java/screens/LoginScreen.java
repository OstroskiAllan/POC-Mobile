package screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginScreen {

    private AndroidDriver driver;

    public LoginScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    // Locators (My Demo App)
    private By campoUsuario = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    private By campoSenha = By.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private By botaoLogin = By.id("com.saucelabs.mydemoapp.android:id/loginBtn");

    public void preencherUsuario(String usuario) {
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        driver.findElement(campoSenha).sendKeys(senha);
    }

    public void clicarLogin() {
        driver.findElement(botaoLogin).click();
    }

    public void realizarLogin(String usuario, String senha) {
        preencherUsuario(usuario);
        preencherSenha(senha);
        clicarLogin();
    }
    public void aguardarTelaLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoUsuario));
    }
}
