package by.emall.steps;

import by.emall.pages.ProductsPage;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPageSteps {

    ProductsPage productsPage = new ProductsPage();

    private String normalizePrice(String price) {
        return price
                .replace("ƃ", "")
                .replace("\u00A0", "")
                .replaceAll("\\s+", "")
                .replace(",", ".");
    }

    private Double parsePrice(String priceText) {
        return Double.parseDouble(
                priceText.replace("ƃ", "")
                        .replace("\u00A0", "")
                        .replace(" ", "")
                        .replace(',', '.')
        );
    }

    private List<Double> collectAllPrices() {
        List<Double> prices = new ArrayList<>();
        do {
            fullDownload();
            for (SelenideElement productPrice : productsPage.productPrice.snapshot()) {
                prices.add(parsePrice(productPrice.getOwnText()));
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
        return prices;
    }

    public void showAllSortingPosition() {
        productsPage.showAllButton.click();
    }

    public void goToNextPage() {
        if (productsPage.nextPageButton.isDisplayed()) {
            productsPage.nextPageButton.click();
        }
    }

    public void clickSortButton() {
        productsPage.sortButton.click();
    }

    public void chooseAscPrice() {
        productsPage.sortByAsc.click();
    }

    public void chooseDescPrice() {
        productsPage.sortByDesc.click();
    }

    public void goToCatAutoGoods() {
        productsPage.sectionAutoLink.hover();
    }

    public void goToCatGroceryProducts() {
        productsPage.sectionProducts.hover();
    }

    public void goToPosAllTires() {
        productsPage.tiresLink.click();
    }

    public void goToPosCondensedMilk() {
        productsPage.condensedMilkLink.click();
    }

    public void fullDownload() {
        String firstNameBefore = productsPage.productNamesText.first().text();
        productsPage.productNamesText.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
    }

    public void chooseSizeOfTire(String sizeXPath) {
        $x(sizeXPath).click();
    }

    public void verifyCorrectSortInProdName(String sizeInName) {
        do {
            fullDownload();
            for (SelenideElement productName : productsPage.productNamesText) {
                productName.shouldHave(matchText(sizeInName));
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
    }

    public void verifyCorrectSortInProdCard(String sizeInProdCart) {
        do {
            fullDownload();
            List<String> productUrls = productsPage.productNamesText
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
                productsPage.productNamesText.first().shouldBe(visible);
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
    }

    public void verifySortByPriceAsc() {
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, true);
    }

    public void verifySortByPriceDesc() {
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, false);
    }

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
}