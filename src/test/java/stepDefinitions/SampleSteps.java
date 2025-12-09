package stepDefinitions;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SampleSteps {
    private WebDriver driver;

    public SampleSteps() {
        this.driver = Hooks.driver;
    }

    @Given("^I am on the home page$")
    public void iAmOnTheHomePage() throws Throwable {
        driver.get("https://demowebshop.tricentis.com/");
    }

    @And("^I am logged in$")
    public void iAmLoggedIn() throws Throwable {
        driver.get("https://demowebshop.tricentis.com/login");
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys("artis@test.lv");
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys("testpass");
        driver.findElement(By.cssSelector(".login-button")).click();
    }

    @Then("^I should see home page header$")
    public void iShouldSeeHomePageHeader() throws Throwable {
        assertEquals("This is a home page",
                driver.findElement(By.cssSelector("h1")).getText());
    }

    @And("^I should see home page description$")
    public void iShouldSeeHomePageDescription() throws Throwable {
        assertEquals("Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.",
                driver.findElement(By.cssSelector("p")).getText());
    }

    @When("^I enter name: \"([^\"]*)\"$")
    public void iEnterName(String name) throws Throwable {
        driver.findElement(By.id("name")).clear();
        driver.findElement(By.id("name")).sendKeys(name);
    }

    @And("^I enter age: (\\d+)$")
    public void iEnterAge(int age) throws Throwable {
        driver.findElement(By.id("age")).sendKeys(String.valueOf(age));
    }

    @Given("^I (?:am on|open) age page$")
    public void iAmOnAgePage() throws Throwable {
        driver.get("https://kristinek.github.io/site/examples/age");
    }

    @And("^I click submit age$")
    public void iClickSubmitAge() throws Throwable {
        driver.findElement(By.id("submit")).click();
    }

    @Then("^I see message: \"([^\"]*)\"$")
    public void iSeeMessage(String message) throws Throwable {
        assertEquals(message, driver.findElement(By.id("message")).getText());
    }

    @When("^I enter values:$")
    public void iEnterValues(Map<String, String> valuesToEnter) throws Throwable {
        for (Map.Entry<String, String> e : valuesToEnter.entrySet()) {
            driver.findElement(By.id(e.getKey())).clear();
            driver.findElement(By.id(e.getKey())).sendKeys(e.getValue());
            System.out.println("key is " + e.getKey());
            System.out.println("value is " + e.getValue());
        }
    }

    @And("^I should see menu$")
    public void iShouldSeeMenu() throws Throwable {
        assertTrue(driver.findElement(By.className("w3-navbar")).isDisplayed());
    }

    @And("^I click the result checkbox button$")
    public void iClickTheResultCheckboxButton() throws Throwable {
        driver.findElement(By.id("result_button_checkbox")).click();
    }

    @When("^I clicked on checkboxes:$")
    public void iClickedOnCheckboxes(List<String> values) throws Throwable {
        for (String value : values) {
            driver.findElement(By.cssSelector("[value='" + value + "']")).click();
        }
    }

    @Then("^message for checkboxes \"([^\"]*)\" is seen$")
    public void messageForCheckboxesIsSeen(String message) throws Throwable {
        assertEquals(message, driver.findElement(By.id("result_checkbox")).getText());
    }

    @Given("^I am on action page$")
    public void iAmOnActionPage() {
        driver.get("https://kristinek.github.io/site/examples/actions");
    }


    // footer
    @When("^I click footer link: \"([^\"]*)\"$")
    public void iClickFooterLink(String link) throws Throwable {
        driver.findElement(By.xpath("//div[@class='footer']//a[text()='"+link+"']")).click();
    }

    @Then("^I am navigated to correct page: \"([^\"]*)\"$")
    public void iAmNavigatedToCorrectPage(String url) throws Throwable {
        String currentUrl = driver.getCurrentUrl();
        Thread.sleep(2000);
        assertEquals(url, currentUrl);
    }

    @Then("^I am navigated to correct page in new tab: \"([^\"]*)\"$")
    public void iAmNavigatedToCorrectPageInNewTab(String url) throws Throwable {
        Thread.sleep(1000);
        String originalHandle = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        String currentUrl = driver.getCurrentUrl();
        assertEquals(url, currentUrl);
    }
//    WebElement footerLink = driver.findElement(
//            By.xpath("//div[@class='footer']//a[text()='" + linkText + "']"));
//
//    String originalWindow = driver.getWindowHandle();
//    Set<String> existingWindows = driver.getWindowHandles();
//
//    footerLink.click(); // may open a new tab
//
//    // Wait for new tab to appear
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//    wait.until(d -> d.getWindowHandles().size() > existingWindows.size());
//
//    // Switch to the new tab
//    Set<String> allWindows = driver.getWindowHandles();
//    allWindows.removeAll(existingWindows);
//    String newTab = allWindows.iterator().next();
//    driver.switchTo().window(newTab);
//
//    // Perform your assertions
//    System.out.println("Current URL: " + driver.getCurrentUrl());
//
//    // Optional: close new tab and return
//    driver.close();
//    driver.switchTo().window(originalWindow);
}
