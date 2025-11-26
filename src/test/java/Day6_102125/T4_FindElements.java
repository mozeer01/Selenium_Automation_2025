package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {
    public static void main(String[] args) throws InterruptedException {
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

        //navigate to uhc home page
        System.out.println("Navigating to UHC home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(3000);

        //click on the Shop Insurance link
        driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Shop insurance']")).click();
        //click on health insurance plans link
        Thread.sleep(3000);
        driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();


    }//end of main
}//end of class
