package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {
    @BeforeEach
    public void openLoginPage() {
        loginPage.open();
    }

    @ParameterizedTest(name = "Проверка входа: логин {0} и пароль {1}")
    @DisplayName("Проверка авторизации с некорректными данными")
    @Order(2)
    @Tag("login")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "standard_user, '', 'Epic sadface: Password is required'",
            "'', secret_sauce, 'Epic sadface: Username is required'"
    })

    public void lockedUserLogin(String username, String password, String expectedError) {
        loginPage.login(username, password);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }

    @RepeatedTest(2)
    @Order(1)
    @Tag("login")
    @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() {
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
    }
}
