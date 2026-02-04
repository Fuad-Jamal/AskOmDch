package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AccountPage {

    private WebDriver driver;
    private By loginInput = By.id("username");
    private By passwordInput = By.id("password");
    private By loginButton = By.name("login");

    private By regName = By.id("reg_username");
    private By regEmail = By.id("reg_email");
    private By regPassword = By.id("reg_password");
    private By regButton = By.name("register");

    public AccountPage(WebDriver driver){
        this.driver = driver;
    }
    public void loginOption(String username, String password){
        driver.findElement(loginInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
    }
    public DashBoardPage goToDashboard(){
        driver.findElement(loginButton).click();
        return new DashBoardPage(driver);
    }
    public void registerOption(String username, String email, String password){
        driver.findElement(regName).sendKeys(username);
        driver.findElement(regEmail).sendKeys(email);
        driver.findElement(regPassword).sendKeys(password);
    }
    public RegisterPage goToRegister(){
        driver.findElement(regButton).click();
        return new RegisterPage(driver);
    }
}
