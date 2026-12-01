package tests;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    @BeforeEach
    public void loginToProductsPage() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Добавление одного товара в корзину")
    @Order(1)
    @Tag("cart")
    public void addOneItemToCart() {
        productsPage.addItemToCart("sauce-labs-backpack");

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины виден");
        Assertions.assertEquals("rgba(226, 35, 26, 1)", productsPage.getCartCounterColor(),
                "Цвет фона счетчика корзины соответствует ожидаемому");
        Assertions.assertEquals("1", productsPage.getCartBadgeCount(), "Счетчик корзины показывает 1");
    }

    @Test
    @DisplayName("Добавление нескольких товаров в корзину")
    @Order(2)
    @Tag("cart")
    public void addItemsToCart() {
        productsPage.addItemsToCart(2);

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины виден");
        Assertions.assertEquals("2", productsPage.getCartBadgeCount(), "Счетчик корзины показывает 2");
    }
}
