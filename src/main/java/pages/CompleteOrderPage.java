package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CompleteOrderPage {

    private WebDriver driver;
    private By details = By.cssSelector(".woocommerce-notice woocommerce-notice--success woocommerce-thankyou-order-received");

    public CompleteOrderPage(WebDriver driver){
        this.driver = driver;
    }
    public String getOrderDetails(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(details));
        return driver.findElement(details).getText();
    }

}
