package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

/**
 * Страница авторизации
 */
public class LoginPage extends BasePage {
    private final By loginInput = By.cssSelector("#user-name");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.name("login-button");
    private final By error = By.cssSelector(DATA_TEST_PATTERN.formatted("error-button"));
    private final By errorText = By.tagName("h3");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем нужную страницу")
    public LoginPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Авторизуемся под кредами: {user.email}, {user.password}")
    public ProductsPage login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
        return new ProductsPage(driver);
    }

    @Step("Пытаемся авторизоваться с некорректными данными: {user.email}, {user.password}")
    public LoginPage loginExpectingError(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
        return this;
    }

    @Step("Проверяем, что сообщение об ошибке отображается")
    public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    @Step("Проверяем, что текст сообщения об ошибке соответствует ожидаемому")
    public String getErrorMsgText() {
        return driver.findElement(errorText).getText();
    }
}
