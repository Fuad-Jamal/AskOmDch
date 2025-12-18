package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private By placeOrder = By.id("place_order");
    private By firstName = By.id("billing_first_name");
    private By lastName = By.id("billing_last_name");
    private By company = By.id("billing_company");
    private By address = By.id("billing_address_1");
    private By city = By.id("billing_city");
    private By postcode = By.id("billing_postcode");
    private By phone = By.id("billing_phone");
    private By email = By.id("billing_email");

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }
    public void billingDetails(String fName, String lName, String comp, String addr, String cty, String pcode, String phn, String mail){
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(company).sendKeys(comp);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(city).sendKeys(cty);
        driver.findElement(postcode).sendKeys(pcode);
        driver.findElement(phone).sendKeys(phn);
        driver.findElement(email).sendKeys(mail);
    }
    public CompleteOrderPage setPlaceOrder(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.elementToBeClickable(placeOrder));
        driver.findElement(placeOrder).click();
        return new CompleteOrderPage(driver);
    }

}
