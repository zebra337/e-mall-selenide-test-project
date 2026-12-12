package by.emall.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class CartPage {

    public ElementsCollection productNames = $$x("//div[contains(@class, 'dlqac')]//a[@class='product_name__4NbXl']");
    public ElementsCollection productPrices = $$x("//div[contains(@class, 'dlqac')]//span[contains(@class, 'price_main__ZI_hw')]");
    public SelenideElement totalPriceField = $x("//div[@class='cart_prices__total__Gtyvn']//span[2]");
}