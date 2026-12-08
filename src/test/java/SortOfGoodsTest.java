import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsPageSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class SortOfGoodsTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsPageSteps productsPageSteps = new ProductsPageSteps();

    @Description("Sorting summer tires by size (R18/R20/R22) using names of products.")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingName(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToCatAutoGoods();
        productsPageSteps.goToPosAllTires();
        productsPageSteps.showAllSortingPosition();
        productsPageSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsPageSteps.verifyCorrectSortInProdName(testData.getSizeOfTireData().getSizeInName());
    }

    @Description("Sorting summer tires by size (R18/R20/R22) using cards of products.")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingProdCard(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToCatAutoGoods();
        productsPageSteps.goToPosAllTires();
        productsPageSteps.showAllSortingPosition();
        productsPageSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsPageSteps.verifyCorrectSortInProdCard(testData.getSizeOfTireData().getSizeInProdCart());
    }

    @Description("Sorting condensed milk by price in ascending order.")
    @Test()
    public void sortByPriceAsc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToCatGroceryProducts();
        productsPageSteps.goToPosCondensedMilk();
        mainPageSteps.closeConfirmPopup();
        productsPageSteps.clickSortButton();
        productsPageSteps.chooseAscPrice();
        productsPageSteps.verifySortByPriceAsc();
    }

    @Description("Sorting condensed milk by price in descending order.")
    @Test()
    public void sortByPriceDesc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToCatGroceryProducts();
        productsPageSteps.goToPosCondensedMilk();
        mainPageSteps.closeConfirmPopup();
        productsPageSteps.clickSortButton();
        productsPageSteps.chooseDescPrice();
        productsPageSteps.verifySortByPriceDesc();
    }
}