package tests;

import enums.Product;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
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
    public void checkCartContents() {
        productsPage.openCart();

        Assertions.assertTrue(cartPage.cartCounterIsVisible(),
                "Счетчик корзины не отображается");
        Assertions.assertEquals(productsInCart.size(), cartPage.getCartCounterValue(),
                "Счетчик корзины не показывает верно количество добавленных товаров");
        Assertions.assertEquals(TestData.CART_URL, cartPage.getCurrentUrl(), "Страница корзины не открылась");
        Assertions.assertEquals(CART.getDisplayName(), cartPage.getPageTitle(),
                "Заголовок страницы корзины некорректный");

        List<String> expectedGoodsNames = new ArrayList<>();

        for (Product product : productsInCart) {
            expectedGoodsNames.add(product.getDisplayName());
        }
        List<String> actualGoodsNames = cartPage.getProductsNames();

        Assertions.assertEquals(expectedGoodsNames.size(), actualGoodsNames.size(),
                "Количество товаров в корзине не соответствует ожидаемому");
        Assertions.assertEquals(expectedGoodsNames, actualGoodsNames,
                "Названия товаров в корзине не соответствуют ожидаемым");
    }

    @TmsLink("Saucedemo_88")
    @Story("Отображение кнопки оформления заказа")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Пользователь авторизован, в корзину добавлены три товара. Открываем корзину. "
            + "Ожидаем: кнопка Checkout отображается и имеет ожидаемый цвет фона")
    @Test
    @DisplayName("Проверка кнопки Checkout")
    @Order(2)
    public void checkCheckoutButton() {
        productsPage.openCart();

        Assertions.assertTrue(cartPage.checkoutButtonIsVisible(), "Кнопка Checkout не отображается");
        Assertions.assertEquals(TestData.CHECKOUT_BUTTON_COLOR, cartPage.getCheckoutButtonColor(),
                "Цвет фона кнопки Checkout не соответствует ожидаемому");
    }
}
