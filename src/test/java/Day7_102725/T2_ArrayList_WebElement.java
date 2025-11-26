package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2_ArrayList_WebElement {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home
        driver.navigate().to("https://www.bing.com");
        //wait a few seconds to normalize the automation speed
        Thread.sleep(3000);

        //Store all the links from the top into an arraylist webelemnt so we can click on the 4th link by its index
        ArrayList<WebElement> links = new ArrayList<>(driver.findElements(By.xpath("//*[@role = 'menuitem']")));
        //click on the 4th link which is shopping
        links.get(3).click();

    }//end of main
}//end of class
