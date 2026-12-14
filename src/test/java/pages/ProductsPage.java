package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Страница каталога товаров
 */

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By addToCartButtons = By.cssSelector("[data-test*='add-to-cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public void addItemToCart(String itemId) {
        By addToCartBtn = By.cssSelector(DATA_TEST_PATTERN.formatted("add-to-cart-" + itemId));
        driver.findElement(addToCartBtn).click();
    }

    public void addItemsToCart(int count) {
        List<WebElement> buttons = driver.findElements(addToCartButtons);

        for (int i = 0; i < count; i++) {
            buttons.get(i).click();
        }
    }

    public boolean isCartBadgeVisible() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean cartCounterIsVisible() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }

    public String getCartCounterColor() {
        return driver.findElement(cartBadge).getCssValue("background-color");
    }
}
