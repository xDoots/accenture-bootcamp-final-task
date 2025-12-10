Feature: Footer section
  I want to test that footer is visible on all pages, and that each footer link works correctly

  Background:
    Given I am logged in

    # Check footer visibility on various sections of the website
  Scenario Outline: footer is visible
    When I navigate to page: "<pageurl>"
    Then I can see footer section

    Examples:
      | pageurl                                            |
      | https://demowebshop.tricentis.com/                 |
      | https://demowebshop.tricentis.com/books            |
      | https://demowebshop.tricentis.com/tricentis        |
      | https://demowebshop.tricentis.com/register         |
      | https://demowebshop.tricentis.com/login            |
      | https://demowebshop.tricentis.com/passwordrecovery |

    # Check footer link functionality, and footer visibility on the reached pages
  Scenario Outline: footer links navigation
    When I click footer link: "<link>"
    Then I am navigated to correct page: "<websiteurl>"
    And I can see footer section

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
    When I click footer link: "<link>"
    Then I am navigated to correct page in new tab: "<websiteurl>"

    # Issues:
    # RSS leads to broken page
    # Youtube leads to cookies page, before accessing the actual youtube page
    # Google+ is discontinued
    @bug
    Examples:
      | link     | websiteurl                                   |
      | Facebook | https://www.facebook.com/nopCommerce         |
      | Twitter  | https://x.com/nopCommerce                    |
      | RSS      | https://demowebshop.tricentis.com/news/rss/1 |
      | YouTube  | https://www.youtube.com/user/nopCommerce     |
      | Google+  | https://plus.google.com/+nopcommerce         |
