package by.emall.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;

public class RegFormPage {

    public SelenideElement firstNameField = $(By.xpath("//input[@autocomplete='given-name']"));
    public SelenideElement lastNameField = $(By.xpath("//input[@autocomplete='family-name']"));
    public SelenideElement patronymicNameField = $(By.xpath("//input[@autocomplete='additional-name']"));
    public SelenideElement phoneNumberField = $(By.xpath("//input[@autocomplete='tel']"));
    public SelenideElement mailField = $(By.xpath("//input[@autocomplete='email']"));
    public SelenideElement passwordField = $(By.xpath("//input[@id='_r_c_']"));
    public SelenideElement rePasswordField = $(By.xpath("//input[@id='_r_d_']"));
    public SelenideElement userAgreementCheckBox = $(By.xpath("//span[contains(text(), ') и')]/parent::div//i"));
    public SelenideElement userDataCheckBox = $(By.xpath("//span[contains(text(), ') с')]/parent::div//i"));
    public SelenideElement followDownButton = $(By.xpath("//button[contains(@class, 'scroll_to_bottom')]"));
    public SelenideElement checkAllCheckBox = $(By.xpath("//label[contains(@class, 'checkbox__PbQ_G')]//i"));
    public SelenideElement agreeButton = $(By.xpath("//div[@class='policy-consent_actions___YqG_']/button[2]"));
    public SelenideElement nextButton = $(By.xpath("//button[contains(@class, 'btn_btn__jx6SQ')]"));
    public SelenideElement awaitCodeTitle = $(By.xpath("//h1[@class='wrapper_title__hxKZS']"));
}
