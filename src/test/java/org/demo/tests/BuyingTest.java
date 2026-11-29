package org.demo.tests;

import org.testng.annotations.Test;
import org.demo.data.TestData;

public class BuyingTest extends BaseTest {
    String[] productNames = TestData.PRODUCT_NAMES;

    @Test
    public void testBuyingProcess() {
        for (String productName : productNames) {
            System.out.println("Adding product to cart: " + productName);
            productPage.addProductToCart(productName);
        }
        productPage.clickShoppingCarIcon();
    }
}
