import by.emall.steps.CartSteps;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsSteps productsSteps = new ProductsSteps();
    CartSteps cartSteps = new CartSteps();

    @Description("Add goods to cart.")
    @Test()
    @Parameters({"productCount"})
    public void addGoodsToCartTest(@Optional("3") int count) {
        mainPageSteps.closeExtraPopups();
        productsSteps.addProductsToCart(count);
        mainPageSteps.goToCartPage();
        cartSteps.collectCartProducts();
        cartSteps.verifyCartContains(productsSteps.getAddedProducts(), cartSteps.getCartProducts());
    }

    @Description("Check total sum in cart.")
    @Test()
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