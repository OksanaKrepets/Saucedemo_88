package pages;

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

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean cartCounterIsVisible() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }

    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(By.cssSelector(".inventory_item_name"));

        ArrayList<String> names = new ArrayList<>();

        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    public String getPageTitle() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    public String getCheckoutButtonColor() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }
}
