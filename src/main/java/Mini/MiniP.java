
package Mini;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;

import java.util.*;



public class MiniP {



    public static void main(String[] args) throws InterruptedException {



        // Setup	

        WebDriver driver = new ChromeDriver();



        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        					

        // Open Website

        driver.get("https://www.tripadvisor.in/");



        // ==============================

        // STEP 1: SEARCH NAIROBI

        // ==============================

        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Places to go, things to do, hotels...']"));

        searchBox.sendKeys("Nairobi"+ Keys.ENTER);



        Thread.sleep(2000);






        // ==============================

        // STEP 2: SELECT DATES

        // ==============================

        driver.findElement(By.xpath("//button//span//a[normalize-space()='Hotels']")).click();



        LocalDate today = LocalDate.now();

        LocalDate checkIn = today.plusDays(1);

        LocalDate checkOut = today.plusDays(6);



        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d");



        String checkInDay = checkIn.format(formatter);

        String checkOutDay = checkOut.format(formatter);



        // Click dates (may vary depending on UI)

        driver.findElement(
        		By.xpath("//*[normalize-space(text())='" + checkInDay + "']")
        		).click();


        driver.findElement(
        		By.xpath("//*[normalize-space(text())='" + checkOutDay + "']")
        		).click();



        // ==============================

        // STEP 3: SET GUESTS

        // ==============================
        driver.findElement(By.xpath("//span[text()='Search']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@aria-label='Enter the number of rooms and then enter the number of guests. The selected number of rooms is 1 and the selected number of guests is 2.']")).click();



        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@aria-label='Set adult count to one more']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@aria-label='Set adult count to one more']")).click();



        driver.findElement(By.xpath("//button[@data-automation='guestsUpdateBtn']")).click();



        // ==============================

        // STEP 4: SEARCH

        // ==============================

        



        // ==============================

        // STEP 5: APPLY FILTERS

        // ==============================



        // Sort by highest rating

        driver.findElement(By.xpath("//button[@aria-label='Filters']")).click();
        Thread.sleep(2000);
        WebElement fiveBubble =
        		driver.findElement(By.xpath("//div[@role='menu']//div[@class='fQXsQ f u q']//span//div[@class='nKWJn u Q1']//*[name()='svg']"));
        	
        Thread.sleep(2000);
        
        	fiveBubble.click();
        
        
        Thread.sleep(3000);

        driver.findElement(By.xpath("//span[@normalize-space='Apply']"));
        Thread.sleep(2000);

        // Elevator filter (may vary)

        try {

            WebElement elevator = driver.findElement(By.xpath("//span[contains(text(),'Elevator')]"));

            elevator.click();

        } catch (Exception e) {

            System.out.println("Elevator filter not found");

        }



        // ==============================

        // STEP 6: SCROLL

        // ==============================

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,2000)");



        Thread.sleep(3000);



        // ==============================

        // STEP 7: EXTRACT TOP 3 HOTELS

        // ==============================

        List<WebElement> hotels = driver.findElements(By.xpath("//div[@data-automation='hotel-card']"));



        System.out.println("----- TOP 3 HOTELS -----");



        for (int i = 0; i < 3; i++) {



            WebElement hotel = hotels.get(i);



            String name = hotel.findElement(By.xpath(".//a")).getText();

            String price = hotel.findElement(By.xpath(".//span[contains(@class,'price')]")).getText();



            System.out.println("Hotel: " + name);

            System.out.println("Price per night: " + price);



            // Example calculation (you may need to parse properly)

            System.out.println("Total (approx for 5 days): " + price + " x 5");



            System.out.println("-----------------------");

        }



        // ==============================

        // STEP 8: NAVIGATE BACK

        // ==============================

        driver.navigate().back();



        Thread.sleep(3000);



        // ==============================

        // MODULE 2: CRUISE

        // ==============================



        // Click Cruises

        driver.findElement(By.linkText("Cruises")).click();



        Thread.sleep(5000);



        // Click any cruise line

        driver.findElement(By.xpath("(//a[contains(@href,'Cruise')])[1]")).click();



        // ==============================

        // STEP 9: WINDOW HANDLING

        // ==============================

        Set<String> windows = driver.getWindowHandles();

        Iterator<String> it = windows.iterator();



        String parent = it.next();

        String child = it.next();



        driver.switchTo().window(child);



        Thread.sleep(3000);



        // ==============================

        // STEP 10: EXTRACT LANGUAGES

        // ==============================

        List<WebElement> languages = driver.findElements(By.xpath("//div[contains(text(),'Languages')]/following-sibling::div//li"));



        System.out.println("Languages Available:");



        for (WebElement lang : languages) {

            System.out.println(lang.getText());

        }



        // ==============================

        // STEP 11: EXTRACT SHIP DETAILS

        // ==============================

        try {

            String passengers = driver.findElement(By.xpath("//span[contains(text(),'Passengers')]/following-sibling::span")).getText();

            String crew = driver.findElement(By.xpath("//span[contains(text(),'Crew')]/following-sibling::span")).getText();

            String year = driver.findElement(By.xpath("//span[contains(text(),'Launched')]/following-sibling::span")).getText();



            System.out.println("Passengers: " + passengers);

            System.out.println("Crew: " + crew);

            System.out.println("Launch Year: " + year);



        } catch (Exception e) {

            System.out.println("Ship details not found");

        }



        // ==============================

        // END

        // ==============================

        Thread.sleep(5000);

        driver.quit();

    }

}
