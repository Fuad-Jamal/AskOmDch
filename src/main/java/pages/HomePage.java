package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {

    private WebDriver driver;
    private By account = By.id("menu-item-1237");
    private By menPage = By.id("menu-item-1228");
    private By accessories = By.id("menu-item-1230");
    private By womenPage = By.id("menu-item-1229");


    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    public AccountPage goToAccountPage(){
        driver.findElement(account).click();
        return new AccountPage(driver);
    }
    public void links(String link){
        List<WebElement> links = driver.findElements(By.linkText(link));
        links.getFirst().click();
    }
    public ShopNowPage goToShopNow(){
        links("SHOP NOW");
        return new ShopNowPage(driver);
    }
    public MenPage goToMenPage(){
        driver.findElement(menPage).click();
        return new MenPage(driver);
    }
    public AccessoryPage goToAccessories(){
        driver.findElement(accessories).click();
        return new AccessoryPage(driver);
    }
    public WomenPage goToWomenPage(){
        driver.findElement(womenPage).click();
        return new WomenPage(driver);
    }

}
