import by.emall.steps.CartSteps;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Feature(value = "Cart")
public class CartTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsSteps productsSteps = new ProductsSteps();
    CartSteps cartSteps = new CartSteps();

    @Story(value = "Products in cart")
    @Test(description = "Add products to cart")
    @Parameters({"productCount"})
    public void addProductsToCartTest(@Optional("3") int count) {
        mainPageSteps.closeExtraPopups();
        productsSteps.addProductsToCart(count);
        mainPageSteps.goToCartPage();
        cartSteps.collectCartProducts();
        cartSteps.verifyCartContains(productsSteps.getAddedProducts(), cartSteps.getCartProducts());
    }

    @Story(value = "Products in cart.")
    @Test(description = "Check total sum in cart")
    @Parameters({"productCount"})
    public void totalSumInCartTest(@Optional("3") int count) {
        mainPageSteps.closeExtraPopups();
        productsSteps.addProductsToCart(count);
        mainPageSteps.goToCartPage();
        cartSteps.collectCartProducts();
        cartSteps.calculateTotalSumInCart();
        cartSteps.verifyTotalSumInCart();
    }
}