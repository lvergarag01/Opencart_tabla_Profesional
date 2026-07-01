Feature: Validate OpenCart product codes

  As a QA engineer
  I want to validate product codes from the product detail page
  So that catalog information is verified automatically

  Scenario Outline: Validate product code
    Given the user opens OpenCart
    When the user opens product <product>
    Then the product code should be <code>

    Examples:
      | product           | code                     |
      | MacBook           | Product Code: Product 16 |
      | iPhone            | Product Code: product 11 |
      | Apple Cinema 30   | Product Code: Product 15 |
      | Canon EOS 5D      | Product Code: Product 3  |
