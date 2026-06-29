Feature: Search and Place an order for Products

  @PlaceOrder
  Scenario Outline: Search experience for the user in both home and Checkout page.

    Given User is on GreenCart Landing Page
    When User search with ShortName <Name> and extracted the actual name of the product
    And Added "3" items to the selected product to the cart
    Then User proceeds to the checkout Page and validate the name of item in the checkout page
    And verify if user can see promocode apply button and Place the order button is displayed.
    And Verify if the quantity on checkout page matches with the landing page
# used to provide and test multiple or list of parameters.
    Examples:
      |Name|
      |Tom |
      |Cauli|
