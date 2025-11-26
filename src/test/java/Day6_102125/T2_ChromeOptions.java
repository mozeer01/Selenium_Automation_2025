package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
        //ChromeOptions is a command in selenium that utilizes some preconditions for your Chrome browser/driver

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

        //navigate to bing home page
        System.out.println("Navigating to Bing home page");
        driver.navigate().to("https://www.bing.com");



    }//end of main
}//end of class
