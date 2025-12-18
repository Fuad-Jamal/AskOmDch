package login;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AccountPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {
@Test
    public void loginTest(){
    AccountPage login = homePage.goToAccountPage();
    login.loginOption("kaching","2HWhqSPu68N6bHr");
//    String title = login.goToDashboard().get
    assertEquals(login.goToDashboard().getDashBoardText(),"Dashboard", "User is not logged in");
}
}
