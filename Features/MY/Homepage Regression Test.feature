Feature: Homepage Regression Test

  @cc @desktop @mobile
  Scenario: CC Navigation bar redirection - Desktop / Mobile
    Given Open landing page
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "All Credit Cards" dropdown option
    Then Verify url "/credit-card/all" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Best Deals" dropdown option
    Then Verify url "/credit-card" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Cashback" dropdown option
    Then Verify url "/credit-card/cashback" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Rewards" dropdown option
    Then Verify url "/credit-card/rewards" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Airmiles" dropdown option
    Then Verify url "/credit-card/airmiles" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "No Annual Fee" dropdown option
    Then Verify url "/credit-card/no-annual-fee" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Islamic" dropdown option
    Then Verify url "/credit-card/islamic" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on "Balance Transfer" dropdown option
    Then Verify url "/credit-card/balance-transfer" page is displayed
#    When Hover pointer over "Credit Cards" menu in the navigation bar
#    And Click on "Best Credit Cards For Me" dropdown option
#    Then Verify url "/financial-health-check" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on PL or CC or CI or TI "Guide" drop down option
    Then Verify url "/credit-card#guide" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on PL or CC or CI or TI "FAQ" drop down option
    Then Verify url "/credit-card#faq" page is displayed
    When Hover pointer over "Credit Cards" menu in the navigation bar
    And Click on PL or CC or CI or TI "Promotions" drop down option
    Then Verify url "promotions" page is displayed


  @pl @desktop @mobile
  Scenario: PL Navigation bar redirection - Desktop / Mobile
    Given Open landing page
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on "All Personal Loans" dropdown option
    Then Verify url "/personal-loan" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on "Fast Approval" dropdown option
    Then Verify url "/personal-loan/fast-approval" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on "Low Income" dropdown option
    Then Verify url "/personal-loan/low-income" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on "Debt Consolidation" dropdown option
    Then Verify url "/personal-loan/debt-consolidation" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on PL or CC or CI or TI "Islamic" drop down option
    Then Verify url "/personal-loan/islamic" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on PL or CC or CI or TI "Guide" drop down option
    Then Verify url "/personal-loan#guide" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on PL or CC or CI or TI "FAQ" drop down option
    Then Verify url "/personal-loan#faq" page is displayed
    When Hover pointer over "Personal Loans" menu in the navigation bar
    And Click on PL or CC or CI or TI "Promotions" drop down option
    Then Verify url "/personal-loan/promotions" page is displayed


  @ci @desktop @mobile
  Scenario: CI Navigation bar redirection - Desktop/Mobile
    Given Open landing page
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on "Car Insurance" dropdown option
    Then Verify url "/car-insurance" page is displayed
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on "Car Insurance Promotions" dropdown option
    Then Verify url "/car-insurance/promotions" page is displayed


  @ti @desktop @mobile
  Scenario: TI Navigation bar redirection - Desktop / Mobile
    Given Open landing page
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on "Travel Insurance" dropdown option
    Then Verify url "/travel-insurance" page is displayed
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on PL or CC or CI or TI "Guide" drop down option
    Then Verify url "/travel-insurance#guide" page is displayed
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on PL or CC or CI or TI "FAQ" drop down option
    Then Verify url "/travel-insurance#faq" page is displayed
    When Hover pointer over "Insurance" menu in the navigation bar
    And Click on "Travel Insurance Promotions" dropdown option
    Then Verify url "/travel-insurance/promotions" page is displayed


  # This only applicable for Desktop and not Mobile (Articles)
  @articles @desktop
  Scenario: Articles Navigation bar redirection
    Given Open landing page
    When Click on "Articles" navigation bar menu
    Then Verify url "/articles" page is displayed

  @aboutus @desktop @mobile
  Scenario: About Us Navigation bar redirection
    Given Open landing page
    When Click on "About Us" navigation bar menu
    Then Verify url "/about-us" page is displayed

  @contactus @desktop @mobile
  Scenario: Talk To Us Navigation bar
    Given Open landing page
    When Click on "TALK TO US" navigation bar menu
    Then Verify popup TALK TO US page is displayed

    #----------Article Category drop down redirection----------#

#  @cc @desktop @mobile
#  Scenario: CC Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Credit Card" article category drop down option
#    Then Verify url "/articles/credit-card" page is displayed
#
#  @pl @desktop @mobile
#  Scenario: PL Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Personal Loan" article category drop down option
#    Then Verify url "/articles/personal-loan" page is displayed
#
#  @ti @desktop @mobile
#  Scenario: TI Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Travel Insurance" article category drop down option
#    Then Verify url "/articles/travel-insurance" page is displayed
#
#  @ci @desktop @mobile
#  Scenario: CI Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Car Insurance" article category drop down option
#    Then Verify url "/articles/car-insurance" page is displayed
#
#  @desktop @mobile
#  Scenario: Money Tips Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Money Tips" article category drop down option
#    Then Verify url "/articles/money-tips" page is displayed
#
#  @desktop @mobile
#  Scenario: Debt Management Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Debt Management" article category drop down option
#    Then Verify url "/articles/debt-management" page is displayed
#
#  @desktop @mobile
#  Scenario: Travel & Lifestyle Article Category drop down redirection
#    Given Open landing page
#    When Hover pointer over "Articles" menu in the navigation bar
#    And Click on "Travel & Lifestyle" article category drop down option
#    Then Verify url "/articles/travel-lifestyle" page is displayed

     #----------Newsletter Subscription----------#

  @desktop @mobile
  Scenario: MY follow us Newsletter subscription
    Given Open landing page
    When Check newsletter subscription page is displayed
    And Enter a invalid email address "test123"
    And Check validation Messages is displayed
    And Enter and submit a valid email address "refapp.automation@gmail.com"
    Then Verify Newsletter subscription successful message is displayed

  #  - Privacy
  @desktop @mobile
  Scenario: Privacy Policy redirection
    Given Open landing page
    When Scroll into More menu in the Comparehero footer
    And Click on "Privacy Policy"
    Then Verify url "/about-us/privacy-policy" page is displayed

  #  - Terms and Conditions
 @desktop @mobile
  Scenario: Terms & Conditions redirection
    Given Open landing page
    When Scroll into More menu in the Comparehero footer
    And Click on "Terms and Conditions"
    Then Verify url "/about-us/terms-and-conditions" page is displayed

  Scenario: MY Car Insurance Landing Page
    Given Open landing page
    When Click on CI CTA button
    Then Verify the Car Insurance page is displayed with title "Best Car Insurance in Malaysia"

  Scenario: MY Credit Cards Landing Page
    Given Open landing page
    When Click on CC CTA button
    Then Verify CC Result Page

  Scenario: MY Personal Loans Landing Page
    Given Open landing page
    When Click on PL CTA button
    Then Verify PL Funnel Page

  Scenario: User successfully navigates to homepage with complete page sections
    Given Open landing page
    Then Homepage heading Image is displayed
    Then Homepage partners bar is displayed
    Then Homepage Latest Articles is displayed
    Then Homepage mission statement panel section is displayed
    Then Homepage testimonial section is displayed
    Then Homepage business model section is displayed
    Then Homepage newsletter section is dis played
    Then Homepage footer section is displayed
    Then Homepage social media bar section is displayed
