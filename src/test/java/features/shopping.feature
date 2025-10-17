Feature: PrestaShop shopping Flow

  Scenario: Verify user can search and add item to cart
    Given User opens the PrestaShop demo site
    When User creates an account
    And User searches for notebook
    And User selects the first search result
    Then The product should have an image
    And User adds the product to the cart
    Then User navigates to the cart and verify the product is added
