package Homework;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Assignment_5 {
    public static void main(String[] args) throws InterruptedException {

        //initialize chrome options
        ChromeOptions options = new ChromeOptions();
        //add maximize and incognito arguments
        options.addArguments("start-maximized","incognito");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);

        //create an arraylist that holds 3 different zipcodes
        String[] zipcodes = new String[3];
        zipcodes[0] = "11218";
        zipcodes[1] = "11219";
        zipcodes[2] = "11221";

        //navigate to weight watchers home page
        System.out.println("\nNavigating to Weight Watchers home page");
        driver.navigate().to("https://www.weightwatchers.com/us/");

        Thread.sleep(3000);

        //loop through each zipcode and enter it on the search field
        for(int i = 0; i < zipcodes.length; i++){

            //click on find a workshop
            driver.findElements(By.xpath("//*[contains(text(), 'Find a Workshop')]")).get(0).click();

            //store locator as a web element
            WebElement search = driver.findElement(By.xpath("//*[@id='location-search']"));

            //enter zipcode on search field
            Thread.sleep(3000);
            search.clear();
            search.sendKeys(zipcodes[i]);

            //click on search button
            driver.findElement(By.xpath("//*[@id='location-search-cta']")).click();
            Thread.sleep(3000);

            //call the scroll method
            JavascriptExecutor jse = (JavascriptExecutor)driver;
            //scroll down to the studio element
            jse.executeScript("scroll(0,400)");

            //store the links of the studios in an array list
            WebElement studio = driver.findElements(By.xpath("//*[@class = 'container-k2b9Z']")).get(0);

            //click on the first studio link
            studio.click();
            Thread.sleep(3000);

            //capture the studio address and print it
            String address = driver.findElement(By.xpath("//*[@class = 'address-FnT8k']")).getText();
            System.out.println("\nThe address for zipcode " + zipcodes[i] + " is: " + address);

            //scroll to studio hours
            WebElement hoursScroll = driver.findElement(By.xpath("//*[@id = 'studioWorkshopSchedule']"));
            jse.executeScript("arguments[0].scrollIntoView(true);", hoursScroll);

            //capture the studio hours and print it
            String hours = driver.findElement(By.xpath("//*[@class = 'scheduleContainerMobile-ps6Rm']")).getText();
            Thread.sleep(3000);
            System.out.println("The hours for zipcode " + zipcodes[i] + " are: " + hours);

        }
    driver.quit();



    }//end of main
}//end of class
