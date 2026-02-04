package cart;

import org.testng.annotations.Test;
import pages.AccessoryPage;

import static org.testng.Assert.assertTrue;

public class CartTest extends base.BaseTest {

    @Test
    public void cartTest(){
        AccessoryPage accessory = homePage.goToAccessories();
        accessory.addToCart();
        assertTrue(accessory.viewCart().contains("View cart"), "Cart text is incorrect");
    }

}
