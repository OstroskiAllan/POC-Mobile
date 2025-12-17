package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MenuScreen{

    private AndroidDriver driver;

    public MenuScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    private By botaoMenu = By.id("com.saucelabs.mydemoapp.android:id/menuIV");
    private By botaoLogin = By.xpath("//android.widget.TextView[@content-desc='Login Menu Item']");
    private By botaoCatalogo = By.xpath("//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/itemTV\" and @text=\"Catalog\"]");
    private By botaoLogout = By.id("com.saucelabs.mydemoapp.android:id/itemTV");

    public void abrirMenu() {
        driver.findElement(botaoMenu).click();
    }

    public void irParaLogin() {
        driver.findElement(botaoLogin).click();
    }
    public void irParacatalago() {
        driver.findElement(botaoCatalogo).click();
    }

    public boolean validarUsuarioLogado() {
        abrirMenu();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logout =
                wait.until(ExpectedConditions.visibilityOfElementLocated(botaoLogout));

        return logout.getText().equalsIgnoreCase("Logout");
    }

}
