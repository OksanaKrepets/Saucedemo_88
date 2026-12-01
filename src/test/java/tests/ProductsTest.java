package tests;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    @Test
    @DisplayName("Добавление одного товара в корзину")
    @Order(1)
    @Tag("cart")
    public void addOneItemToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        productsPage.addItemToCart("sauce-labs-backpack");

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины виден");
        Assertions.assertEquals("1", productsPage.getCartBadgeCount(), "Счетчик корзины показывает 1");
    }

    @Test
    @DisplayName("Добавление нескольких товаров в корзину")
    @Order(2)
    @Tag("cart")
    public void addItemsToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addItemsToCart(2);

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины виден");
        Assertions.assertEquals("2", productsPage.getCartBadgeCount(), "Счетчик корзины показывает 2");
    }
}
