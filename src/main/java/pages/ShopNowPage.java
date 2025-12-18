package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ShopNowPage {

    private WebDriver driver;
    private By search = By.id("woocommerce-product-search-field-0");
    private By searchButton = By.cssSelector("button[value='Search']");

    public ShopNowPage(WebDriver driver){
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
    public String getHoverText(){
        return driver.findElement(By.cssSelector(".button.wc-forward")).getText();
    }
    public void searchProduct(String product){
        driver.findElement(search).sendKeys(product);
    }
    public ProductPage clickSearch(){
        driver.findElement(searchButton).click();
        return new ProductPage(driver);
    }

}
