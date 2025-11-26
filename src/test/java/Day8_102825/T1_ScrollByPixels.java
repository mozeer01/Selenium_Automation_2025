package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class T1_ScrollByPixels {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator website
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call the scroll method
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("scroll(0, 400);");

        Thread.sleep(2500);//this is to pause for your view ,and we will scroll back up 400 pixels
        jse.executeScript("scroll(0, -400)");


    }//end of main
}//end of class
