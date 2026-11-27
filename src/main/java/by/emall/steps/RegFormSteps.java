package by.emall.steps;

import by.emall.pages.RegFormPage;
import static com.codeborne.selenide.Condition.text;

public class RegFormSteps {

    RegFormPage regFormPage = new RegFormPage();

    public void setFirstName(String firstName) {
        regFormPage.firstNameField.setValue(firstName);
    }
    public void setLastName(String lastName) {
        regFormPage.lastNameField.setValue(lastName);
    }
    public void setPatronymicName(String patronymicName) {
        regFormPage.patronymicNameField.setValue(patronymicName);
    }
    public void setPhoneNumber(String phoneNumber) {
        regFormPage.phoneNumberField.setValue(phoneNumber);
    }
    public void setMail(String mail) {
        regFormPage.mailField.setValue(mail);
    }
    public void setPassword(String password) {
        regFormPage.passwordField.setValue(password);
    }
    public void setRePassword(String rePassword) {
        regFormPage.rePasswordField.setValue(rePassword);
    }
    public void checkConfirmСonsents() {
        regFormPage.userAgreementCheckBox.click();
        regFormPage.userDataCheckBox.click();
    }
    public void clickFollowDownButton() {
        regFormPage.followDownButton.click();
    }
    public void checkAllConfirmСonsents() {
        regFormPage.checkAllCheckBox.click();
    }
    public void clickAgreeButton() {
        regFormPage.agreeButton.click();
    }
    public void clickNextButton() {
        regFormPage.nextButton.click();
    }
    public void verifyWrapperTitle(String wrapperTitle) {
        regFormPage.awaitCodeTitle.shouldHave(text(wrapperTitle));
    }
}