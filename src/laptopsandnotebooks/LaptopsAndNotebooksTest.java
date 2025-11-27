package laptopsandnotebooks;

import com.google.common.base.Verify;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.Utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LaptopsAndNotebooksTest extends Utility {
    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void browserOpen() {
        openBrowser(baseUrl); //open web browser with baseurl
    }

    @Test
    public void verifyProductsPriceDisplayHighToLowSuccessfully() {
        //Mouse hover on the Laptops & Notebooks Tab. and click
        selectMenu("Laptops & Notebooks");
       //Click on “Show AllLaptops & Notebooks”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllLaptops & Notebooks']"));
        //Select the Sort By "Price (High > Low)"
        selectDropdown(By.xpath("//select[@id='input-sort']"), "Price (High > Low)");
        //Verify the Product price will be arranged in High to Low orders.
        List<WebElement> productElements = driver.findElements(By.xpath("//div[@class='product-thumb']//p[@class='price']"));
        //Create list for comparison
        List<Double> originalList = new ArrayList<>();
        for (WebElement el : productElements) {
            String priceText = el.getText()
                    .replace("$", "")
                    .replace(",", "")
                    .trim();
            originalList.add(Double.parseDouble(priceText));
        }
        List<Double> sortedExpected = new ArrayList<>(originalList);
        sortedExpected.sort(Collections.reverseOrder());
        Assert.assertEquals("Prices are NOT sorted High to Low!", sortedExpected, originalList);
    }

    @Test
    public void verifyThatUserPlaceOrderSuccessfully() {
        WebElement currencyDropdown = driver.findElement(By.xpath("//form[@id='form-currency']//button"));
        Actions actions = new Actions(driver);
        actions.moveToElement(currencyDropdown).click().perform();
        WebElement poundSterling = driver.findElement(By.xpath("//button[@name='GBP']"));
        actions.moveToElement(poundSterling).click().perform();
        //Mouse hover on the Laptops & Notebooks Tab and click
        selectMenu("Laptops & Notebooks");
        //Click on the “Show AllLaptops & Notebooks”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllLaptops & Notebooks']"));
        //Select Sort By "Price (High > Low)"
        selectDropdown(By.xpath("//select[@id='input-sort']"), "Price (High > Low)");
       //Select Product “MacBook”
        clickOnElement(By.xpath("//a[normalize-space()='MacBook']"));
        //Verify the text “MacBook”
        verifyText(By.xpath("//div[@class='col-sm-4']/h1"), "MacBook", "Required heading not match");
       //Click on the ‘Add To Cart’ button
        clickOnElement(By.id("button-cart"));
        //Verify the message “Success: You have added MacBook to your shopping cart!”
        String actual = driver.findElement(By.cssSelector("div.alert-success")).getText();
        actual = actual.replace("×", "").trim();
        String expected = "Success: You have added MacBook to your shopping cart!";
        Assert.assertEquals("Test data", expected, actual);
        //Click on the link “shopping cart” display into the success message
        clickOnElement(By.xpath("//a[normalize-space()='shopping cart']"));
        //Change the Quantity "2"
        WebElement quantity = driver.findElement(By.xpath("//div[@class='table-responsive']//input[contains(@name,'quantity')]"));
        quantity.clear();
        quantity.sendKeys("2");
        //Click on the “Update” Tab
        clickOnElement(By.xpath("//button[@data-original-title='Update']"));
        //Verify the message “Success: You have modified your shopping cart!”
        String actualNew = driver.findElement(By.cssSelector("div.alert-success")).getText();
        actualNew = actualNew.replace("×", "").trim();
        String expectedNew = "Success: You have modified your shopping cart!";
        Assert.assertEquals("Test data", expectedNew, actualNew);
        //Verify the Total £737.45
        verifyText(By.xpath("//tbody//tr//td[6]"), "£737.45", "Not display as per requirement £74.73");
        //Click on the “Checkout” button
        clickOnElement(By.xpath("//a[@class='btn btn-primary']"));

    }

    @After
    public void browserClose() {
        // closeBrowser(); //close web browser
    }

}
