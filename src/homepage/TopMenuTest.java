package homepage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.Utility;

public class TopMenuTest extends Utility {
    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void browserOpen() {
        openBrowser(baseUrl); //open web browser with baseurl
    }

    //create a method with the name "selectMenu()" It has one parameter name "menu"
    //of type string
    public void selectMenu(String menu) {
        clickOnElement(By.xpath("//ul[@class='nav navbar-nav']/li/a[normalize-space()='" + menu + "']"));
    }

    @Test
    public void verifyPageNavigation() {
        selectMenu("Desktops");
//        verifyText(By.xpath("//h2[normalize-space()='Desktops'"),"Desktops","Expected and actual heading not match");
    }

    @Test
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {
        //Mouse hover on the “Desktops” Tab and click
        selectMenu("Desktops");
        //call the selectMenu() method and pass the menu = “Show AllDesktops”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllDesktops']"));
        //Verify the text ‘Desktops’
        verifyText(By.xpath("//div[@id='content']/h2"), "Desktops", "Heading not display as per requirement");
    }

    @Test
    public void verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully() {
        //Mouse hover on the “Laptops & Notebooks” Tab and click
        selectMenu("Laptops & Notebooks");
        //call selectMenu() method and pass the menu = “Show AllLaptops & Notebooks”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllLaptops & Notebooks']"));
        //Verify the text ‘Laptops & Notebooks’
        verifyText(By.xpath("//div[@id='content']/h2"), "Laptops & Notebooks", "Heading not display as per requirement");
    }

    @Test
    public void verifyUserShouldNavigateToComponentsPageSuccessfully() {
        //Mouse hover on the “Components” Tab and click
        selectMenu("Components");
        //call the selectMenu() method and pass the menu = “Show AllComponents”
        clickOnElement(By.xpath("//a[normalize-space()='Show AllComponents']"));
        //Verify the text ‘Components’
        verifyText(By.xpath("//div[@id='content']/h2"), "Components", "Heading not display as per requirement");
    }

    @After
    public void browserClose() {
        closeBrowser(); //close web browser
    }
}
