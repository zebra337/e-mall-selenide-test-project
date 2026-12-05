import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsPageSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class SortingOfGoodsTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    ProductsPageSteps productsPageSteps = new ProductsPageSteps();

    @Description("Sorting summer tires by size (R18/R20/R22).")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortingBySizeOfTiresUsingName(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToAutoGoods();
        productsPageSteps.goToAllTires();
        productsPageSteps.showAllSortingPosition();
        productsPageSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsPageSteps.verifyCorrectSortingInProdName(testData.getSizeOfTireData().getSizeInName());
    }

    @Description("Sorting summer tires by size (R18/R20/R22).")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortingBySizeOfTiresUsingProdCard(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        productsPageSteps.goToAutoGoods();
        productsPageSteps.goToAllTires();
        productsPageSteps.showAllSortingPosition();
        productsPageSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsPageSteps.verifyCorrectSortingInProdCard(testData.getSizeOfTireData().getSizeInProdCart());
    }
}