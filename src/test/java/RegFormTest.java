import by.emall.models.TestData;
import by.emall.steps.MainPageSteps;
import by.emall.steps.RegFormSteps;
import by.emall.utils.JsonReader;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Feature(value = "Registration form")
public class RegFormTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    RegFormSteps regFormSteps = new RegFormSteps();

    @Story(value = "Filling of the registration form")
    @Test(description = "Positive filling of registration form", dataProvider = "regData", dataProviderClass = JsonReader.class)
    public void positiveFillingOfRegFormTest(TestData testData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.goToLoginPage();
        mainPageSteps.goToRegistrationPage();
        regFormSteps.setFirstName(testData.getRegData().getFirstName());
        regFormSteps.setLastName(testData.getRegData().getLastName());
        regFormSteps.setPatronymicName(testData.getRegData().getPatronymicName());
        regFormSteps.setPhoneNumber(testData.getRegData().getPhoneNumber());
        regFormSteps.setMail(testData.getRegData().getMail());
        regFormSteps.setPassword(testData.getRegData().getPassword());
        regFormSteps.setRePassword(testData.getRegData().getRePassword());
        regFormSteps.checkConfirmConsents();
        regFormSteps.clickFollowDownButton();
        regFormSteps.checkAllConfirmConsents();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        regFormSteps.verifyWrapperTitle(testData.getRegData().getWrapperTitle());
    }
}