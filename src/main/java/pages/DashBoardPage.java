package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoardPage {

    private WebDriver driver;
    private By dashBoard = By.linkText("Dashboard");

    public DashBoardPage(WebDriver driver){
        this.driver = driver;
    }
    public String getDashBoardText(){
        return driver.findElement(dashBoard).getText();
    }

}
