package by.emall.steps;

import by.emall.pages.MainPage;
import by.emall.utils.FullDownloadPage;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;

public class MainPageSteps {

    MainPage mainPage = new MainPage();
    FullDownloadPage fullDownloadPage = new FullDownloadPage();

    @Step("Close cookies and welcome pop-ups.")
    public void closeExtraPopups() {
        mainPage.closeCookiesButton.click();
        mainPage.closeCookiesButton.click();
        mainPage.closeHiButton.click();
    }

    @Step("Close advertise-info pop-up.")
    public void closeAdvInfoPopup() {
        mainPage.confirmButton.shouldBe(visible).click();
    }

    @Step("Go to login page.")
    public void goToLoginPage() {
        mainPage.logInPic.click();
    }

    @Step("Go to Cart.")
    public void goToCartPage() {
        mainPage.cartPic.click();
        fullDownloadPage.fullDownload();
    }

    @Step("Go to registration page.")
    public void goToRegistrationPage() {
        mainPage.registrationButton.click();
    }

    @Step("Open catalog.")
    public void openCatalog() {
        mainPage.catalogButton.click();
    }
}