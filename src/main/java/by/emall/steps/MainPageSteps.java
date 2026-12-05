package by.emall.steps;

import by.emall.pages.MainPage;
import by.emall.pages.ProductsPage;

public class MainPageSteps {

    MainPage mainPage = new MainPage();
    ProductsPage productsPage = new ProductsPage();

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
    public void openCatalog() {
        mainPage.catalogButton.click();
    }
}