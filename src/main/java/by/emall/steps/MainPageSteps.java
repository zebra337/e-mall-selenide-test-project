package by.emall.steps;

import by.emall.pages.MainPage;

public class MainPageSteps {

    MainPage mainPage = new MainPage();

    public void closeExtraPopups() {
        mainPage.closeCookiesButton.click();
        mainPage.closeCookiesButton.click();
        mainPage.closeHiButton.click();
        mainPage.confirmButton.click();
    }
    public void goToLoginPage() {
        mainPage.logInPic.click();
    }
    public void goToRegistrationPage() {
        mainPage.registrationButton.click();
    }
}
