package Day12_111125;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_GetTextMethod {

    public static void main(String[] args) {

        //set up webdriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);

        //navigate to aol homepage
        driver.navigate().to("https://www.aol.com");

        //enter keyword cars on search field
        Static_Methods.sendKeysMethod(driver, "//*[@name ='q']", "Cars", "Search Field");

        //click on search icon
        Static_Methods.clickMethod(driver, "//*[@name ='submitIcon']", "Search Icon");

        //capture and print the search results
        String result = Static_Methods.getTextMethod(driver, "//*[@class='dd fst lst']", "Search Results");
        String[] arrayResult = result.split(" ");
        System.out.println("Search number is: " + arrayResult[1]);


    }//end of main

}//end of class
