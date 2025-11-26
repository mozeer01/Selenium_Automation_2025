package Homework_2;

import Reusable_Methods.Annotation_Methods;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

public class Ai_1 extends Annotation_Methods {

    @Test(priority = 1)
    public void submitCustomerCareForm() throws InterruptedException {

        //Visit "www.valley.com" on a Chrome browser
        driver.navigate().to("https://www.valley.com");
        //Click "Customer Care" at the top of the homepage
        Reusable_Methods.Static_Methods_Logger.clickMethod(driver, "//*[@viewBox = '0 0 512 512']", "Customer Care Link", logger);
        //Navigate to the "Need to speak to someone?" section on the page
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver, 1800);
        Thread.sleep(2500);
        //Enter a name in the "First Name" field
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id= '00N2K00000CWxRU']", "John", "Name Field", logger);
        Thread.sleep(2500);
        //Enter a name in the "Last Name" field
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id='00N2K00000CWxRh']", "Doe", "Last Name Field", logger);
        Thread.sleep(2500);
        //Enter an email address in the "Email" field
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id='email']", "randomEmail@Gmail.com", "Email Field", logger);
        Thread.sleep(2500);
        //Enter a phone number in the "Phone" field
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id='phone']", "123-456-7890", "Phone Field", logger);
        Thread.sleep(2500);
        //Select a topic from the "Topic" dropdown
        Reusable_Methods.Static_Methods_Logger.selectByVisibleTextMethod(driver, "//*[@id='00N2K00000EBDef']", "Online Banking", "Topic Dropdown", logger);
        Thread.sleep(2500);
        //Enter a message in the "Questions/Comments" field
        Reusable_Methods.Static_Methods_Logger.sendKeysMethod(driver, "//*[@id='description']", "This is a test message", "Questions/Comments Field", logger);
        Thread.sleep(2500);
        //Click the "Submit" button
        //Reusable_Methods.Static_Methods_Logger.clickMethod(driver, "//*[@type='submit']", "Submit Button", logger);
    }//end of submitCustomerCareForm


    @Test(priority = 2)
    public void newBusinessCustomerRegistration() throws InterruptedException {

        //Visit "www.valley.com" on a Chrome browser
        driver.navigate().to("https://www.valley.com");
        //Click on "Business" at the top of the home page
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[text() = 'Business']",0,"Business Link",logger);
        //Click on "Business Sign in" on the top right hand corner of the page
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@href , '/business/business')]",6,"Business Sign In Link",logger);
        //Navigate to "Sign in Type" dropdown menu
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver,300);
        Thread.sleep(2500);
        //Click on the dropdown menu for "Sign In Type"
        Reusable_Methods.Static_Methods_Logger.clickMethod(driver, "//*[contains(@class , 'Dropdown_button-c')]", "Sign In Type Dropdown", logger);
        Thread.sleep(2500);
        //Select "Business Online Banking" from the dropdown options
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[@tabindex = 0]", 0, "Business Online Banking Option", logger);
        Thread.sleep(2500);
        //Click on "Sign in"
        Reusable_Methods.Static_Methods_Logger.clickMethod(driver, "//*[contains(@href , 'https://business')]", "Sign In Button", logger);
        //Click on "I am a new user."
        Reusable_Methods.Static_Methods_Logger.clickMethod(driver, "//*[@test-id = 'lnkNewUser']", "New User Link", logger);
        Thread.sleep(2500);

    }//end of newCustomerRegistration


    @Test(priority = 3)
    public void securityAndFraudInsight() throws InterruptedException {
        //Visit "www.valley.com" on a Chrome browser
        driver.navigate().to("https://www.valley.com");
        //Scroll to the bottom of the homepage
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver, 6000);
        Thread.sleep(2500);
        //Click on "Security & Fraud Insight" under the "Help & Support" section
        Reusable_Methods.Static_Methods_Logger.clickMethodByIndex(driver, "//*[contains(@href, '/customer-care')]", 10, "Security & Fraud Insight Link", logger);
        Thread.sleep(2500);
        //navigate to "Learn how to help protect yourself from fraud and scams" section
        Reusable_Methods.Static_Methods_Logger.scrollByPixelMethod(driver, 3500);
        Thread.sleep(2500);
        //Capture the text for "Read more articles about fraud"
        String result = Reusable_Methods.Static_Methods_Logger.getTextByIndexMethod(driver, "//*[@class = 'Button_content__Kx-ff']", 4, "Article Title Text", logger);
        System.out.println("Article Title: " + result);
        logger.log(LogStatus.INFO,"Article Title: " + result);
    }//end of securityAndFraudInsight


}//end of class
