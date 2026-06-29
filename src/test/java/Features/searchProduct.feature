Feature: Search and Place an order for Products

  @OffersPage
  Scenario Outline: Search experience for the user in both home and offer page.

    Given User is on GreenCart Landing Page
    When User search with ShortName <Name> and extracted the actual name of the product
    Then User searched for the <Name> shortname in the Offers page
    And validate product name in offers page matches with Landing Page
# used to provide and test multiple or list of parameters.
    Examples:
      |Name|
      |Tom|

