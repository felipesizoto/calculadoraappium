

import io.appium.java_client.AppiumBy;
import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.AndroidMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;
    
    private final String sauceURL = "https://oauth-fsizoto-52589:6f49c0fb-f42b-41dd-b647-62c62ef63c6e@ondemand.us-west-1.saucelabs.com:443/wd/hub";

    @BeforeEach
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        
        // Configurações do dispositivo Sauce Labs
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "9.0"); // ou outro Android disponível
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Samsung Galaxy S9 FHD GoogleAPI Emulator");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:deviceOrientation", "portrait");
        
        // Configurações do app Calculadora
        caps.setCapability(AndroidMobileCapabilityType.APP_PACKAGE, "com.google.android.calculator");
        caps.setCapability(AndroidMobileCapabilityType.APP_ACTIVITY, "com.android.calculator2.Calculator");
        caps.setCapability(MobileCapabilityType.NO_RESET, true); // mantém o app instalado
        
        // Conecta no Sauce Labs
        driver = new AndroidDriver(new URL(sauceURL), caps);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
