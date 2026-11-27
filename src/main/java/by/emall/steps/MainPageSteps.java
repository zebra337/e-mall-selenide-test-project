package by.emall.steps;

import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;

public class MainPageSteps {

    public void closeExtraPopups() {
        $(By.xpath("//button[contains(@class, 'colour_white__FyCpn')]")).click();
        $(By.xpath("//button[contains(@class, 'colour_white__FyCpn')]")).click();
        $(By.xpath("//button[contains(@class, 'KB1 banner_button')]")).click();
        $(By.xpath("//button[contains(@class, 'content_confirm_button')]")).click();
    }
    public void goToLoginPage() {
        $(By.xpath("//a[@href='https://emall.by/login?backurl=/']/i")).click();
    }
    public void goToRegistrationPage() {
        $(By.xpath("//button[contains(@class, 'btn_btn_colour_white')]")).click();
    }
}
