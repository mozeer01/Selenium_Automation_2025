package Homework;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.sql.Driver;

public class Assignment_6 {

    WebDriver driver;
@BeforeSuite
    public void setUpDriver(){
    //initialize the driver using reusable method
    driver = Static_Methods.chromeOptions();
} //end of setUpDriver

@AfterSuite
    public void quitDriver(){
    driver.quit();
} //end of quitDriver


@Test(priority = 1)
    public void TC1_MortgageCalculator() throws InterruptedException {
    //navigate to mortgage calculator website
    driver.navigate().to("https://www.mortgagecalculator.org");
    //select december from the start month dropdown
    Static_Methods.clickMethod(driver,"//*[contains(@name, 'start_month')]","Start Month Dropdown");
    Static_Methods.selectByVisibleTextMethod(driver,"//*[contains(@name, 'start_month')]","Dec","Select December");
    Thread.sleep(2000);

} //end of test


    @Test(priority = 2)
    public void TC2_FidelisCare(){
    //navigate to fideliscare website
    driver.navigate().to("https://www.fideliscare.org");
    //click on shop for a plan
    Static_Methods.clickMethod(driver,"//*[@class='btn btn-primary btn-lg']","Shop for a plan");
    //click on shop for plan
    Static_Methods.clickMethod(driver,"//*[text()='Shop for a Plan']","Shop for a Plan");
    //click on shop for plan again
    Static_Methods.clickMethod(driver,"//*[text()='Shop for a Plan']","Shop for a Plan Again");


    }//end of test

}//end of class
