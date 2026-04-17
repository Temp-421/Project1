package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class DashboardPage {
    WebDriver driver;
    WaitUtils wait;

    By adminTab = By.xpath("//span[text()='Admin']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public boolean isDashboardLoaded() {
        return driver.getCurrentUrl().contains("dashboard");
    }

    public void goToAdmin() {
        wait.clickWhenReady(adminTab);
    }
}
