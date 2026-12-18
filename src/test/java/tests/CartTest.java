package tests;

import enums.Product;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import testdata.TestData;

import java.util.ArrayList;
import java.util.List;

import static enums.TitleNaming.CART;
import static user.UserFactory.withAdminPermission;

@Epic("Корзина")
@Feature("Подготовка к оформлению заказа")
@Owner("Имя Фамилия @Chat")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CartTest extends BaseTest {
    private final List<Product> productsInCart = List.of(
            Product.BIKE_LIGHT,
            Product.FLEECE_JACKET,
            Product.T_SHIRT_RED
    );

    @BeforeEach
    public void setUpCart() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        for (Product product : productsInCart) {
            productsPage.addItemToCart(product);
        }
    }

    @TmsLink("Saucedemo_88")
    @Story("Отображение корзины с добавленными товарами")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пользователь авторизован, в корзину добавлены три товара. Открываем корзину. "
            + "Ожидаем: счётчик отображается и показывает 3, открыт URL корзины, "
            + "заголовок страницы корректный, количество и названия товаров совпадают с добавленными")
    @Test
    @DisplayName("Проверка содержимого корзины")
    @Order(1)
    @Tag("cart")
    public void checkCartContents() {
        productsPage.openCart();

        softly.assertThat(cartPage.cartCounterIsVisible())
                .as("Счетчик корзины не отображается").isTrue();
        softly.assertThat(cartPage.getCartCounterValue())
                .as("Счетчик корзины не показывает верно количество добавленных товаров")
                .isEqualTo(productsInCart.size());
        softly.assertThat(cartPage.getCurrentUrl())
                .as("Страница корзины не открылась").isEqualTo(TestData.CART_URL);
        softly.assertThat(cartPage.getPageTitle())
                .as("Заголовок страницы корзины некорректный").isEqualTo(CART.getDisplayName());

        List<String> expectedGoodsNames = new ArrayList<>();
        for (Product product : productsInCart) {
            expectedGoodsNames.add(product.getDisplayName());
        }

        List<String> actualGoodsNames = cartPage.getProductsNames();

        softly.assertThat(actualGoodsNames.size())
                .as("Количество товаров в корзине не соответствует ожидаемому")
                .isEqualTo(expectedGoodsNames.size());
        softly.assertThat(actualGoodsNames)
                .as("Названия товаров в корзине не соответствуют ожидаемым")
                .isEqualTo(expectedGoodsNames);
        softly.assertAll();
    }

    @TmsLink("Saucedemo_88")
    @Story("Отображение кнопки оформления заказа")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пользователь авторизован, в корзину добавлены три товара. Открываем корзину. "
            + "Ожидаем: кнопка Checkout отображается и имеет ожидаемый цвет фона")
    @Test
    @DisplayName("Проверка кнопки Checkout")
    @Order(2)
    @Tag("cart")
    public void checkCheckoutButton() {
        productsPage.openCart();

        softly.assertThat(cartPage.checkoutButtonIsVisible())
                .as("Кнопка Checkout не отображается").isTrue();
        softly.assertThat(cartPage.getCheckoutButtonColor())
                .as("Цвет фона кнопки Checkout не соответствует ожидаемому")
                .isEqualTo(TestData.CHECKOUT_BUTTON_COLOR);
        softly.assertAll();
    }
}
