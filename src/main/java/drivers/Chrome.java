package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Chrome implements Browser{

    @Override
    public WebDriver setBrowser(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");

        return new ChromeDriver(options);
    }
}
