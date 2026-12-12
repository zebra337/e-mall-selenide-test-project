package by.emall.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {

    public SelenideElement closeCookiesButton = $x("//button[contains(@class, 'colour_white__FyCpn')]");
    public SelenideElement closeHiButton = $x("//button[contains(@class, 'KB1 banner_button')]");
    public SelenideElement confirmButton = $x("//button[contains(@class, 'confirm_button')]");
    public SelenideElement logInPic = $x("//a[contains(@href, 'login')]");
    public SelenideElement cartPic = $x("//a[contains(@href, 'cart')]");
    public SelenideElement registrationButton = $x("//button[contains(@class, 'white')]");
    public SelenideElement catalogButton = $x("//button[@class='catalog_button__yhaM7']");
}