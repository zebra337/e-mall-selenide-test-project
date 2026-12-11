package by.emall.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPage {

    public SelenideElement showAllButton = $x("//div[text()='Показать все']");
    public SelenideElement nextPageButton = $x("//div[@class='pagination_label__336yO']");
    public SelenideElement sortButton = $x("//div[@class='dropdown_wrapper__KdCg7']//button");
    public SelenideElement sortByAsc = $x("//span[contains(@class, 'AOi9s')][contains(text(), 'еш')]");
    public SelenideElement sortByDesc = $x("//span[contains(@class, 'AOi9s')][contains(text(), 'ож')]");
    public ElementsCollection productNames = $$x("//a[@class='vertical_title__FM_Ud']");
    public ElementsCollection productPrices = $$x("//span[contains(@class, 'price_main__ZI_hw')]");
    public SelenideElement sectionAutoLink = $x("//span[contains(text(),'Авто')]");
    public SelenideElement sectionProducts = $x("//span[contains(text(),'Про')]");
    public SelenideElement tiresLink = $x("//a[text()='Шины']");
    public SelenideElement tireRxxField = $x("//a[@class='content_link__4oVIE']");
    public SelenideElement condensedMilkLink = $x("//a[contains(text(), 'Сгу')]");
    public ElementsCollection addToCartButton = $$x("//div[contains(@class, 'tImgZ')]");
}