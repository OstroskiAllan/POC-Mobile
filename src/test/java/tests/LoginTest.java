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
        CheckoutScreen checkout = new CheckoutScreen(driver);
        PaymentScreen payment = new PaymentScreen(driver);
        CheckoutCompleteScreen complete = new CheckoutCompleteScreen(driver);
        CheckoutReviewScreen review = new CheckoutReviewScreen(driver);

        // Login
        menu.abrirMenu();
        menu.irParaLogin();
        login.aguardarTelaLogin();
        login.realizarLogin("bob@example.com", "10203040");
        tirarScreenshot("01_login_ok");

        // Abrir produto
        // ===== Produto 1 =====
        products.abrirProdutoPorIndice(0);
        tirarScreenshot("02_lista_produtos_visivel");

        detail.adicionarAoCarrinho();
        tirarScreenshot("03_add_produto_1");
        menu.abrirMenu();
        menu.irParacatalago();

        // ===== Produto 2 =====
        products.abrirProdutoPorIndice(2);
        detail.adicionarAoCarrinho();
        tirarScreenshot("04_add_produto_2");
        menu.abrirMenu();
        menu.irParacatalago();

        // ===== Produto 3 =====
        products.abrirProdutoPorIndice(3);
        detail.adicionarAoCarrinho();
        tirarScreenshot("05_add_produto_3");
        menu.abrirMenu();
        menu.irParacatalago();

        //tirarScreenshot("02_detalhe_produto");

        // Abrir carrinho
        products.abrirCarrinho();
        tirarScreenshot("06_carrinho_aberto");

        // Remover item
        cart.removerPrimeiroItem();

        //F
        cart.irParaCheckout();
        tirarScreenshot("07_item_removido");

        checkout.preencherEndereco(
                    "João Silva",
                "Rua das Flores, 123",
                "Apto 45",
                    "São Paulo",
                    "SP",
                    "01001000",
                    "Brasil"
        );
        tirarScreenshot("08_dados_checkout");
        checkout.continuarCompra();
        tirarScreenshot("09_dados_pagamento");

        payment.preencherDadosPagamento(
                "João Silva",
                "4111111111111111",
                "12/30",
                "123"
        );
        tirarScreenshot("10_revise_dados");

        //após pagamento segundo checkout de compra para ver se ta tudo certo
        // entao deve dar um place order paymentBtn
        payment.finalizarCompra();


        tirarScreenshot("11_checkout_complete");

        //apos isso validar se recebeu mensagem de "ok"
        //ultimo botao é o continue shopping shoopingBt
        review.confirmarCompra();
        complete.aguardarTelaFinal();
        tirarScreenshot("12_tes1231231te_tela_final");

        complete.continuarComprando();
        tirarScreenshot("12_teste_tela_final");
    }

}
