package by.emall.steps;

import by.emall.pages.CartPage;
import by.emall.utils.NormalizePrice;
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

    public void collectCartProducts() {
        cartProducts.clear();
        for (int i = 0; i < cartPage.productNames.size(); i++) {
            String name = cartPage.productNames.get(i).getText();
            String price = cartPage.productPrices.get(i).getText();
            cartProducts.put(name, price);
        }
    }

    public void verifyCartContains(Map<String, String> expectedProducts, Map<String, String> cartProducts) {
        Assert.assertEquals(cartProducts, expectedProducts);
    }

    public void calculateTotalSumInCart() {
        for (String priceText : cartProducts.values()) {
            String clearPriceText = priceText.split("\n")[0].trim();
            totalSumInCart += normalizePrice.parsePrice(clearPriceText);
        }
    }

    public void verifyTotalSumInCart() {
        double totalSumValue = normalizePrice.parsePrice(cartPage.totalPriceField.getOwnText());
        Assert.assertEquals(totalSumValue, totalSumInCart);
    }
}