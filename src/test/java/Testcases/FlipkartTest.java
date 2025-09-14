package Testcases;

import java.net.URL;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class FlipkartTest {

    @Test
    public void runOnSauceLabs() throws Exception {

        String sauceUserName = "oauth-guptanishith1605-1feff";
        String sauceAccessKey = "8bfd7258-74f7-40ec-aced-19d3b622cd46";

        String sauceURL = "https://" + sauceUserName + ":" + sauceAccessKey
                + "@ondemand.eu-central-1.saucelabs.com/wd/hub";

        // Desired capabilities
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", "chrome");
        caps.setCapability("platformName", "Windows 11");
        caps.setCapability("browserVersion", "latest");

        // Sauce Lab specific options
        HashMap<String, Object> sauceOptions = new HashMap<>();
        sauceOptions.put("name", "Flipkart Test");
        sauceOptions.put("build", "Build-102");

        caps.setCapability("sauce:options", sauceOptions);

        // Start remote driver
        WebDriver driver = new RemoteWebDriver(new URL(sauceURL), caps);

        // Open website and perform actions
        driver.get("https://www.flipkart.com/");

        driver.findElement(By.name("q")).sendKeys("mobiles");  // Simpler locator

        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
    }
}
