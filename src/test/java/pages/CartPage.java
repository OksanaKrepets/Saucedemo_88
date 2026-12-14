package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * Страница корзины
 */
public class CartPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By checkoutButton = By.cssSelector(DATA_TEST_PATTERN.formatted("checkout"));
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By productName = By.cssSelector(".inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что счетчик корзины отображается")
    public boolean cartCounterIsVisible() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    @Step("Проверяем, что значение счетчика корзины соответствует ожидаемому")
    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }

    @Step("Проверяем, что названия товаров в корзине соответствуют ожидаемым")
    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(productName);

        ArrayList<String> names = new ArrayList<>();

        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    @Step("Проверяем, что заголовок страницы корзины соответствует ожидаемому")
    public String getPageTitle() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).getText();
    }

    @Step("Проверяем, что текущий URL соответствует ожидаемому")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Проверяем, что кнопка Checkout отображается")
    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    @Step("Проверяем, что цвет кнопки Checkout соответствует ожидаемому")
    public String getCheckoutButtonColor() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }
}
