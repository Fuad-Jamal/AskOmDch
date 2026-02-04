package dropdown;

import org.testng.annotations.Test;
import pages.MenPage;

public class DropdownTest extends base.BaseTest {

    @Test
    public void dropdownTest(){
        MenPage men = homePage.goToMenPage();
        men.selectIndex(3);
        men.chooseOption();
    }

}
