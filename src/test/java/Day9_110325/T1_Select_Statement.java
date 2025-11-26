package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_Select_Statement {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator website
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);

        //select december from the start month dropdown
        WebElement strtMonth = driver.findElement(By.xpath("//*[contains(@name, 'start_month')]"));
        Select strtMonthDropdown = new Select(strtMonth);

        //select by visible text
        //strtMonthDropdown.selectByVisibleText("Dec");

        //select by index
        strtMonthDropdown.selectByIndex(0);

        //select by value
        //strtMonthDropdown.selectByValue("12");



    }//end of main
}//end of class
