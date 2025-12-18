package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    private WebDriver driver;
    private By description = By.id("tab-title-description");

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }
    public String getDescriptionText(){
        return driver.findElement(description).getText();
    }

}
