package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class HandlingStaticDropdowns {

    @Test
    public void demoDropdowns() throws InterruptedException {
        System.setProperty("webdriver.firfox.driver","/Users/saileshdash/Desktop/Selenium/geckodriver");

        //FirefoxOptions options = new FirefoxOptions();
        WebDriver driver=new FirefoxDriver();
        //options.addPreference("permissions.default.geo", 2);
        driver.navigate().to("https://practice.expandtesting.com/");
        System.out.println("current URL is " +driver.getCurrentUrl());
        WebElement dropdown_Element=driver.findElement(By.xpath("//a[@id='examples-dropdown']"));
        Thread.sleep(5000);
        Select select= new Select(dropdown_Element);
        List<WebElement> options = select.getOptions();
        System.out.println("Available options in the dropdown:");
        for (WebElement option : options) {
            System.out.println(option.getText());
        }









    }
}
