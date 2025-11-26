package Homework_2;

import Reusable_Methods.Annotation_Methods;
import org.testng.annotations.Test;

public class Ai_2 extends Annotation_Methods {

    @Test(priority = 4)
    public void professionalNmlsNumber() throws InterruptedException {
        //Visit "www.valley.com" on a Chrome browser
        driver.navigate().to("https://www.valley.com");
        //Click on "Locations & ATMs" link at the top of the homepage
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@viewBox , '0 0 18 19')]", 0, "Locations & ATMs Link", logger);
        //Click on "Professional" next to "Location"
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@id , 'searchType-name')]", 0, "Professional Option", logger);
        Thread.sleep(2500);
        //Click on "Search By Location" field and enter a zip code
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id = 'q']", "11210", "Search By Location Field", logger);
        //Click on the "Search" button
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[@id = 'search-button']", 0, "Search Button", logger);
        Thread.sleep(2500);
        //Capture and print the "Nmls" number of the first result
        String nmlsNumber = Reusable_Methods.Static_Methods_Logger.getTextByIndexMethod(driver, "//*[@data-hide-empty = '414069']", 0, "Nmls Number", logger);
        System.out.println(nmlsNumber);

    }//end of professionalNmlsNumber test


    @Test(priority = 5)
    public void applicantJobExplorer() throws InterruptedException {
        //Visit "www.valley.com" on a Chrome browser
        driver.navigate().to("https://www.valley.com");
        //Navigate to the bottom of the homepage and click on "Careers"
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver, 6000);
        Thread.sleep(2500);
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@class , 'Text_variant__body__qZHGf color__white')]", 9, "Careers Link", logger);
        //Navigate to "Comprehensive Benefits" section on the Careers page
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver, 2500);
        Thread.sleep(2500);
        //Click on "Explore all jobs" button
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@aria-label, 'Explore all')]", 0, "Explore All Jobs Button", logger);
        Thread.sleep(2500);
        //Switch back to the original tab
        Reusable_Methods.Static_Methods_Logger.switchToTabByIndex(driver, 0);
        Thread.sleep(3000);

    }//end of applicantJobExplorer test

}//end of class
