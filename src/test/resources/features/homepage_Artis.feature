Feature: Home page
  I want to check that elements on home page are visible and work correctly

  # Check newsletter subscription functionality
  Scenario: newsletter empty input field
    Given I am on the home page
    When I click subscribe button
    Then I see result message: "Enter valid email"

  Scenario: newsletter invalid email input
    Given I am on the home page
    When I enter subscription email: "abcd"
    And I click subscribe button
    Then I see result message: "Enter valid email"

  Scenario: newsletter valid email input
    Given I am on the home page
    When I enter subscription email: "artis@test.lv"
    And I click subscribe button
    Then I see result message: "Thank you for signing up! A verification email has been sent. We appreciate your interest."

  # Check community poll functionality
  Scenario: community poll voting without selecting an answer
    Given I am on the home page
    When I click vote button
    Then I see vote popup error message: "Please select an answer"

  Scenario: community poll voting without logging in
    Given I am on the home page
    When I click vote answer: "Excellent"
    And I click vote button
    Then I see vote error message: "Only registered users can vote."

  Scenario: community poll voting after logging in
    Given I am logged in new user
    And I am on the home page
    When I click vote answer: "Excellent"
    And I click vote button
    Then I see vote results

  Scenario: community poll vote count increases after voting
    Given I am logged in new user
    And I am on the home page
    And I click vote answer: "Excellent"
    And I click vote button
    And I see vote results
    Then I log out user
    And I am logged in new user
    And I am on the home page
    And I click vote answer: "Excellent"
    And I click vote button
    Then I see vote results with increased count


  # Recently viewed products section
  Scenario Outline: product visible in recently viewed products
    When I visit product page: "<producturl>"
    Then I see product "<product>" in recently viewed products on homepage
    And I see product "<product>" in recently viewed products page

    Examples:
      | product               | producturl                                              |
      | Fiction               | https://demowebshop.tricentis.com/fiction               |
      | Elite Desktop PC      | https://demowebshop.tricentis.com/desktop-pc            |
      | Camcorder             | https://demowebshop.tricentis.com/camcorder             |
      | Casual Golf Belt      | https://demowebshop.tricentis.com/casual-belt           |
      | 3rd Album             | https://demowebshop.tricentis.com/album-3               |
      | Diamond Pave Earrings | https://demowebshop.tricentis.com/diamond-pave-earrings |
      | $5 Virtual Gift Card  | https://demowebshop.tricentis.com/5-virtual-gift-card   |

  Scenario: recently viewed products capacity
    Given I visit product page: "https://demowebshop.tricentis.com/fiction"
    And I see product "Fiction" in recently viewed products on homepage
    And I see product "Fiction" in recently viewed products page
    When I visit 4 different product pages
    Then I don't see product "Fiction" in recently viewed products on homepage
    And I don't see product "Fiction" in recently viewed products page

  # Featured products section
  Scenario: featured products navigation
    Given I am on the home page
    And I see 6 products in featured products section
    When I click on featured product: "$25 Virtual Gift Card"
    Then I am navigated to correct page: "https://demowebshop.tricentis.com/25-virtual-gift-card"

  # Add to cart button does not add the product to cart, instead navigates to product page
  @bug
  Scenario: featured products add to cart
    Given I am on the home page
    When I click on add to cart button for "Simple Computer"
    Then I see product "Simple Computer" in shopping cart

  # Item carousel tests
  Scenario: item carousel rotation stops on hover
    Given I am on the home page
    And Carousel item rotates
    When I hover cursor over carousel
    Then Carousel item doesn't rotate

  Scenario: item carousel rotation resumes after stopping hover
    Given I am on the home page
    And I hover cursor over carousel
    And Carousel item doesn't rotate
    When I move cursor away from carousel
    Then Carousel item rotates

  Scenario Outline: item carousel navigation buttons
    Given I am on the home page
    And I see active carousel item
    When I click carousel button: "<button>"
    Then Carousel item changes

    Examples:
      | button       |
      | nivo-control |
      | nivo-prevNav |
      | nivo-nextNav |