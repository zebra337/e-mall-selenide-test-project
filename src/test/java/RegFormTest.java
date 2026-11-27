import by.emall.steps.MainPageSteps;
import by.emall.steps.RegFormSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class RegFormTest extends BaseTest {

    MainPageSteps mainPageSteps = new MainPageSteps();
    RegFormSteps regFormSteps = new RegFormSteps();

    @Description("Positive filling of registration form test.")
    @Test
    public void PositiveFillingOfRegFormTest() throws InterruptedException {
        mainPageSteps.closeExtraPopups();
        mainPageSteps.goToLoginPage();
        mainPageSteps.goToRegistrationPage();
        regFormSteps.setFirstName();
        regFormSteps.setLastName();
        regFormSteps.setPatronymicName();
        regFormSteps.setPhoneNumber();
        regFormSteps.setMail();
        regFormSteps.setPassword();
        regFormSteps.setRePassword();
        regFormSteps.checkConfirmСonsents();
        regFormSteps.clickFollowDownButton();
        Thread.sleep(1000);
        regFormSteps.checkAllConfirmСonsents();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        regFormSteps.verifyWrapperTitle();
    }
}