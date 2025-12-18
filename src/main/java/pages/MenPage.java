package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class MenPage {

    private WebDriver driver;
    private By dropdown = By.id("product_cat");

    public MenPage(WebDriver driver){
        this.driver = driver;
    }


    public void selectIndex(int index){
        new Select(driver.findElement(dropdown)).selectByIndex(index);
    }
    public void chooseOption(){
        new Select(driver.findElement(dropdown)).getFirstSelectedOption().getText();
    }

}
