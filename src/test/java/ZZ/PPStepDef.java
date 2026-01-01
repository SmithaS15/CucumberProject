package ZZ;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.interactions.Actions;
import org.testng.asserts.SoftAssert;

import java.util.concurrent.TimeUnit;

public class PPStepDef
{
    public WebDriver driver;
    String url ="https://int.zigzag.lk/collections/blazers-jackets?";
    SoftAssert softassert = new SoftAssert();
    @Given("I want to open Google chrome browser")
    public void I_want()
    {
        System.out.println("I want to open Google chrome browser");
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
    }
    @And("I enter the url {string} in the address bar")
    public void I_enter (String url)
    {
        if(!url.contains("zigzag.lk"))
        {
            throw new IllegalArgumentException("Invalid URL passed: " + url);
        }
        System.out.println("And I enter the url https://int.zigzag.lk/collections/blazers-jackets? in the address bar" +url);
        driver.get(url);
        driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
    }
    @Then("I go to Style Size filter")
    public void I_go()
    {
        driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
        System.out.println("I go to Style Size filter");
        //span[text()='STYLE SIZE ']
        softassert.assertTrue(driver.findElement(By.xpath("//span[text()='STYLE SIZE ']")).isDisplayed());
        softassert.assertAll();
    }
    @And("I click on XXL size")
    public void I_click()
    {
        driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
        System.out.println("I click on XXL size");
        driver.findElement(By.xpath("//label[@for='Filter-Style size-6']")).click();
    }
    @And("I check XXL size is checked")
    public void I_check()
    {
        System.out.println("I check XXL size is checked");
        softassert.assertTrue(driver.findElement(By.xpath("//a[@class='d-flex flex-center px-10 cursor-pointer']")).isDisplayed());
        softassert.assertAll();
        
    }
    @And("I want to close browser")
    public void I_close()
    {
        System.out.println("I want to close browser");
        driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
        driver.close();
    }

}
