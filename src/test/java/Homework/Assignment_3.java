package Homework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_3 {
    public static void main(String[] args) throws InterruptedException {

        //initialize and define the WebDriver
        WebDriver driver = new ChromeDriver();

        //navigate to brave website
        driver.navigate().to("https://search.brave.com/");

        //maximize screen
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //enter keyword on search bar
        driver.findElement(By.xpath("//*[@id = 'searchbox']")).sendKeys("Pizza");

        //click on the search icon
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id = 'submit-button']")).click();
        Thread.sleep(2000);

        //capture the search results and print it

        String results = String.valueOf(driver.findElement(By.xpath("//*[@class = 'flex-hcenter gap-s']")).getText());
        System.out.println("Result is: " + results);

        //print only the location
        String[] arrayMessage = results.split( " ");
        System.out.println("\n\tThe location is " + arrayMessage[2] + " " + arrayMessage[3] + arrayMessage[4] + arrayMessage[5]);

        //quit driver
        driver.quit();








    }//end of main
}//end of class
