package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AccessoryPage {

    private WebDriver driver;

    public AccessoryPage(WebDriver driver){
        this.driver = driver;
    }

    public void addToCart(){
        List<WebElement> add = driver.findElements(By.linkText("ADD TO CART"));
        add.getFirst().click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.linkText("View cart")));
    }
    public String viewCart(){
        return driver.findElement(By.linkText("View cart")).getText();
    }
}
