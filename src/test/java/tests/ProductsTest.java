package tests;

import enums.Product;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import testdata.TestData;

import static user.UserFactory.withAdminPermission;

@Epic("Каталог товаров")
@Feature("Добавление товаров в корзину")
@Owner("Имя Фамилия @Chat")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    @BeforeEach
    public void loginToProductsPage() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @TmsLink("Saucedemo_88")
    @Story("Добавление одного товара")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пользователь авторизован и находится в каталоге. Добавляем один товар (Backpack). "
            + "Ожидаем: счётчик корзины отображается, имеет ожидаемый цвет фона и показывает 1")
    @Test
    @DisplayName("Проверка счетчика корзины с одним товаром")
    @Order(1)
    @Tag("cart")
    public void addOneItemToCart() {
        productsPage.addItemToCart(Product.BACKPACK);

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины не отображается");
        Assertions.assertEquals(TestData.CART_BADGE_COLOR, productsPage.getCartCounterColor(),
                "Цвет фона счетчика корзины не соответствует ожидаемому");
        Assertions.assertEquals("1", productsPage.getCartBadgeCount(),
                "Счетчик корзины не показывает верное количество");
    }

    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88/pull/4")
    @Story("Добавление нескольких товаров")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пользователь авторизован и находится в каталоге. Последовательно добавляем три товара. "
            + "Ожидаем: счётчик корзины отображается и показывает 3")
    @Test
    @DisplayName("Проверка счетчика корзины с несколькими товарами")
    @Order(2)
    @Tag("cart")
    public void addItemsToCart() {
        productsPage.addItemsToCart(3);

        Assertions.assertTrue(productsPage.isCartBadgeVisible(), "Счетчик корзины не отображается");
        Assertions.assertEquals("3", productsPage.getCartBadgeCount(),
                "Счетчик корзины не показывает верное количество");
    }
}
