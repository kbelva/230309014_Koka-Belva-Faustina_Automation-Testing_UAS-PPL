package com.praktikum.automation.testing.test;

import com.praktikum.automation.testing.pages.CartPage;
import com.praktikum.automation.testing.pages.ProductPage;
import com.praktikum.automation.testing.test.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCart() {

        ProductPage product = new ProductPage(driver);
        product.selectFirstProduct();
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();

        Assert.assertTrue(cart.hasProduct(), "Produk tidak muncul di cart");
    }
}