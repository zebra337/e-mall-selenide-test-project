package by.emall.steps;

import org.openqa.selenium.By;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class RegFormSteps {

    public void setFirstName() {
        $(By.xpath("//input[@autocomplete='given-name']")).setValue("Sasha");
    }
    public void setLastName() {
        $(By.xpath("//input[@autocomplete='family-name']")).setValue("Sashin");
    }
    public void setPatronymicName() {
        $(By.xpath("//input[@autocomplete='additional-name']")).setValue("Sashevich");
    }
    public void setPhoneNumber() {
        $(By.xpath("//input[@autocomplete='tel']")).setValue("259999999");
    }
    public void setMail() {
        $(By.xpath("//input[@autocomplete='email']")).setValue("aa@aa.aa");
    }
    public void setPassword() {
        $(By.xpath("//input[@id='_r_c_']")).setValue("As000000");
    }
    public void setRePassword() {
        $(By.xpath("//input[@id='_r_d_']")).setValue("As000000");
    }
    public void checkConfirmСonsents() {
        $(By.xpath("//span[contains(text(), ') и')]/parent::div//i")).click();
        $(By.xpath("//span[contains(text(), ') с')]/parent::div//i")).click();
    }
    public void clickFollowDownButton() {
        $(By.xpath("//button[contains(@class, 'scroll_to_bottom')]")).click();
    }
    public void checkAllConfirmСonsents() {
        $(By.xpath("//label[contains(@class, 'checkbox__PbQ_G')]//i")).click();
    }
    public void clickAgreeButton() {
        $(By.xpath("//div[@class='policy-consent_actions___YqG_']/button[2]")).click();
    }
    public void clickNextButton() {
        $(By.xpath("//button[contains(@class, 'btn_btn__jx6SQ')]")).click();
    }
    public void verifyWrapperTitle() {
        $(By.xpath("//h1[@class='wrapper_title__hxKZS']")).shouldHave(text("Введите код"));
    }
}