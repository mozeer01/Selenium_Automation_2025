package Day10_110425;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class InClass_AI {
    public static void main(String[] args) throws InterruptedException {

    //Initialize WebDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);


        //create an arraylist to store 2 values each
        ArrayList<String> zipcodes = new ArrayList<>();
        zipcodes.add("12304");
        zipcodes.add("10307");

        //create an arraylist to store 2 first names
        ArrayList<String> firstnames = new ArrayList<>();
        firstnames.add("Robert");
        firstnames.add("Doe");

        //create another arraylist to store 2 last names
        ArrayList<String> lastnames = new ArrayList<>();
        lastnames.add("Smith");
        lastnames.add("Johnson");

        //create another arraylist to store 2 street adresses
        ArrayList<String> addresses = new ArrayList<>();
        addresses.add("197 Elm St");
        addresses.add("220 Sprague Ave");

        //create another arraylist to store 2 date of births
        ArrayList<String> dobs = new ArrayList<>();
        dobs.add("01/01/1980");
        dobs.add("02/02/1990");

        //Navigate to geico website
        for(int i = 0; i < zipcodes.size(); i++) {

            driver.navigate().to("https://www.geico.com");

            //click on homeowners
            try {
                Thread.sleep(2500);
                driver.findElements(By.xpath("//*[@data-product = 'homeowners']")).get(0).click();
            } catch (Exception e) {
                System.out.println("Unable to click on homeowners " + e);
            }


            //enter zipcode

            try {
                WebElement zipCode = driver.findElement(By.xpath("//*[@id = 'zip']"));
                zipCode.sendKeys(zipcodes.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter zipcode " + e);
            }

            //click on start quote button
            Thread.sleep(2500);
            try {
                driver.findElements(By.xpath("//*[contains(text(), 'Start My Quote')]")).get(0).click();
            } catch (Exception e) {
                System.out.println("Unable to click on start quote button " + e);
            }


            //enter First Name
            Thread.sleep(5000);

            try {
                WebElement firstName = driver.findElements(By.xpath("//*[contains(@id, 'Id_GiveFirstName')]")).get(1);
                firstName.sendKeys(firstnames.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter first name " + e);
            }


            //enter Last name
            Thread.sleep(2500);
            try {
                WebElement lastName = driver.findElements(By.xpath("//*[contains(@id, 'Id_GiveLastName')]")).get(1);
                lastName.sendKeys(lastnames.get(i));
            } catch (Exception e){
                System.out.println("Unable to enter last name " + e);
            }


            //enter dob
            Thread.sleep(2500);
            try {
                WebElement birthDate = driver.findElements(By.xpath("//*[contains(@id, 'Id_GiveDateOfBirth')]")).get(1);
                birthDate.sendKeys(dobs.get(i));
            } catch (Exception e){
                System.out.println("Unable to enter date of birth " + e);
            }

            //click on next button
            Thread.sleep(2500);
            try {
                driver.findElements(By.xpath("//*[contains(@id, 'Id_Next')]")).get(0).click();
            } catch (Exception e){
                System.out.println("Unable to click on next button " + e);//*[@id = 'Id_Next_23342']
            }

            //enter address
            Thread.sleep(3000);
            try {
                WebElement enterLocation = driver.findElements(By.xpath("//*[contains(@id, 'Id_GiveStreet')]")).get(2);
                enterLocation.sendKeys(addresses.get(i));
            } catch (Exception e){
                System.out.println("Unable to enter address " + e);
            }

            //click on next button
            Thread.sleep(3000);
            try{
                driver.findElements(By.xpath("//*[contains(@id, 'Id_Next')]")).get(0).click();
            } catch (Exception e){
                System.out.println("Unable to click on next button " + e);
            }

        }//end of loop


        //Print the customer service number
        Thread.sleep(3000);
        try {
            String customerService = driver.findElement(By.xpath("//*[contains(@class, 'nobr link-primary')]")).getText();
            System.out.println("The customer service number is: " + customerService + " Use this number to contact GEICO for further assistance.");
        } catch (Exception e){
            System.out.println("Unable to capture customer service number " + e);
        }

        //driver.quit();









    }//end of main
}//end of class
