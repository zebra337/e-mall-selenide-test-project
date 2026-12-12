package by.emall.steps;

import by.emall.pages.RegFormPage;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.text;

public class RegFormSteps {

    RegFormPage regFormPage = new RegFormPage();

    @Step("Enter first name.")
    public void setFirstName(String firstName) {
        regFormPage.firstNameField.setValue(firstName);
    }

    @Step("Enter last name.")
    public void setLastName(String lastName) {
        regFormPage.lastNameField.setValue(lastName);
    }

    @Step("Enter patronymic name.")
    public void setPatronymicName(String patronymicName) {
        regFormPage.patronymicNameField.setValue(patronymicName);
    }

    @Step("Enter phone number.")
    public void setPhoneNumber(String phoneNumber) {
        regFormPage.phoneNumberField.setValue(phoneNumber);
    }

    @Step("Enter e-mail.")
    public void setMail(String mail) {
        regFormPage.mailField.setValue(mail);
    }

    @Step("Enter password.")
    public void setPassword(String password) {
        regFormPage.passwordField.setValue(password);
    }

    @Step("Enter password again.")
    public void setRePassword(String rePassword) {
        regFormPage.rePasswordField.setValue(rePassword);
    }

    @Step("Check confirm consents.")
    public void checkConfirmConsents() {
        regFormPage.userAgreementCheckBox.click();
        regFormPage.userDataCheckBox.click();
    }

    @Step("Click follow down button.")
    public void clickFollowDownButton() {
        regFormPage.followDownButton.click();
    }

    @Step("Check all confirm consents.")
    public void checkAllConfirmConsents() {
        regFormPage.checkAllCheckBox.click();
    }

    @Step("Click agree button.")
    public void clickAgreeButton() {
        regFormPage.agreeButton.click();
    }

    @Step("Click next button.")
    public void clickNextButton() {
        regFormPage.nextButton.click();
    }

    @Step("Verify wrapper title.")
    public void verifyWrapperTitle(String wrapperTitle) {
        regFormPage.awaitCodeTitle.shouldHave(text(wrapperTitle));
    }
}