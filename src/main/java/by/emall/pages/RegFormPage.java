package by.emall.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class RegFormPage {

    public SelenideElement firstNameField = $x("//input[@autocomplete='given-name']");
    public SelenideElement lastNameField = $x("//input[@autocomplete='family-name']");
    public SelenideElement patronymicNameField = $x("//input[@autocomplete='additional-name']");
    public SelenideElement phoneNumberField = $x("//input[@autocomplete='tel']");
    public SelenideElement mailField = $x("//input[@autocomplete='email']");
    public SelenideElement passwordField = $x("//input[@id='_r_c_']");
    public SelenideElement rePasswordField = $x("//input[@id='_r_d_']");
    public SelenideElement userAgreementCheckBox = $x("//span[contains(text(), ') и')]/parent::div//i");
    public SelenideElement userDataCheckBox = $x("//span[contains(text(), ') с')]/parent::div//i");
    public SelenideElement followDownButton = $x("//button[contains(@class, 'scroll_to_bottom')]");
    public SelenideElement checkAllCheckBox = $x("//label[contains(@class, 'checkbox__PbQ_G')]//i");
    public SelenideElement agreeButton = $x("//div[contains(@class, 'YqG')]/button[2]");
    public SelenideElement nextButton = $x("//button[contains(@class, 'jx6SQ')]");
    public SelenideElement awaitCodeTitle = $x("//h1[@class='wrapper_title__hxKZS']");
}