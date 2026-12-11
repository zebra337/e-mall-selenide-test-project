import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class SortOfGoodsTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsSteps productsSteps = new ProductsSteps();

    @Description("Sorting summer tires by size (R18/R20/R22) using names of products.")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingName(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatAutoGoods();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdName(testData.getSizeOfTireData().getSizeInName());
    }

    @Description("Sorting summer tires by size (R18/R20/R22) using cards of products.")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingProdCard(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatAutoGoods();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdCard(testData.getSizeOfTireData().getSizeInProdCart());
    }

    @Description("Sorting condensed milk by price in ascending order.")
    @Test()
    public void sortByPriceAsc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeConfirmPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseAscPrice();
        productsSteps.verifySortByPriceAsc();
    }

    @Description("Sorting condensed milk by price in descending order.")
    @Test()
    public void sortByPriceDesc() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsSteps.goToCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeConfirmPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseDescPrice();
        productsSteps.verifySortByPriceDesc();
    }
}