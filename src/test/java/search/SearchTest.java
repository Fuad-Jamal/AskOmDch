package search;

import org.testng.annotations.Test;
import pages.ShopNowPage;

import static org.testng.Assert.assertEquals;

public class SearchTest extends base.BaseTest {

    @Test
    public void searchTest(){
        ShopNowPage store = homePage.goToShopNow();
        store.searchProduct("anchor");
        assertEquals(store.clickSearch().getDescriptionText(), "Description", "Search result is incorrect");
    }

}
