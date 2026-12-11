package by.emall.steps;

import by.emall.pages.MainPage;
import by.emall.utils.FullDownloadPage;

import static com.codeborne.selenide.Condition.visible;

public class MainPageSteps {

    MainPage mainPage = new MainPage();
    FullDownloadPage fullDownloadPage = new FullDownloadPage();

    public void closeExtraPopups() {
        mainPage.closeCookiesButton.click();
        mainPage.closeCookiesButton.click();
        mainPage.closeHiButton.click();
    }

    public void closeConfirmPopup() {
        mainPage.confirmButton.shouldBe(visible).click();
    }

    public void goToLoginPage() {
        mainPage.logInPic.click();
    }

    public void goToCartPage() {
        mainPage.cartPic.click();
        fullDownloadPage.fullDownload();
    }

    public void goToRegistrationPage() {
        mainPage.registrationButton.click();
    }

    public void openCatalog() {
        mainPage.catalogButton.click();
    }
}