package tests;

import enums.Product;
import org.junit.jupiter.api.*;
import testdata.TestData;

import static user.UserFactory.withAdminPermission;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    @BeforeEach
    public void loginToProductsPage() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @Test
    @DisplayName("Добавление одного товара в корзину")
    @Order(1)
    @Tag("cart")
    public void addOneItemToCart() {
        productsPage.addItemToCart(Product.BACKPACK.getItemId());

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины не отображается");
        Assertions.assertEquals(TestData.CART_BADGE_COLOR, productsPage.getCartCounterColor(),
                "Цвет фона счетчика корзины не соответствует ожидаемому");
        Assertions.assertEquals("1", productsPage.getCartBadgeCount(), "Счетчик корзины не показывает верное количество");
    }

    @Test
    @DisplayName("Добавление нескольких товаров в корзину")
    @Order(2)
    @Tag("cart")
    public void addItemsToCart() {
        productsPage.addItemsToCart(2);

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины не отображается");
        Assertions.assertEquals("2", productsPage.getCartBadgeCount(), "Счетчик корзины не показывает верное количество");
    }
}
