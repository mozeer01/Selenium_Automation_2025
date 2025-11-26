package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Static_Methods_Logger {

    //method to click on any element

    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            logger.log(LogStatus.PASS, "Succesfully clicked on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to click on element: " + elementName + " " + e);
        }
    }//end of click method


    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest logger){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath)));
            elements.get(index).click();
            logger.log(LogStatus.PASS, "Succesfully clicked on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to click on element: " + elementName + " " + e);
        }
    }//end of click method by index


    //method to send keys to any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest logger) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);
            logger.log(LogStatus.PASS, "Succesfully sent keys on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to send keys on element: " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to send keys on element: " + elementName + " " + e);
        }
    }//end of send keys method


    // method to return a value from any element using getText

    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest logger) {

        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            logger.log(LogStatus.PASS, "Succesfully captured text on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method


//    method to set chrome options
    public static WebDriver chromeOptions(){
        //set up Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        //initialize the driver with chrome options
        WebDriver driver = new ChromeDriver(options);

        return driver;

    }//end of chrome options method


    //method to select by visible text from dropdown
    public static void selectByVisibleTextMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest logger){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            WebElement selectText = driver.findElement(By.xpath(xpath));
            Select selectDropdown = new Select(selectText);
            selectDropdown.selectByVisibleText(userValue);
            logger.log(LogStatus.PASS, "Succesfully selected by visible text on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to select by visible text on element: " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to select by visible text on element: " + elementName + " " + e);
        }

    }//end of select by visible text method


    //method to switch tabs by index
    public static void switchToTabByIndex(WebDriver driver, int index){
        //define an array list to store the window handles
        try{
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(index));
        } catch (Exception e) {
            System.out.println("Unable to switch to tab by index: " + e);
        }
    }//end of switch tab by index method

    //method to scroll by pixels
    public static void scrollByPixelMethod(WebDriver driver, int pixel) {
        try {
            //cast driver to javascript executor
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scroll(0," + pixel + ")");

        } catch (Exception e) {
            System.out.println("Unable to scroll by pixel: " + e);
        }
    }//end of scroll by pixel method

//get text by index method
    public static String getTextByIndexMethod(WebDriver driver, String xpath, int index, String elementName, ExtentTest logger) {

        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
            returnValue = elements.get(index).getText();
            logger.log(LogStatus.PASS, "Succesfully captured text on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            logger.log(LogStatus.FAIL, "Unable to get text on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text by index method



}//end of class
