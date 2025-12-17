package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import screens.*;

public class LoginTest extends BaseTest {

    @Test
    void deveEfetuarTelaDeLoginPeloMenu() {
        MenuScreen menu = new MenuScreen(driver);
        LoginScreen login = new LoginScreen(driver);
        ProductsScreen products = new ProductsScreen(driver);
        CartScreen cart = new CartScreen(driver);

        menu.abrirMenu();
        tirarScreenshot("menu_aberto");
        menu.irParaLogin();
        tirarScreenshot("tela_login");

        // Realizar login
        login.realizarLogin("bob@example.com", "10203040");
        //Assert.assertTrue(menu.validarUsuarioLogado());
        tirarScreenshot("02_login_realizado");

//        Assert.assertTrue(
//                products.listaDeProdutosEstaVisivel(),
//                "Lista de produtos não está visível"
//        );
//        Assert.assertTrue(
//                products.quantidadeDeProdutos() > 0,
//                "Nenhum produto encontrado"
//        );

        // Adicionar produtos ao carrinho
        products.adicionarProdutoPorIndice(0);
        products.adicionarProdutoPorIndice(1);
        tirarScreenshot("05_produtos_adicionados");

        // Abrir carrinho
        products.abrirCarrinho();
        tirarScreenshot("06_carrinho_aberto");

//        Assert.assertEquals(
//                2,
//                cart.quantidadeDeItensNoCarrinho()
//        );

        // Remover item
        cart.removerPrimeiroItem();
        tirarScreenshot("07_item_removido");

//        Assert.assertEquals(
//                1,
//                cart.quantidadeDeItensNoCarrinho()
//        );
    }

    @Test
    void fluxoFelizCarrinho() {

        MenuScreen menu = new MenuScreen(driver);
        LoginScreen login = new LoginScreen(driver);
        ProductsScreen products = new ProductsScreen(driver);
        ProductDetailScreen detail = new ProductDetailScreen(driver);
        CartScreen cart = new CartScreen(driver);
        ProductListScreen lista = new ProductListScreen(driver);

        // Login
        menu.abrirMenu();
        menu.irParaLogin();
        login.realizarLogin("bob@example.com", "10203040");
        tirarScreenshot("01_login_ok");

        // Abrir produto
        tirarScreenshot("lista_produtos_visivel");
        lista.abrirPrimeiroProduto();
        // products.abrirProdutoPorIndice(1);
        tirarScreenshot("02_detalhe_produto");

        // Add to cart
        detail.adicionarAoCarrinho();
        tirarScreenshot("03_add_carrinho");

        // Voltar
        menu.abrirMenu();
        menu.irParacatalago();

        //detail.voltarParaProdutos();

        // Abrir carrinho
        products.abrirCarrinho();
        tirarScreenshot("04_carrinho_aberto");

        // Remover item
        cart.removerPrimeiroItem();
        menu.abrirMenu();
        menu.irParacatalago();
        tirarScreenshot("05_item_removido");
    }

}
