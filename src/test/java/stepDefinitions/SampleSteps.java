package stepDefinitions;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class SampleSteps {
    private WebDriver driver;

    public SampleSteps() {
        this.driver = Hooks.driver;
    }

    private String randomGenerator(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }

    @Given("^I am on the home page$")
    public void iAmOnTheHomePage() throws Throwable {
        driver.get("https://demowebshop.tricentis.com/");
    }

    @And("^I am logged in new user$")
    public void iAmLoggedInNewUser() throws Throwable {
        // creating new user is necessary for some tests to run properly
        String firstName = randomGenerator(10);
        String lastName = randomGenerator(10);
        String email = randomGenerator(10) + "@test.lv";
        String password = randomGenerator(10);

        driver.get("https://demowebshop.tricentis.com/register");
        driver.findElement(By.id("FirstName")).clear();
        driver.findElement(By.id("FirstName")).sendKeys(firstName);
        driver.findElement(By.id("LastName")).clear();
        driver.findElement(By.id("LastName")).sendKeys(lastName);
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.id("ConfirmPassword")).clear();
        driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
        driver.findElement(By.id("register-button")).click();
    }

    @And("^I am logged in$")
    public void iAmLoggedIn() throws Throwable {
        // log into premade user
        driver.get("https://demowebshop.tricentis.com/login");
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys("artis@test1.lv");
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
        //Thread.sleep(1000);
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

    @When("I navigate to page: \"([^\"]*)\"")
    public void iNavigateToPage(String pageurl) throws Throwable {
        driver.get(pageurl);
    }

    @Then("^I can see footer section$")
    public void iCanSeeFooterSection() {
        assertTrue(driver.findElement(By.xpath("//div[@class='footer']")).isDisplayed());
    }

    @When("I click subscribe button$")
    public void iClickSubscribeButton() {
        driver.findElement(By.id("newsletter-subscribe-button")).click();
    }

    @Then("I see result message: \"([^\"]*)\"$")
    public void iSeeResultMessage(String expectedMessage) throws Throwable {
        WebDriverWait wait = new WebDriverWait(driver, 5);

        WebElement actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newsletter-result-block")));
        wait.until(ExpectedConditions.textToBePresentInElement(actualMessage, expectedMessage));

        assertTrue(actualMessage.isDisplayed());
        assertEquals(expectedMessage, actualMessage.getText());
    }

    @Then("I enter subscription email: \"([^\"]*)\"$")
    public void iEnterSubscriptionEmail(String email) throws Throwable {
        driver.findElement(By.id("newsletter-email")).clear();
        driver.findElement(By.id("newsletter-email")).sendKeys(email);
    }

    @When("^I click vote button$")
    public void iClickVoteButton() {
        driver.findElement(By.id("vote-poll-1")).click();
    }

    @Then("^I see vote popup error message: \"([^\"]*)\"$")
    public void iSeeVotePopupErrorMessage(String expectedMessage) {
        Alert alert = driver.switchTo().alert();
        String actualMessage = alert.getText();
        assertEquals(expectedMessage, actualMessage);
    }

    @Then("^I see vote error message: \"([^\"]*)\"$")
    public void iSeeVoteErrorMessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, 5);

        WebElement actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("block-poll-vote-error-1")));
        wait.until(ExpectedConditions.textToBePresentInElement(actualMessage, expectedMessage));

        assertTrue(actualMessage.isDisplayed());
        assertEquals(expectedMessage, actualMessage.getText());
    }

    @Then("^I see vote results$")
    public void iSeeVoteResults() {
        WebDriverWait wait = new WebDriverWait(driver, 5);

        WebElement voteResults = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".poll-results")));
        assertTrue(voteResults.isDisplayed());
    }


    @When("^I click vote answer: \"([^\"]*)\"$")
    public void iClickVoteAnswer(String answer) {
        driver.findElement(By.xpath("//label[.='"+answer+"']")).click();
    }

    @When("^I visit product page: \"([^\"]*)\"$")
    public void iVisitProductPage(String productUrl) {
        driver.get(productUrl);
    }

    @Then("^I see product \"([^\"]*)\" in recently viewed products on homepage")
    public void iSeeProductInRecentOnHomepage(String productName) {
        driver.get("https://demowebshop.tricentis.com/");
        List<WebElement> recentProducts = driver.findElements(By.cssSelector(".product-name"));
        boolean productIsInList = false;

        for (WebElement product : recentProducts) {
            if (product.getText().equals(productName)) {
                productIsInList = true;
                break;
            }
        }
        assertTrue(productIsInList);
    }

    @Then("^I see product \"([^\"]*)\" in recently viewed products page")
    public void iSeeProductInRecentOnRecentlyViewedPage(String productName) {
        driver.get("https://demowebshop.tricentis.com/recentlyviewedproducts");
        List<WebElement> recentProducts = driver.findElements(By.cssSelector(".product-title"));
        boolean productIsInList = false;

        for (WebElement product : recentProducts) {
            if (product.getText().equals(productName)) {
                productIsInList = true;
                break;
            }
        }
        assertTrue(productIsInList);
    }

    @Then("^I don't see product \"([^\"]*)\" in recently viewed products on homepage")
    public void iDontSeeProductInRecentOnHomepage(String productName) {
        driver.get("https://demowebshop.tricentis.com/");
        List<WebElement> recentProducts = driver.findElements(By.cssSelector(".product-name"));
        boolean productIsInList = false;

        for (WebElement product : recentProducts) {
            if (product.getText().equals(productName)) {
                productIsInList = true;
                break;
            }
        }
        assertFalse(productIsInList);
    }

    @Then("^I don't see product \"([^\"]*)\" in recently viewed products page")
    public void iDontSeeProductInRecentOnRecentlyViewedPage(String productName) {
        driver.get("https://demowebshop.tricentis.com/recentlyviewedproducts");
        List<WebElement> recentProducts = driver.findElements(By.cssSelector(".product-title"));
        boolean productIsInList = false;

        for (WebElement product : recentProducts) {
            if (product.getText().equals(productName)) {
                productIsInList = true;
                break;
            }
        }
        assertFalse(productIsInList);
    }

    @When("^I visit 4 different product pages$")
    public void iVisitDifferentProductPages() {
        driver.get("https://demowebshop.tricentis.com/desktop-pc");
        driver.get("https://demowebshop.tricentis.com/camcorder");
        driver.get("https://demowebshop.tricentis.com/casual-belt");
        driver.get("https://demowebshop.tricentis.com/album-3");
    }

    @And("^I see 6 products in featured products section$")
    public void iSeeSixProductsInFeaturedProductsSection() {
        List<WebElement> featuredProducts = driver.findElements(By.cssSelector(".product-title"));
        assertEquals(6, featuredProducts.size());
    }

    @When("^I click on featured product: \"([^\"]*)\"$")
    public void iClickOnFeaturedProduct(String productName) {
        driver.findElement(By.xpath("//*[@class='product-title']/a[text()='"+productName+"']")).click();
    }

    @When("^I click on add to cart button for \"([^\"]*)\"$")
    public void iClickOnAddToCartButton(String productName) throws Exception{
        WebElement productItem = driver.findElement(By.xpath("//div[@class='product-item'][.//a[contains(text(), '"+productName+"')]]"));
        WebElement addToCartButton = productItem.findElement(By.cssSelector("input.product-box-add-to-cart-button"));

        addToCartButton.click();
        Thread.sleep(3000);
    }

    @Then("^I see product \"([^\"]*)\" in shopping cart$")
    public void iSeeProductInShoppingCart(String productName) throws Exception{
        driver.get("https://demowebshop.tricentis.com/cart");

        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".product-name a"));
        boolean productIsInCart = false;

        for (WebElement product : cartProducts) {
            if (product.getText().equals(productName)) {
                productIsInCart = true;
                break;
            }
        }
        assertTrue(productIsInCart);
    }
}
