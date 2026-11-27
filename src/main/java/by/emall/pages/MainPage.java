package by.emall.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

    public SelenideElement closeCookiesButton = $(By.xpath("//button[contains(@class, 'colour_white__FyCpn')]"));
    public SelenideElement closeHiButton = $(By.xpath("//button[contains(@class, 'KB1 banner_button')]"));
    public SelenideElement confirmButton = $(By.xpath("//button[contains(@class, 'content_confirm_button')]"));

    public SelenideElement logInPic = $(By.xpath("//a[@href='https://emall.by/login?backurl=/']/i"));

    public SelenideElement registrationButton = $(By.xpath("//button[contains(@class, 'btn_btn_colour_white')]"));
}
