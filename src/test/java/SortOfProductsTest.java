import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Feature(value = "Sorting")
public class SortOfProductsTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsSteps productsSteps = new ProductsSteps();

    @Story(value = "Sorting by products parameters")
    @Test(description = "Sorting summer tires by size (R18/R20/R22) using names of products", dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingName(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatAutoProducts();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdName(testData.getSizeOfTireData().getSizeInName());
    }

    @Story(value = "Sorting by products parameters")
    @Test(description = "Sorting summer tires by size (R18/R20/R22) using cards of products", dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingProdCard(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatAutoProducts();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdCard(testData.getSizeOfTireData().getSizeInProdCart());
    }

    @Story(value = "Sorting by filter button")
    @Test(description = "Sorting condensed milk by price in ascending order")
    public void sortByPriceAsc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeAdvInfoPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseAscPrice();
        productsSteps.verifySortByPriceAsc();
    }

    @Story(value = "Sorting by filter button")
    @Test(description = "Sorting condensed milk by price in descending order")
    public void sortByPriceDesc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeAdvInfoPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseDescPrice();
        productsSteps.verifySortByPriceDesc();
    }
}