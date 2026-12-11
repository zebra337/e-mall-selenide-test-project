package by.emall.utils;

import by.emall.pages.ProductsPage;
import java.time.Duration;
import static com.codeborne.selenide.Condition.text;

public class FullDownloadPage {

    ProductsPage productsPage = new ProductsPage();

    public void fullDownload() {
        String firstNameBefore = productsPage.productNames.first().text();
        productsPage.productNames.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
    }
}