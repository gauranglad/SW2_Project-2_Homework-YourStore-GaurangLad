package utilities;

import browserfactory.BaseTest;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utility extends BaseTest {
    //Create method for locate the element by selector and send/enter text on that element
    public void sendTextToElement(By by, String text) {
        driver.findElement(by).sendKeys(text);
    }

    /**
     * This method will get text from the element
     */
    public String getTextFromElement(By by) {
        return driver.findElement(by).getText();
    }

    public void selectElement(By by) {
        driver.findElement(by);
    }

    //Method create for click on element
    public void clickOnElement(By by) {
        driver.findElement(by).click();
    }

    //Method create for return value of element
    public String getActualText(By by) {
        return driver.findElement(by).getText();
    }

    /**
     * Method for get value from selector and compare with expected requirement
     */

    public void verifyText(By by, String expectedText, String message) {
        Assert.assertEquals(message, expectedText, getActualText(by));
    }

    /**
     * Move element and click and on it using mouse hover
     */

    public void actionMoveToElement(By byElement1, By byElement2) {
        Actions actions = new Actions(driver);
        WebElement webElement1 = driver.findElement(byElement1);
        WebElement webElement2 = driver.findElement(byElement2);
        actions.moveToElement(webElement1).moveToElement(webElement2).click().build().perform();
    }

    public void selectDropdown(By by, String optionName) {
        WebElement dropDown = driver.findElement(by);
        Select select = new Select(dropDown);
        List<WebElement> allOption = select.getOptions();
        for (WebElement option : allOption) {
            if (option.getText().contains(optionName)) {
                option.click();
                break;
            }
        }
    }

    public void forWaitSomeTime(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public String generateRandomEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

    public void verifyCurrentUrl(String getUrl, String actualUrl, String message) {
        Assert.assertEquals(message, getUrl, actualUrl);
    }

    public void selectMenu(String menu) {
        clickOnElement(By.xpath("//ul[@class='nav navbar-nav']/li/a[normalize-space()='" + menu + "']"));
    }


    public void datePickerMethod(By by, By by1,By by2, By by3 ,String rcvYear, String rcvMonth, String rcvDate) {
        String year = rcvYear;
        String month = rcvMonth;
        String date = rcvDate;

        // Click on Calender
        clickOnElement(by);

        while (true) {
            //Get month and year
            String monthAndYear = getTextFromElement(by1);
            //Using split split the year and month
            String[] a = monthAndYear.split(" "); //{"November", "2025"}
            String mon = a[0];
            String yer = a[1];
            //logic for check month and year match with expected month and year
            if (mon.equals(month) && yer.equals(year)) {
                break; // if get the year and month break the loop
            } else {
                clickOnElement(by2);
            }
        }

        // Select the Date
        //Return all the date using xpath
        List<WebElement> allDates = driver.findElements(by3);
        for (WebElement d : allDates) {
            if (d.getText().equals(date)) {
                d.click(); //click on selected date
                break;  // get the date and break the loop
            }
        }
    }
}
