package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class T2_Dropdown_Xpath_Click {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        ArrayList<String> monthsList = new ArrayList<>();
        monthsList.add("Jan");
        monthsList.add("Feb");
        monthsList.add("Mar");
        monthsList.add("Apr");
        monthsList.add("May");

        for(int i = 0; i < monthsList.size(); i++) {

            //navigate to mortgage calculator website
            driver.navigate().to("https://www.mortgagecalculator.org");
            Thread.sleep(2500);

            //select december from the start month dropdown
            driver.findElement(By.xpath("//*[contains(@name, 'start_month')]")).click();
            driver.findElement(By.xpath("//*[text()= '" + monthsList.get(i) +  "']")).click();
            Thread.sleep(2000);
        }

    }//end of main
}//end of class
