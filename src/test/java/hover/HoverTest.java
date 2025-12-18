package hover;

import org.testng.annotations.Test;
import pages.ShopNowPage;

import static org.testng.Assert.assertEquals;

public class HoverTest extends base.BaseTest {

    @Test
    public void hoverTest(){
        ShopNowPage store = homePage.goToShopNow();
        store.addToCart();
        store.hoverIcon();
        assertEquals(store.getHoverText(), "VIEW CART", "Hover text is incorrect");
    }

}
