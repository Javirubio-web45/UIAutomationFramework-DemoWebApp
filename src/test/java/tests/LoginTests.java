package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests {

    @Test (dataProvider = "loginData")
    public void validateLogin(String user, String message, boolean shouldSucceed){
        LoginPage.login(user, password);
        if(shouldSucceed){
            Assert.assertEquals(ProductsPage.getSpanTitle(), "message");
            ProductsPage.logout();
        }
        else {
            Assert.assertEquals(LoginPage.getFlashMessage(), "message");
        }

    }

    @DataProvider
    public Object [][] loginData(){
        return new Object[][]{
                {"standard_user", "mesagge", true },
                {"locked_out_user", "message", false},
                {"problem_user", "message", false},
                {"performance_glitch_user", "message", true},
                {"error_user", "message", false},
                {"visual_user", "message", true}
        };
    }
}
