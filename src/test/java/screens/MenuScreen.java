package screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MenuScreen {

    private AndroidDriver driver;

    private By botaoMenu = By.id("com.saucelabs.mydemoapp.android:id/menuIV");
    private By botaoLogin = By.xpath("//android.widget.TextView[@content-desc='Login Menu Item']");

    public MenuScreen(AndroidDriver driver) {
        this.driver = driver;
    }

    public void abrirMenu() {
        driver.findElement(botaoMenu).click();
    }

    public void irParaLogin() {
        driver.findElement(botaoLogin).click();
    }
}
