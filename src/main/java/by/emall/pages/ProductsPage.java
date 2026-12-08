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
    public ElementsCollection productNamesText = $$x("//a[@class='vertical_title__FM_Ud']");
    public ElementsCollection productPrice = $$x("//span[contains(@class, 'ZI_hw')]");
    public SelenideElement sectionAutoLink = $x("//span[contains(text(),'Авто')]");
    public SelenideElement sectionProducts = $x("//span[contains(text(),'Про')]");
    public SelenideElement tiresLink = $x("//a[text()='Шины']");
    public SelenideElement tireRxxField = $x("//a[@class='content_link__4oVIE']");
    public SelenideElement condensedMilkLink = $x("//a[contains(text(), 'Сгу')]");
}