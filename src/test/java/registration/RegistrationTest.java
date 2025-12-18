package registration;

import org.testng.annotations.Test;
import pages.AccountPage;
import pages.RegisterPage;

import static org.testng.Assert.assertEquals;

public class RegistrationTest extends base.BaseTest {

    @Test
    public void registerProcess(){
        AccountPage reg = homePage.goToAccountPage();
        reg.registerOption("bombo","bombo@gmail.com", "Bombo1234");
        assertEquals(reg.goToRegister().getDashBoardText(),"Dashboard", "User is not registered");
    }
}
