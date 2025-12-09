Feature: Footer section
  I want to test that footer is visible on all pages, and that each footer link works correctly

  Scenario Outline: footer links navigation
    Given I am logged in
    And I am on the home page
    When I click footer link: "<link>"
    Then I am navigated to correct page: "<websiteurl>"

    Examples:
      | link                     | websiteurl                                               |
      | Sitemap                  | https://demowebshop.tricentis.com/sitemap                |
      | Shipping & Returns       | https://demowebshop.tricentis.com/shipping-returns       |
      | Privacy Notice           | https://demowebshop.tricentis.com/privacy-policy         |
      | Conditions of Use        | https://demowebshop.tricentis.com/conditions-of-use      |
      | About us                 | https://demowebshop.tricentis.com/about-us               |
      | Contact us               | https://demowebshop.tricentis.com/contactus              |
      | Search                   | https://demowebshop.tricentis.com/search                 |
      | News                     | https://demowebshop.tricentis.com/news                   |
      | Blog                     | https://demowebshop.tricentis.com/blog                   |
      | Recently viewed products | https://demowebshop.tricentis.com/recentlyviewedproducts |
      | Compare products list    | https://demowebshop.tricentis.com/compareproducts        |
      | New products             | https://demowebshop.tricentis.com/newproducts            |
      | My account               | https://demowebshop.tricentis.com/customer/info          |
      | Orders                   | https://demowebshop.tricentis.com/customer/orders        |
      | Addresses                | https://demowebshop.tricentis.com/customer/addresses     |
      | Shopping cart            | https://demowebshop.tricentis.com/cart                   |
      | Wishlist                 | https://demowebshop.tricentis.com/wishlist               |

    # Social media links open in a new tab
  Scenario Outline: footer links navigation in new tab
    Given I am logged in
    And I am on the home page
    When I click footer link: "<link>"
    Then I am navigated to correct page in new tab: "<website>"

    # Issues:
    # RSS leads to broken page
    # Youtube leads to cookies page, before accessing the actual youtube page
    # Google+ is discontinued
    @bug
    Examples:
      | link     | website                                      |
      | Facebook | https://www.facebook.com/nopCommerce         |
      | Twitter  | https://x.com/nopCommerce                    |
      | RSS      | https://demowebshop.tricentis.com/news/rss/1 |
      | YouTube  | https://www.youtube.com/user/nopCommerce     |
      | Google+  | https://plus.google.com/+nopcommerce         |


  Scenario: footer is visible
    Given I am on enter a number page
    When I enter number: 72
    And I click submit
    Then I see popup message: "Square root of 72 is 8.49"
    And I don't see error message