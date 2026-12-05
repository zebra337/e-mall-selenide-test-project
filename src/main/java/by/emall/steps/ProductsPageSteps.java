package by.emall.steps;

import by.emall.pages.ProductsPage;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPageSteps {

    ProductsPage productsPage = new ProductsPage();

    public void showAllSortingPosition() {
        productsPage.showAllButton.click();
    }
    public void goToNextPage() {
        if (productsPage.nextPageButton.isDisplayed()) {
            productsPage.nextPageButton.click();
        }
    }
    public void goToAutoGoods() {
        productsPage.sectionAutoLink.hover();
    }
    public void goToAllTires() {
        productsPage.tiresLink.click();
    }
    public void chooseSizeOfTire(String sizeXPath) {
        $x(sizeXPath).click();
    }
    public void verifyCorrectSortingInProdName(String sizeInName) {
        do {
            String firstNameBefore = productsPage.productNamesText.first().text();
            productsPage.productNamesText.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
            for (SelenideElement nameOfProduct : productsPage.productNamesText) {
                nameOfProduct.shouldHave(matchText(sizeInName));
            }
            goToNextPage();
        } while (productsPage.nextPageButton.isDisplayed());
    }
    public void verifyCorrectSortingInProdCard(String sizeInProdCart) {
        do {
            String firstNameBefore = productsPage.productNamesText.first().text();
            productsPage.productNamesText.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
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
}