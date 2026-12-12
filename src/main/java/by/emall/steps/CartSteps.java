package by.emall.steps;

import by.emall.pages.CartPage;
import by.emall.utils.NormalizePrice;
import io.qameta.allure.Step;
import org.testng.Assert;
import java.util.LinkedHashMap;
import java.util.Map;

public class CartSteps {

    CartPage cartPage = new CartPage();
    NormalizePrice normalizePrice = new NormalizePrice();

    Double totalSumInCart = 0.0;
    private final Map<String, String> cartProducts = new LinkedHashMap<>();

    public Map<String, String> getCartProducts() {
        return cartProducts;
    }

    @Step("Collect products to Map<String name, String price> addedProducts from cart page.")
    public void collectCartProducts() {
        cartProducts.clear();
        for (int i = 0; i < cartPage.productNames.size(); i++) {
            String name = cartPage.productNames.get(i).getText();
            String price = cartPage.productPrices.get(i).getText();
            cartProducts.put(name, price);
        }
    }

    @Step("Verify matching of choose products from product page with products in cart.")
    public void verifyCartContains(Map<String, String> expectedProducts, Map<String, String> cartProducts) {
        Assert.assertEquals(expectedProducts, cartProducts);
    }

    @Step("Calculate total sum (Double) in cart.")
    public void calculateTotalSumInCart() {
        for (String priceText : cartProducts.values()) {
            String clearPriceText = priceText.split("\n")[0].trim();
            totalSumInCart += normalizePrice.parsePrice(clearPriceText);
        }
    }

    @Step("Verify matching of calculated sum in cart and total sum in cart.")
    public void verifyTotalSumInCart() {
        double totalSumValue = normalizePrice.parsePrice(cartPage.totalPriceField.getOwnText());
        Assert.assertEquals(totalSumValue, totalSumInCart);
    }
}