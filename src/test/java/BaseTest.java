import com.codeborne.selenide.Configuration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import static com.codeborne.selenide.Browsers.CHROME;
import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    @BeforeClass
    public void start() {
        Configuration.browser = CHROME;
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities.setCapability("webSocketUrl", true);
    }

    @BeforeMethod
    public void goToUrl() {
        open("https://emall.by/");
    }
}
