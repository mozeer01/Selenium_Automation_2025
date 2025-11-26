package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_WebElement_Mlcalc {
    public static void main(String[] args) throws InterruptedException {

        //set up chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver();

        //Navigate to mlcalc homepage
        driver.navigate().to("https://www.mlcalc.com");
        //Wait a few seconds to normalize the automation speed
        Thread.sleep(3000);

        //clear and then enter a new Purchase Price
        WebElement pPrice = driver.findElement(By.xpath("//*[@id = 'ma']"));
        //clear the field
        pPrice.clear();
        pPrice.sendKeys("300000");


    }//end of main
}//end of class
