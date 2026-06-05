package StepDefinitions;


import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrangeHRMSteps {
    WebDriver driver;
    @Given("I launch Chrome browser")
    public void i_launch_chrome_browser() {
        driver=new ChromeDriver();

    }

    @When("I open orangeHRM homepage")
    public void i_open_orange_hrm_homepage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }

    @Then("I verify that the logo is present on page")
    public void i_verify_that_the_logo_is_present_on_page() {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean status=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='orangehrm-login-branding']//img"))).isDisplayed();
        Assert.assertTrue(status);
    }

    @And("close browser")
    public void close_browser() {
        driver.quit();
    }
}
