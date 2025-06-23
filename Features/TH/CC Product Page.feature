
Feature: moneyguru.co.th CC Product Page

  @cc
  Scenario: Ensure user can load Credit Card Product Page Augmented
    Given Open moneyguru Credit Card page "/credit-card/all"
    When Click on any Product Name
    Then Verify the augmented version shown in the url

  @cc
  Scenario: Ensure user can load Credit Card Product Page Standalone
    Given Open Credit Card Partner page "/credit-card/partners/citibank/"
    When Click on any Product Image
    Then Verify the standalone version shown in the url

  @cc
  Scenario Outline: Ensure Apply button works on Product page
    Given Open the Credit Card Product page "<url>"
    When Click on Apply CTA
    Then Verify the Personal Information Form is displayed
    Examples:
      | url                                          |
      | /credit-card/product/citibank/citi-cash-back |
      | /credit-card/product/citibank/citi-cash-back |

  @cc
  Scenario Outline: Ensure Apply button on the button works
    Given Open the Credit Card Product page "<url>"
    When Scroll down until apply button bar appears
    And Click on Apply CTA
    Then Verify the Personal Information Form is displayed
    Examples:
      | url                                           |
      | /credit-card/product/citibank/citi-cash-back  |
      | /credit-card/product/citibank/citi-cash-back  |

  @CCProductDetails
  Scenario Outline: Verify the Product Details of Credit Card Information is displayed correctly
    Given Open the Credit Card Product page "<url>"
    When Hover pointer into Credit Card Image
    Then Verify The following Product Detail Credit card Information are displayed correctly:
      | Product description title     |
      | Product description paragraph |
      | Card image                    |
      | Minimum monthly income        |
      | Interest per year             |
      | Annual fee                    |
    Examples:
      | url                                          |
      | /credit-card/product/citibank/citi-cash-back |
      | /credit-card/product/citibank/citi-cash-back |

  @CCProductDetails
  Scenario Outline: Verify the details of Credit Card Information Section
    Given Open the Credit Card Product page "<url>"
    When Scroll down until apply button bar appears
    And Click Credit Card Information tab
    Then Verify should be navigated to Credit Card Information section
    And Verify Credit Card Information as section titles is displayed
    And Verify The following Details Credit Card Information :
      | Information Title       |
      | Information Description |
    Examples:
      | url                                          |
      | /credit-card/product/citibank/citi-cash-back |
      | /credit-card/product/citibank/citi-cash-back |

  @CCProductDetails
  Scenario: Verify the details of Credit Qualifications Section  in standalone version is displayed correctly
    Given Open the Credit Card Product page in standalone version "/credit-card/product/citibank/citi-cash-back"
    When Scroll down until apply button bar appears
    And Click Credit Card applicant Qualifications tab
    Then Verify should be navigated to Credit Card applicant Qualifications section
    And Verify Property as section title is displayed
    And Verify The following Details Credit Card applicant Qualifications:
      | Minimum age requirement                      |
      | Minimum age requirement (supplementary card) |
      | Minimum monthly income                       |
      | Landline number                              |

  @CCProductDetails
  Scenario Outline: Verify the details of Fees and Expenses Section
    Given Open the Credit Card Product page "<url>"
    When Scroll down until apply button bar appears
    And Click Fees & Expenses tab
    Then Verify should be navigated to Fees & Expenses section
    And Verify Fees & Expenses as section titles is displayed
    And Verify The following Details Fees & Expenses :
      | Entrance fee                                  |
      | Annual fee                                    |
      | Interest (per year)                           |
      | Cash withdrawal fee                           |
      | Minimum payment                               |
      | Annual fee waived When having spending amount |
    Examples:
      | url                                          |
      | /credit-card/product/citibank/citi-cash-back |
      | /credit-card/product/citibank/citi-cash-back |

  @CCProductDetails
  Scenario Outline: Verify the details of FAQ Section is displayed correctly
    Given Open the Credit Card Product page "<url>"
    When Scroll down until apply button bar appears
    And Click Frequently asked questions tab
    Then Verify should be navigated to Frequently asked questions section
    And Verify Frequently asked questions as section titles is displayed
    And Verify Question Title and Answer Description on Frequently asked questions
    Examples:
      | url                                          |
      | /credit-card/product/citibank/citi-cash-back |
      | /credit-card/product/citibank/citi-cash-back |


