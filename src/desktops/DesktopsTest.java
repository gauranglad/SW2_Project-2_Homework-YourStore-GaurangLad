package desktops;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.Utility;

import java.util.ArrayList;
import java.util.List;

public class DesktopsTest extends Utility {
    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void browserOpen() {
        openBrowser(baseUrl); //open web browser with baseurl
    }

    @Test
    public void verifyProductArrangeInAlphaBaticalOrder() {
        //Mouse hover on the Desktops Tab. and click
        selectMenu("Desktops");
        //Click on “Show AllDesktops”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllDesktops']"));
        //Select Sort By position "Name: Z to A"
        selectDropdown(By.xpath("//select[@id='input-sort']"), "Name (Z - A)");
        List<WebElement> productElements = driver.findElements(By.xpath("//div[@class='caption']/h4/a"));
        //Create list for comparison
        List<String> originalList = new ArrayList<>();
        List<String> sortedList = new ArrayList<>();
        //Find the product name and add to original list and sort list
        for (WebElement product : productElements) {
            originalList.add(product.getText());
            sortedList.add(product.getText());
        }
        //sort the list of element with ignore the case_sensitive  and revers the same
        sortedList.sort(String.CASE_INSENSITIVE_ORDER.reversed());
        //Compare the original list and revers list
        Assert.assertEquals("Product are not in descending order as per requirement", originalList, sortedList);

    }

    @Test
    public void verifyProductAddedToShoppingCartSuccessFully() {
        //Mouse hover on the Currency Dropdown and click
        WebElement currencyDropdown = driver.findElement(By.xpath("//form[@id='form-currency']//button"));
        Actions actions = new Actions(driver);
        actions.moveToElement(currencyDropdown).click().perform();
        //Mouse hover on the £Pound Sterling and click
        WebElement poundSterling = driver.findElement(By.xpath("//button[@name='GBP']"));
        actions.moveToElement(poundSterling).click().perform();
        //Mouse hover on the Desktops Tab
        selectMenu("Desktops");
        //Click on the “Show AllDesktops”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllDesktops']"));
        //Select the Sort By position "Name: A to Z"
        selectDropdown(By.xpath("//select[@id='input-sort']"), "Name (A - Z)");
        //Select product “HP LP3065”
        clickOnElement(By.xpath("//a[normalize-space()='HP LP3065']"));
        //Verify the Text "HP LP3065"
        verifyText(By.xpath("//div[@class='col-sm-4']/h1"), "HP LP3065", "Required heading not match");
        //Select Delivery Date "2024-11-27"
        datePickerMethod(By.xpath("//div[@class='input-group date']//button[@type='button']"),
                By.xpath("//div[@class='datepicker-days']//tr//th[@class='picker-switch']"),
                By.xpath("//div[@class='datepicker-days']//th[@class='next'][contains(text(),'›')]"),
                By.xpath("//table[@class='table-condensed']//tr//td"),
                "2024", "November", "27");
        //Click on the “Add to Cart” button
        clickOnElement(By.id("button-cart"));
        //Verify the Message “Success: You have added HP LP3065 to your shopping cart!”
        String actual = driver.findElement(By.cssSelector("div.alert-success")).getText();
        actual = actual.replace("×", "").trim();
        String expected = "Success: You have added HP LP3065 to your shopping cart!";
        Assert.assertEquals("Test data", expected, actual);
        //Click on the link “shopping cart” displayed in a success message
        clickOnElement(By.xpath("//a[normalize-space()='shopping cart']"));
        //verifyText(By.xpath("//a[normalize-space()='shopping cart']"), "Shopping Cart", "Not display as per requirement Shopping Cart");
        //Verify the Product name "HP LP3065"
        verifyText(By.xpath("//body[1]/div[2]/div[1]/div[1]/form[1]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/a[1]"), "HP LP3065", "Not display as per requirement HP LP3065");
        //Verify the Model "Product21"
        verifyText(By.xpath("//td[normalize-space()='Product 21']"), "Product 21", "Not display as per requirement product 21");
        //Verify the Todat "£74.73
        verifyText(By.xpath("//body[1]/div[2]/div[1]/div[1]/form[1]/div[1]/table[1]/tbody[1]/tr[1]/td[6]"), "£74.73", "Not display as per requirement £74.73");
    }

    @After
    public void browserClose() {
        closeBrowser(); //close web browser
    }


}
