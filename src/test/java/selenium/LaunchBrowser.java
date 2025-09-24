package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class LaunchBrowser {

    @Test
    public void launchBrowser(){
        System.setProperty("webdriver.firfox.driver","/Users/saileshdash/Desktop/Selenium/geckodriver");
        //System.setProperty("webdriver.chrome.driver","/Users/saileshdash/Desktop/Selenium/chrome-mac-x64/Google Chrome forTesting");
        WebDriver driver=new FirefoxDriver();
        //WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.co.in/");
        driver.getPageSource();
        driver.getTitle();
        driver.manage().window().maximize();



        driver.close();
        //driver.quit();
    }

}
