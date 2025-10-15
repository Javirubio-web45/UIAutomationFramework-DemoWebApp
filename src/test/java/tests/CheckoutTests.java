package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class CheckoutTests {

    @BeforeTest
    public void login(){
        LoginPage.login(user, pass);
    }

    @Test
    public void successfulCheckout(){
        ProductsPage.clickOnCartButton();
        CartPage.clickOnCheckoutButton();
        CheckoutStepOnePage.fillForm();
        CheckoutStepOnePage.clickOnContinueButton();
        CheckoutStepTwoPage.clickOnFinishButton();
        Assert.assertEquals(CheckoutCompletePage.getCompleteHeader, "Thank you for your order!");
        CheckoutCompletePage.clickOnBackHomeButton();
        ProductsPage.logout();
    }

}
