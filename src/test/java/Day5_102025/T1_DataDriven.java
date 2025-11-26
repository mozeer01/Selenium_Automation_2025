package Day5_102025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDriven {
    public static void main(String[] args) throws InterruptedException {

      //initialize ArrayList for Sports
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Tennis");
        sports.add("Cricket");
        sports.add("Baseball");

        //define the webdriver here. Note: don't place it inside the for loop
        WebDriver driver = new ChromeDriver();

        // create a for loop to iterate through the entire sports ArrayList
        for(int i = 0; i < sports.size(); i++) {
            //navigate to bing home page
            driver.navigate().to("https://www.bing.com");
            //maximize the driver
            driver.manage().window().maximize();
            //wait 2 seconds
            Thread.sleep(2000);

            //enter each sport in the search field
            driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));

            //click on the search icon
            driver.findElement(By.xpath("//*[@id='search_icon']")).click();

            //wait 2 seconds before the next iteration
            Thread.sleep(2000);

            // capture the search results and print it
            String results = driver.findElement(By.xpath("//*[@id='b_tween']")).getText();
            System.out.println("Result for " + sports.get(i) + " is: " + results);

        }//end of for loop



    }//end of main
}// end of class
