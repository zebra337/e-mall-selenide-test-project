package by.emall.steps;

import by.emall.pages.MainPage;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;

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
    public void chooseSizeOfTire(String sizeXPath) {
        $x(sizeXPath).click();
    }

    public void verifyCorrectSorting(String sizeName) {
        do {
            int a = 1;
            String firstNameBefore = mainPage.productNamesText.first().text();
            mainPage.productNamesText.first().shouldNotHave(text(firstNameBefore), Duration.ofSeconds(10));
            for (SelenideElement nameOfProduct : mainPage.productNamesText) {
                nameOfProduct.shouldHave(matchText(sizeName));
                System.out.println(a + nameOfProduct.getText());
                a++;
            }
            goToNextPage();
        } while (mainPage.nextPageButton.isDisplayed());
    }
}