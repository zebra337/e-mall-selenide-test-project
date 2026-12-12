package by.emall.steps;

import by.emall.pages.ProductsPage;
import by.emall.utils.FullDownloadPage;
import by.emall.utils.NormalizePrice;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsSteps {

    ProductsPage productsPage = new ProductsPage();
    FullDownloadPage fullDownloadPage = new FullDownloadPage();
    NormalizePrice normalizePrice = new NormalizePrice();

    @Step("Click show all button.")
    public void showAllSortingPosition() {
        productsPage.showAllButton.click();
    }

    public void goToNextPage() {
        if (productsPage.nextPageButton.isDisplayed()) {
            productsPage.nextPageButton.click();
        }
    }

    @Step("Click sort button.")
    public void clickSortButton() {
        productsPage.sortButton.click();
    }

    @Step("Choose asc price.")
    public void chooseAscPrice() {
        productsPage.sortByAsc.click();
    }

    @Step("Choose desc price.")
    public void chooseDescPrice() {
        productsPage.sortByDesc.click();
    }

    @Step("Go to \"Auto products\".")
    public void goToCatAutoProducts() {
        productsPage.sectionAutoLink.hover();
    }

    @Step("Go to \"Grocery products\".")
    public void goToCatGroceryProducts() {
        productsPage.sectionProducts.hover();
    }

    @Step("Go to \"Tires\".")
    public void goToPosAllTires() {
        productsPage.tiresLink.click();
    }

    @Step("Go to \"Condensed milk\".")
    public void goToPosCondensedMilk() {
        productsPage.condensedMilkLink.click();
    }

    @Step("Choose size of tire (from JSON).")
    public void chooseSizeOfTire(String sizeXPath) {
        $x(sizeXPath).click();
    }

    @Step("Verify correct sorting using products names.")
    public void verifyCorrectSortInProdName(String sizeInName) {
        do {
            fullDownloadPage.fullDownload();
            for (SelenideElement productName : productsPage.productNames) {
                productName.shouldHave(matchText(sizeInName));
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
    }

    @Step("Verify correct sorting using products cards.")
    public void verifyCorrectSortInProdCard(String sizeInProdCart) {
        do {
            fullDownloadPage.fullDownload();
            List<String> productUrls = productsPage.productNames
                    .stream()
                    .map(el -> el.getAttribute("href"))
                    .collect(Collectors.toList());
            for (String url : productUrls) {
                String original = Selenide.webdriver().driver().getWebDriver().getWindowHandle();
                Selenide.executeJavaScript("window.open(arguments[0])", url);
                String newTab = Selenide.Wait()
                        .until(d -> {
                            var handles = d.getWindowHandles();
                            handles.remove(original);
                            return handles.isEmpty() ? null : handles.iterator().next();
                        });
                Selenide.switchTo().window(newTab);
                productsPage.tireRxxField.shouldHave(text(sizeInProdCart));
                Selenide.closeWindow();
                Selenide.switchTo().window(original);
                productsPage.productNames.first().shouldBe(visible);
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
    }

    @Step("Collect all prices from all pages.")
    private List<Double> collectAllPrices() {
        List<Double> prices = new ArrayList<>();
        do {
            fullDownloadPage.fullDownload();
            for (SelenideElement productPrice : productsPage.productPrices.snapshot()) {
                prices.add(normalizePrice.parsePrice(productPrice.getOwnText()));
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
        return prices;
    }

    @Step("Verify sorting by prices Asc.")
    public void verifySortByPriceAsc() {
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, true);
    }

    @Step("Verify sorting by prices Desc.")
    public void verifySortByPriceDesc() {
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, false);
    }

    @Step("Check sorting by prices (Asc/Desc).")
    private void checkSortPrice(List<Double> prices, boolean ascending) {
        for (int i = 1; i < prices.size(); i++) {
            Double prev = prices.get(i - 1);
            Double curr = prices.get(i);
            if (ascending) {
                Assert.assertTrue(prev <= curr);
            } else {
                Assert.assertTrue(prev >= curr);
            }
        }
    }

    @Step("Add products to cart (and collect to Map<String name, String price> addedProducts from products page).")
    public void addProductsToCart(int productsQuantity) {
        addedProducts.clear();
        for (int i = 0; i < productsQuantity; i++) {
            String name = productsPage.productNames.get(i).getText();
            String price = productsPage.productPrices.get(i).getText();
            productsPage.addToCartButton.get(i).click();
            addedProducts.put(name, price);
        }
    }

    private final Map<String, String> addedProducts = new LinkedHashMap<>();

    public Map<String, String> getAddedProducts() {
        return addedProducts;
    }
}