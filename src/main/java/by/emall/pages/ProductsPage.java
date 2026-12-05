package by.emall.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPage {

    public SelenideElement showAllButton = $x("//div[text()='Показать все']");
    public SelenideElement nextPageButton = $x("//div[@class='pagination_label__336yO']");
    public ElementsCollection productNamesText = $$x("//a[@class='vertical_title__FM_Ud']");

    public SelenideElement sectionAutoLink = $x("//span[contains(text(),'Авто')]");
    public SelenideElement tiresLink = $x("//a[text()='Шины']");
    public SelenideElement tireRxxField = $x("//a[@class='content_link__4oVIE']");
}