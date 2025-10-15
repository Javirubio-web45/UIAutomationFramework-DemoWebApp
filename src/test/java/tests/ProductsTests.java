package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class ProductsTests {

    @BeforeTest
    public void login(){
        LoginPage.login(user, pass);
    }

    @Test(priority = 1)
    public void addAndRemoveProducts(){
        ProductsPage.addAllItems();
        Assert.assertEquals(ProductsPage.getCartItemsQty(), "6");
        ProductsPage.removeAllItems();
        Assert.assertEquals(ProductsPage.getCartItemsQty(), "");
        ProductsPage.logout();
    }

}
