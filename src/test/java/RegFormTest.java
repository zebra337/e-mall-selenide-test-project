import by.emall.steps.MainPageSteps;
import by.emall.steps.RegFormSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class RegFormTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    RegFormSteps regFormSteps = new RegFormSteps();

    @Description("Positive filling of registration form test.")
    @Test
    public void PositiveFillingOfRegFormTest() {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.goToLoginPage();
        mainPageSteps.goToRegistrationPage();
        regFormSteps.setFirstName("Sasha");
        regFormSteps.setLastName("Sashin");
        regFormSteps.setPatronymicName("Sashevich");
        regFormSteps.setPhoneNumber("259999999");
        regFormSteps.setMail("aa@aa.aa");
        regFormSteps.setPassword("As000000");
        regFormSteps.setRePassword("As000000");
        regFormSteps.checkConfirmСonsents();
        regFormSteps.clickFollowDownButton();
        regFormSteps.checkAllConfirmСonsents();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        regFormSteps.verifyWrapperTitle("Введите код");
    }
}