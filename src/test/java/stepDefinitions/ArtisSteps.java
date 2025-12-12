package stepDefinitions;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.SecureRandom;
import java.util.List;

import static org.junit.Assert.*;

public class ArtisSteps {
    private WebDriver driver;

    public ArtisSteps() {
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
        driver.findElement(By.id("Email")).sendKeys("artis@test.lv");
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys("testpass");
        driver.findElement(By.cssSelector(".login-button")).click();
    }

    @Then("^I log out user$")
    public void iLogOutUser() {
        driver.findElement(By.cssSelector(".ico-logout")).click();
    }

    // footer
    @When("^I click footer link: \"([^\"]*)\"$")
    public void iClickFooterLink(String link) throws Throwable {
        driver.findElement(By.xpath("//div[@class='footer']//a[text()='" + link + "']")).click();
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

    String voteCountBefore; //stores vote count

    @Then("^I see vote results$")
    public void iSeeVoteResults() {
        WebDriverWait wait = new WebDriverWait(driver, 5);

        WebElement voteResults = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".poll-results")));
        assertTrue(voteResults.isDisplayed());

        // finding the vote count for answer: Excellent
        WebElement excellent = driver.findElement(By.xpath("//li[contains(@class,'answer') and contains(text(),'Excellent')]"));
        String text = excellent.getText();
        System.out.println("TEXT IS:" + text);
        voteCountBefore = text.substring(text.indexOf("(") + 1, text.indexOf(" vote"));
    }

    @Then("^I see vote results with increased count$")
    public void iSeeIncreasedVoteCount() {
        WebDriverWait wait = new WebDriverWait(driver, 5);

        WebElement voteResults = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".poll-results")));
        assertTrue(voteResults.isDisplayed());

        // finding the vote count for answer: Excellent
        WebElement excellent = driver.findElement(By.xpath("//li[contains(@class,'answer') and contains(text(),'Excellent')]"));
        String text = excellent.getText();
        System.out.println("TEXT IS:" + text);
        String voteCountAfter = text.substring(text.indexOf("(") + 1, text.indexOf(" vote"));

        assertTrue(Integer.parseInt(voteCountAfter) > Integer.parseInt(voteCountBefore));
        System.out.println("Vote count before: " + voteCountBefore);
        System.out.println("Vote count after: " + voteCountAfter);
    }


    @When("^I click vote answer: \"([^\"]*)\"$")
    public void iClickVoteAnswer(String answer) {
        driver.findElement(By.xpath("//label[.='" + answer + "']")).click();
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
        driver.findElement(By.xpath("//*[@class='product-title']/a[text()='" + productName + "']")).click();
    }

    @When("^I click on add to cart button for \"([^\"]*)\"$")
    public void iClickOnAddToCartButton(String productName) throws Exception {
        WebElement productItem = driver.findElement(By.xpath("//div[@class='product-item'][.//a[contains(text(), '" + productName + "')]]"));
        WebElement addToCartButton = productItem.findElement(By.cssSelector("input.product-box-add-to-cart-button"));

        addToCartButton.click();
        Thread.sleep(3000);
    }

    @Then("^I see product \"([^\"]*)\" in shopping cart$")
    public void iSeeProductInShoppingCart(String productName) {
        driver.get("https://demowebshop.tricentis.com/cart");

        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".product-name"));
        boolean productIsInCart = false;

        for (WebElement product : cartProducts) {
            if (product.getText().equals(productName)) {
                productIsInCart = true;
                break;
            }
        }
        assertTrue(productIsInCart);
    }

    @And("^Carousel item rotates$")
    public void carouselRotatesByItself() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement firstItem = driver.findElement(By.cssSelector(".nivo-caption"));
        String firstItemText = firstItem.getText();

        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.cssSelector(".nivo-caption"), firstItemText)));
        } catch (TimeoutException e) {
            // Continue code execution, even if carousel doesn't rotate
        }

        WebElement secondItem = driver.findElement(By.cssSelector(".nivo-caption"));
        String secondItemText = secondItem.getText();

        System.out.println("First item: " + firstItemText);
        System.out.println("Second item: " + secondItemText);

        assertNotEquals(firstItemText, secondItemText);
    }

    @Then("^Carousel item doesn't rotate$")
    public void carouselDoesntRotateByItself() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement firstItem = driver.findElement(By.cssSelector(".nivo-caption"));
        String firstItemText = firstItem.getText();

        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.cssSelector(".nivo-caption"), firstItemText)));
        } catch (TimeoutException e) {
            // Continue code execution, even if carousel doesn't rotate
        }

        WebElement secondItem = driver.findElement(By.cssSelector(".nivo-caption"));
        String secondItemText = secondItem.getText();

        System.out.println("First item: " + firstItemText);
        System.out.println("Second item: " + secondItemText);

        assertEquals(firstItemText, secondItemText);
    }

    @When("^I hover cursor over carousel$")
    public void iHoverCursorOverCarousel() {
        WebElement carousel = driver.findElement(By.id("nivo-slider"));
        new Actions(driver).moveToElement(carousel).perform();
    }

    @When("^I move cursor away from carousel$")
    public void iMoveCursorAwayFromCarousel() {
        //moves curser to header (away from carousel)
        WebElement header = driver.findElement(By.cssSelector(".header"));
        new Actions(driver).moveToElement(header).perform();
    }

    String firstActiveItemText;  // stores active carousel item before clicking navigation button

    @And("^I see active carousel item$")
    public void iSeeActiveCarouselItem() throws Exception {
        WebElement activeItem = driver.findElement(By.cssSelector(".nivo-caption"));
        firstActiveItemText = activeItem.getText();
        //Thread.sleep(1000);
    }

    @When("^I click carousel button: \"([^\"]*)\"$")
    public void iClickCarouselButton(String button) {
        //not active, to avoid the "nivo-control active" button
        WebElement navButton = driver.findElement(By.cssSelector("." + button + ":not(.active)"));
        navButton.click();
    }

    @Then("^Carousel item changes$")
    public void carouselItemChanges() throws Exception {
        Thread.sleep(1000);
        WebElement activeItem = driver.findElement(By.cssSelector(".nivo-caption"));
        String secondActiveItemText = activeItem.getText();

        System.out.println("First active item: " + firstActiveItemText);
        System.out.println("Second active item: " + secondActiveItemText);

        assertNotEquals(firstActiveItemText, secondActiveItemText);
    }

}
