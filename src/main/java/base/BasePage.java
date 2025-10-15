package base;


import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasePage {
    private static WebDriver driver;

    @BeforeMethod
    public static void setup(){
        driver = DriverFactory.chooseBrowser("chrome").setBrowser();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod
    public static void teardown(){
        if(driver != null){
            driver.quit();
        }
    }

}
