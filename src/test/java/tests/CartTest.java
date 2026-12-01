package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;

import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CartTest extends BaseTest {

    private static final String EXPECTED_CART_URL =
            "https://www.saucedemo.com/cart.html";
    private static final String EXPECTED_CART_TITLE = "Your Cart";

    private final List<String> goodsList = List.of(
            "sauce-labs-bike-light",
            "sauce-labs-fleece-jacket",
            "test.allthethings()-t-shirt-(red)"
    );

    private final List<String> expectedGoodsNames = List.of(
            "Sauce Labs Bike Light",
            "Sauce Labs Fleece Jacket",
            "Test.allTheThings() T-Shirt (Red)"
    );

    @BeforeEach
    public void setUpCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        for (String itemId : goodsList) {
            productsPage.addItemToCart(itemId);
        }
    }

    @Test
    @DisplayName("Проверка содержимого корзины")
    @Order(1)
    public void checkCartContents() {
        productsPage.openCart();

        Assertions.assertTrue(cartPage.cartCounterIsVisible(),
                "Счетчик корзины виден");
        Assertions.assertEquals(goodsList.size(), cartPage.getCartCounterValue(),
                "Счетчик корзины показывает количество добавленных товаров");
        Assertions.assertEquals(EXPECTED_CART_URL, cartPage.getCurrentUrl(), "Открыта страница корзины");
        Assertions.assertEquals(EXPECTED_CART_TITLE, cartPage.getPageTitle(),
                "Заголовок страницы корзины корректный");

        List<String> actualGoodsNames = cartPage.getProductsNames();

        Assertions.assertEquals(expectedGoodsNames.size(), actualGoodsNames.size(),
                "Количество товаров в корзине соответствует ожидаемому");
        Assertions.assertEquals(expectedGoodsNames, actualGoodsNames,
                "Названия товаров в корзине соответствуют ожидаемым");
    }

    @Test
    @DisplayName("Проверка кнопки Checkout")
    @Order(2)
    public void checkCheckoutButton() {
        productsPage.openCart();

        Assertions.assertTrue(cartPage.checkoutButtonIsVisible(), "Кнопка Checkout отображается");
        Assertions.assertEquals("rgba(61, 220, 145, 1)", cartPage.getCheckoutButtonColor(),
                "Цвет фона кнопки Checkout соответствует ожидаемому");
    }
}
