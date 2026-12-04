import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class SortingOfGoodsTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();

    @Description("Sorting summer tires by size (R18/R20/R22).")
    @Test(dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortingBySizeOfTires(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.openCatalog();
        mainPageSteps.goToAutoGoods();
        mainPageSteps.goToAllTires();
        mainPageSteps.showAllSortingPosition();
        mainPageSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        mainPageSteps.verifyCorrectSorting(testData.getSizeOfTireData().getSizeName());
    }
}