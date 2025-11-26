package Homework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Assignment_4 {
    public static void main(String[] args) throws InterruptedException {



        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximize argument to chrome options
        options.addArguments("start-maximized");
        //add incognito argument to chrome options
        options.addArguments("incognito");
        //add headless argument to chrome options
        //options.addArguments("headless");

        //define the WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);

        //create an arrayList of 3 specialties
        String[] specialties = new String[3];
        specialties[0] = "Cardiology";
        specialties[1] = "Dermatology";
        specialties[2] = "Neurology";
        //loop through each specialty and enter it on the search field

        for (int i = 0; i < specialties.length; i++) {


            //navigate to webmd home page
        System.out.println("\nNavigating to WebMD home page");
        driver.navigate().to("https://www.webmd.com");


        //capture the title of the page
        String actualTitle = driver.getTitle();
        //System.out.println("Actual title is: " + actualTitle);
        //verify the actual title contains expected "WebMD"
        if(actualTitle.equals("WebMD - Better information. Better health.")){
            System.out.println("Title contains WebMD - Better information. Better health. as expected");
        } else {
            System.out.println("Title doesn't contain WebMD. Actual title is: " + actualTitle);
        }

        Thread.sleep(3000);

        //click on find a doctor link
        driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Find a Doctor']")).click();

        //click on find providers by specialty link
        Thread.sleep(3000);
        driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Find Providers by Specialty']")).click();

        //click on view all
        Thread.sleep(3000);
        driver.findElement(org.openqa.selenium.By.xpath("//*[@id=\"webmd-collapse-content-5581\"]/div/ul/li[6]/a")).click();

        //click on search bar
        Thread.sleep(3000);
        driver.findElement(org.openqa.selenium.By.xpath("//*[@name = 'searchterm']")).click();


            //enter each specialty in the search field
            driver.findElement(org.openqa.selenium.By.xpath("//*[@name = 'searchterm']")).sendKeys(specialties[i]);
            //click on search button
            driver.findElement(org.openqa.selenium.By.xpath("//*[@id=\"webmd-typeahead3\"]/div/span/button")).click();
            //wait 5 seconds before the next iteration
            Thread.sleep(5000);
            //capture the search results and print it
            String results = driver.findElement(org.openqa.selenium.By.xpath("//*[@class = 'count-txt']")).getText();
            System.out.println("\tResult for " + specialties[i] + " is: " + results);



        }//end of for loop

        //quit driver
        driver.quit();



    }//end of main
}//end of class
