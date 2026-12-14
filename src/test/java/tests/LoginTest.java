package tests;

import enums.LoginError;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import testdata.TestData;
import user.User;

import java.util.stream.Stream;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.*;

@Epic("Авторизация")
@Feature("Вход по логину и паролю")
@Owner("Имя Фамилия @Chat")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {
    static Stream<Arguments> invalidLoginData() {
        return Stream.of(
                Arguments.of(Named.of("withLockedUserPermission", withLockedUserPermission()),
                        LoginError.LOCKED_USER.getErrorMessage()),
                Arguments.of(Named.of("withInvalidLogin", withInvalidLogin()),
                        LoginError.INVALID_LOGIN.getErrorMessage()),
                Arguments.of(Named.of("withNoPassword", withNoPassword()),
                        LoginError.EMPTY_PASSWORD.getErrorMessage()),
                Arguments.of(Named.of("withNoLogin", withNoLogin()),
                        LoginError.EMPTY_LOGIN.getErrorMessage())
        );
    }

    @BeforeEach
    public void openLoginPage() {
        loginPage.open();
    }

    @TmsLink("Saucedemo_88")
    @Story("Отказ во входе с некорректными данными")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Открываем страницу авторизации и пытаемся войти с некорректными данными: "
            + "заблокированный пользователь, неверный логин, пустой пароль, пустой логин. "
            + "Ожидаем: отображается сообщение об ошибке с текстом, соответствующим каждому случаю")
    @ParameterizedTest(name = "Проверка входа {0}")
    @MethodSource("invalidLoginData")
    @DisplayName("Проверка авторизации с некорректными данными")
    @Order(2)
    @Tag("login")
    public void invalidLogin(User user, String expectedError) {
        loginPage.login(user);

        assertTrue(loginPage.errorMsgVisible(), "Сообщение об ошибке не отображается");
        assertEquals(expectedError, loginPage.getErrorMsgText(),
                "Текст ошибки не соответствует ожидаемому");
    }

    @TmsLink("Saucedemo_88")
    @Story("Успешный вход с корректными данными")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Открываем страницу авторизации и входим под корректными данными. "
            + "Ожидаем: открывается страница каталога, "
            + "заголовок страницы отображается и соответствует «Products»")
    @RepeatedTest(2)
    @DisplayName("Проверка авторизации с корректными данными")
    @Order(1)
    @Tag("login")
    public void correctLogin() {
        loginPage.login(withAdminPermission());

        assertEquals(TestData.PRODUCTS_URL, productsPage.getCurrentUrl(),
                "Страница каталога не открылась");
        assertTrue(productsPage.pageTitleVisible(), "Заголовок страницы не отображается");
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(),
                "Заголовок страницы не соответствует");
    }
}
