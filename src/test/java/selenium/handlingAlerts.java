package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.annotations.Test;

public class handlingAlerts {

    @Test
    public void demoAlerts(){
        System.setProperty("webdriver.firfox.driver","/Users/saileshdash/Desktop/Selenium/geckodriver");
        //WebDriver driver=new FirefoxDriver();
        //driver.navigate().to("https://spicejet.com/");
        FirefoxProfile profile = new FirefoxProfile();
        profile.setPreference("geo.enabled", true); // Enable geolocation
        profile.setPreference("geo.prompt.testing", true); // Enable testing mode for prompts
        profile.setPreference("geo.prompt.testing.allow", true); // Automatically allow prompts

        FirefoxOptions options = new FirefoxOptions();
        options.setProfile(profile);

        WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.spicejet.com/");


    }
}
