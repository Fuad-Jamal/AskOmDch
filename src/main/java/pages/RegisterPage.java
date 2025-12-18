package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;
    private By dashBoard = By.linkText("Dashboard");

    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }
    public String getDashBoardText(){
        return driver.findElement(dashBoard).getText();
    }

}
