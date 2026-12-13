import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import io.qameta.allure.selenide.LogType;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import static com.codeborne.selenide.Browsers.CHROME;
import static com.codeborne.selenide.Selenide.*;

public class BaseTest {

    private final ResourceBundle bundle = ResourceBundle.getBundle("test_framework");
    private final String URL = bundle.getString("path_to_url");

    @BeforeClass
    @Parameters({"startType", "browser", "version"})
    public void start(@Optional("local") String startType,
                      @Optional("browser") String browser,
                      @Optional("version") String version) {
        if (startType.equals("local")) {
            startLocal();
        } else if (startType.equals("selenoid")) {
            startSelenoid(browser, version);
        }
    }

    @BeforeMethod
    public void goToUrl() {
        open(URL);
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption(
                "prefs",
                Map.of(
                        "profile.password_manager_leak_detection", false,
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false
                )
        );
        Configuration.browserCapabilities = options;
    }

    @AfterMethod
    public void clearData() {
        clearBrowserLocalStorage();
        clearBrowserCookies();
    }

    public static void startLocal() {
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                .enableLogs(LogType.BROWSER, Level.ALL));
        Configuration.browser = CHROME;
        Configuration.browserSize = "1920x1080";
        Configuration.browserCapabilities.setCapability("webSocketUrl", true);
    }

    public static void startSelenoid(String browser, String version) {
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                .enableLogs(LogType.BROWSER, Level.ALL));
        Configuration.browserSize = "1920x1080";
        Configuration.remote = "http://localhost:4444/wd/hub";
        Configuration.browser = browser;
        Map<String, Boolean> options = new HashMap<>();
        options.put("enableVNC", true);
        options.put("enableVideo", false);
        options.put("enableLog", true);
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(browser);
        capabilities.setVersion(version);
        capabilities.setCapability("selenoid:options", options);
        Configuration.browserCapabilities = capabilities;
    }
}