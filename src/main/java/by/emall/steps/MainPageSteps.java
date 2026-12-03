package by.emall.steps;

import by.emall.pages.MainPage;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;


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
    public void openCatalog() {
        mainPage.catalogButton.click();
    }
    public void showAllSortingPosition() {
        mainPage.showAllButton.click();
    }
    public void goToNextPage() {
        if (mainPage.nextPageButton.isDisplayed()) {
            mainPage.nextPageButton.click();
        }
    }
    public void goToAutoGoods() {
        mainPage.sectionAutoLink.hover();
    }
    public void goToAllTires() {
        mainPage.tiresLink.click();
    }
    public void chooseR18Size() {
        mainPage.r18Button.click();
    }
    public void verifyCorrectSorting() {
        do {
            String firstNameBefore = mainPage.productNamesText.first().text();
            mainPage.productNamesText.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
            for (SelenideElement nameOfProduct : mainPage.productNamesText) {
                nameOfProduct.shouldHave(matchText("\\d{3}\\s*/\\s*\\d{2}\\s*R18"));
            }
            goToNextPage();
        } while (mainPage.nextPageButton.isDisplayed());
    }
}