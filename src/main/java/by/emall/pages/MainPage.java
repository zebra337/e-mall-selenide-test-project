package by.emall.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {

    public SelenideElement closeCookiesButton = $x("//button[contains(@class, 'colour_white__FyCpn')]");
    public SelenideElement closeHiButton = $x("//button[contains(@class, 'KB1 banner_button')]");
    public SelenideElement confirmButton = $x("//button[contains(@class, 'content_confirm_button')]");

    public SelenideElement logInPic = $x("//a[contains(@href, 'login')]");
    public SelenideElement registrationButton = $x("//button[contains(@class, 'white')]");


    public SelenideElement catalogButton = $x("//button[@class='catalog_button__yhaM7']");
    public SelenideElement showAllButton = $x("//div[text()='Показать все']");
    public SelenideElement nextPageButton = $x("//div[@class='pagination_label__336yO']");
    public SelenideElement sectionAutoLink = $x("//span[contains(text(),'Авто')]");

    public SelenideElement tiresLink = $x("//a[text()='Шины']");
    public SelenideElement r18Button = $x("//a[text()='Летние R18']");

    public ElementsCollection productNamesText = $$x("//a[@class='vertical_title__FM_Ud']");
}