package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

    WebDriver driver;

    WebElement usernameInput = driver.findElement(By.id("user-name"));
    WebElement passwordInput = driver.findElement(By.id("password"));
    WebElement loginButton = driver.findElement(By.id("login-button"));



    public WebDriver loginPage(){
        return new LoginPage(driver);
    }


}
