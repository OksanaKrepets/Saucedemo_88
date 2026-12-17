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

        softly.assertThat(productsPage.isCartBadgeVisible())
                .as("Счетчик корзины не отображается").isTrue();
        softly.assertThat(productsPage.getCartCounterColor())
                .as("Цвет фона счетчика корзины не соответствует ожидаемому")
                .isEqualTo(TestData.CART_BADGE_COLOR);
        softly.assertThat(productsPage.getCartBadgeCount())
                .as("Счетчик корзины не показывает верное количество")
                .isEqualTo("1");
        softly.assertAll();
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

        softly.assertThat(productsPage.isCartBadgeVisible())
                .as("Счетчик корзины не отображается").isTrue();
        softly.assertThat(productsPage.getCartBadgeCount())
                .as("Счетчик корзины не показывает верное количество")
                .isEqualTo("3");
        softly.assertAll();
    }
}
