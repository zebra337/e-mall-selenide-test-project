import by.emall.models.RegData;
import by.emall.utils.JsonReader;
import by.emall.steps.MainPageSteps;
import by.emall.steps.RegFormSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class RegFormTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    RegFormSteps regFormSteps = new RegFormSteps();

    @Description("Positive filling of registration form test.")
    @Test(enabled = true, dataProvider = "regData", dataProviderClass = JsonReader.class)
    public void PositiveFillingOfRegFormTest(RegData regData) {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.goToLoginPage();
        mainPageSteps.goToRegistrationPage();
        regFormSteps.setFirstName(regData.getFirstName());
        regFormSteps.setLastName(regData.getLastName());
        regFormSteps.setPatronymicName(regData.getPatronymicName());
        regFormSteps.setPhoneNumber(regData.getPhoneNumber());
        regFormSteps.setMail(regData.getMail());
        regFormSteps.setPassword(regData.getPassword());
        regFormSteps.setRePassword(regData.getRePassword());
        regFormSteps.checkConfirmСonsents();
        regFormSteps.clickFollowDownButton();
        regFormSteps.checkAllConfirmСonsents();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        regFormSteps.verifyWrapperTitle(regData.getWrapperTitle());
    }
}