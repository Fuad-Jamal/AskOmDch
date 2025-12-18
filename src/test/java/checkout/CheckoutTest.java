package checkout;

import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.CompleteOrderPage;
import pages.WomenPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class CheckoutTest extends base.BaseTest {

    @Test
    public void checkoutTest(){
        WomenPage user = homePage.goToWomenPage();
        user.addToCart();
        user.hoverIcon();
        CheckoutPage user1 = user.goToCheckout();
        user1.billingDetails("colode","pyeeri", "thegym","770","dubai","00077","0555555555","pyeeri@colode.thegym");
        CompleteOrderPage user2 = user1.setPlaceOrder();
//        assertTrue(user2.getOrderDetails().contains("Thank you. Your order has been received."),"Order not completed");

    }

}
