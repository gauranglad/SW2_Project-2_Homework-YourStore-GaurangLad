package myaccounts;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.Utility;

import java.util.List;

public class MyAccountsTest extends Utility {
    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    public void selectMyAccountOptions(String option) {
        List<WebElement> accountOptions = driver.findElements(
                By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a")
        );
        boolean found = false;
        for (WebElement element : accountOptions) {
            String text = element.getText().trim();
            if (text.equalsIgnoreCase(option)) {
                element.click();
                found = true;
                break;
            }
        }
    }

    @Before
    public void browserOpen() {
        openBrowser(baseUrl); //open web browser with baseurl
    }

    @Test
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        //Click on the My Account Link.
        clickOnElement(By.xpath("//span[normalize-space()='My Account']"));
        //Call the method “selectMyAccountOptions()” method and pass the
        //parameter “Register”
        selectMyAccountOptions("Register");
        //Enter the First Name
        sendTextToElement(By.id("input-firstname"), "Test123");
        //Enter the Last Name
        sendTextToElement(By.id("input-lastname"), "TestP");
        //Enter the Email
        sendTextToElement(By.id("input-email"), generateRandomEmail());
        //Enter the Telephone
        sendTextToElement(By.id("input-telephone"), "07789874568");
        //Enter the Password
        sendTextToElement(By.id("input-password"), "Lgaurang@143");
        //Enter the Password Confirm
        sendTextToElement(By.id("input-confirm"), "Lgaurang@143");
        //Select Subscribe Yes radio button
        clickOnElement(By.xpath("//label[normalize-space()='Yes']//input[@name='newsletter']"));
        //Click on the Privacy Policy check box
        clickOnElement(By.name("agree"));
        //Click on the Continue button
        clickOnElement(By.xpath("//input[@value='Continue']"));
        //Verify the message “Your Account Has Been Created!”
        verifyText(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']"), "Your Account Has Been Created!", "Not display successfully message");
        //Click on the Continue button
        clickOnElement(By.xpath("//a[@class='btn btn-primary']"));
        //Click on the My Account Link.
        clickOnElement(By.xpath("//span[normalize-space()='My Account']"));
        //Call the method “selectMyAccountOptions()” method and pass the parameter “Logout”
        selectMyAccountOptions("Logout");
        //Verify the text “Account Logout”
        verifyText(By.xpath("//h1[normalize-space()='Account Logout']"), "Account Logout", "Message not display after logout");
        //Click on the Continue button
        clickOnElement(By.xpath("//a[@class='btn btn-primary']"));
    }


    @Test
    public void verifyThatUserShouldLoginAndLogoutSuccessfully() {
        //Click on the My Account Link.
        clickOnElement(By.xpath("//span[normalize-space()='My Account']"));
        //Call the method “selectMyAccountOptions()” method and pass the parameter “Login”
        selectMyAccountOptions("Login");
        //Enter the Email address
        sendTextToElement(By.id("input-email"), "user1764221920127@test.com");
        //Enter the Password
        sendTextToElement(By.id("input-password"), "Lgaurang@143");
        //Click on the Login button
        clickOnElement(By.xpath("//input[@value='Login']"));
        //Verify text “My Account”
        verifyText(By.xpath("//h2[normalize-space()='My Account']"), "My Account", "Heading not display as per requirement");
        //Click on the My Account Link.
        clickOnElement(By.xpath("//span[normalize-space()='My Account']"));
        //Call the method “selectMyAccountOptions()” method and pass the parameter “Logout”
        selectMyAccountOptions("Logout");
        //Verify the text “Account Logout
        verifyText(By.xpath("//h1[normalize-space()='Account Logout']"), "Account Logout", "Message not display after logout");
        //Click on the Continue button
        clickOnElement(By.xpath("//a[@class='btn btn-primary']"));


    }

    @After
    public void browserClose() {
        closeBrowser(); //close web browser
    }
}
