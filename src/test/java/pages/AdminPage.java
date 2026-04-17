package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;
import java.util.List;

public class AdminPage {
    WebDriver driver;
    WaitUtils wait;

    By jobMenu = By.xpath("//span[text()='Job ']");
    By jobTitles = By.xpath("//a[text()='Job Titles']");
    By rows = By.xpath("//div[@role='row']");
    By addBtn = By.xpath("//button[normalize-space()='Add']");
    By jobInput = By.xpath("//input[@class='oxd-input oxd-input--active']");
    By saveBtn = By.xpath("//button[normalize-space()='Save']");
    By profile = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logout = By.xpath("//a[text()='Logout']");

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public boolean isJobTitlesVisible() {
        wait.clickWhenReady(jobMenu);
        return wait.waitForElement(jobTitles).isDisplayed();
    }

    public void openJobTitles() {
        wait.clickWhenReady(jobTitles);
    }

    public void printJobs() {
        List<WebElement> jobs = driver.findElements(rows);
        for (WebElement job : jobs) {
            System.out.println(job.getText());
        }
    }

    public void addJob(String jobName) {
        wait.clickWhenReady(addBtn);
        wait.waitForElement(jobInput).sendKeys(jobName);
        wait.clickWhenReady(saveBtn);
    }

    public void logout() {
        wait.clickWhenReady(profile);
        wait.clickWhenReady(logout);
    }
}
