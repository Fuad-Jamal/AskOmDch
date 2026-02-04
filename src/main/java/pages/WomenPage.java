package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WomenPage {

    private WebDriver driver;

    public WomenPage(WebDriver driver){
        this.driver = driver;
    }

    public void addToCart(){
        List<WebElement> add = driver.findElements(By.linkText("ADD TO CART"));
        add.get(0).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.linkText("View cart")));
    }
    public void hoverIcon(){
        WebElement icon = driver.findElement(By.cssSelector(".ast-cart-menu-wrap"));
        Actions action = new Actions(driver);
        action.moveToElement(icon).perform();
    }
    public CheckoutPage goToCheckout(){
        driver.findElement(By.linkText("CHECKOUT")).click();
        return new CheckoutPage(driver);
    }

}
