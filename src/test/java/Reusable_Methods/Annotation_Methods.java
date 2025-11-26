package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotation_Methods {

    public static WebDriver driver;
    public static ExtentReports reports; // this will create the report file
    public static ExtentTest logger; // this will define a test step and generate the logs under the test step

    @BeforeSuite
    public void setUpSuite(){
        //set up driver
        driver = Static_Methods.chromeOptions();
        reports = new ExtentReports("src/html_report/Automation_Report.html", true);
    }//end of setUpSuite

    @AfterSuite
    public void postActions(){
        driver.quit();
        //we need to end the logger/status for all tests
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }//end of postActions

    @BeforeMethod
    public void captureTestName(Method methodName){
        //this method will capture the test name before every @Test annotation method
        logger = reports.startTest(methodName.getName());
    }




}//end of class
