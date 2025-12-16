package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import screens.MenuScreen;

public class LoginTest extends BaseTest {

    @Test
    void deveAbrirTelaDeLoginPeloMenu() {
        MenuScreen menu = new MenuScreen(driver);

        menu.abrirMenu();
        tirarScreenshot("menu_aberto");
        menu.irParaLogin();
        tirarScreenshot("tela_login");

    }
}
