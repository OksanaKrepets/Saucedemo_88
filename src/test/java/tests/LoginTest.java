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
        loginPage.loginExpectingError(user);

        softly.assertThat(loginPage.errorMsgVisible())
                .as("Сообщение об ошибке не отображается").isTrue();
        softly.assertThat(loginPage.getErrorMsgText())
                .as("Текст ошибки не соответствует ожидаемому").isEqualTo(expectedError);
        softly.assertAll();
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

        softly.assertThat(productsPage.getCurrentUrl())
                .as("Страница каталога не открылась").isEqualTo(TestData.PRODUCTS_URL);
        softly.assertThat(productsPage.pageTitleVisible())
                .as("Заголовок страницы не отображается").isTrue();
        softly.assertThat(productsPage.getTitleText())
                .as("Заголовок страницы не соответствует").isEqualTo(PRODUCTS.getDisplayName());
        softly.assertAll();
    }
}
