package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class LoginPage {
    WebDriver driver;
    WaitUtils wait;

    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginBtn).isEnabled();
    }

    public void login(String user, String pass) {
        wait.waitForElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        wait.clickWhenReady(loginBtn);
    }
}
