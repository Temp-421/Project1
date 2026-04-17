package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.*;
import utils.*;

import com.aventstack.extentreports.*;

import java.time.Duration;

public class OrangeHRMTest {

    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    AdminPage adminPage;

    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setup() {

        // 🔥 FIRST BROWSER (Positive Flow)
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/");

        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        adminPage = new AdminPage(driver);

        extent = ExtentManager.getReport();
    }

    // ✅ 1. Login Test
    @Test(priority = 1)
    public void loginTest() {

        test = extent.createTest("Login Test");

        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button not enabled");

        loginPage.login("Admin", "admin123");

        test.pass("Login successful");
    }

    // ✅ 2. Dashboard Verification
    @Test(priority = 2)
    public void dashboardTest() {

        test = extent.createTest("Dashboard Test");

        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard not loaded");

        test.pass("Dashboard loaded successfully");
    }

    // ✅ 3. Add Job Test
    @Test(priority = 3)
    public void addJobTest() {

        test = extent.createTest("Add Job Test");

        dashboardPage.goToAdmin();

        Assert.assertTrue(adminPage.isJobTitlesVisible(), "Job Titles not visible");

        adminPage.openJobTitles();
        
        adminPage.printJobs();
        
        adminPage.addJob("Automation Tester");

        test.pass("Job added successfully");
    }

    // ✅ 4. Logout + Close Browser
    @Test(priority = 4)
    public void logoutTest() {

        test = extent.createTest("Logout Test");

        adminPage.logout();

        test.pass("Logged out successfully");

        driver.quit(); // 🔥 Close FIRST browser
    }

    // ✅ 5. Negative Test (NEW BROWSER)
    @Test(priority = 5)
    public void negativeLoginTest() throws InterruptedException {

        test = extent.createTest("Negative Login Test");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);

        // Perform invalid login
        loginPage.login("wrong", "wrong");

        // ✅ Let page update after login click
        Thread.sleep(2000);

        // ✅ Take screenshot AFTER login action
        String path = ScreenshotUtil.capture(driver, "Invalid_Login");

        test.pass("Screenshot taken after invalid login")
            .addScreenCaptureFromPath(path);

        driver.quit();
    }
    

    @AfterTest
    public void tearDown() {
        extent.flush(); // Generate report
    }
}