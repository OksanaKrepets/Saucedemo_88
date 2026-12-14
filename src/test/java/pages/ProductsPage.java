package pages;

import enums.Product;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Страница каталога товаров
 */
public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что заголовок страницы отображается")
    public boolean pageTitleVisible() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).isDisplayed();
    }

    @Step("Проверяем, что текст заголовка страницы соответствует ожидаемому")
    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    @Step("Проверяем, что текущий URL соответствует ожидаемому")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Открываем корзину")
    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    @Step("Добавляем товар в корзину")
    public void addItemToCart(Product product) {
        By addToCartBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("add-to-cart-" + product.getItemId()));
        driver.findElement(addToCartBtn).click();
    }

    @Step("Добавляем несколько товаров в корзину")
    public void addItemsToCart(int count) {
        Product[] products = Product.values();

        for (int i = 0; i < count; i++) {
            addItemToCart(products[i]);
        }
    }

    @Step("Проверяем, что счетчик корзины отображается")
    public boolean isCartBadgeVisible() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    @Step("Проверяем, что количество товаров на счетчике корзины соответствует ожидаемому")
    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    @Step("Проверяем, что цвет счетчика корзины соответствует ожидаемому")
    public String getCartCounterColor() {
        return driver.findElement(cartBadge).getCssValue("background-color");
    }
}
