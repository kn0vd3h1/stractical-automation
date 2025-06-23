Feature: Home Page Tests

  Scenario: User successfully navigates to Car Insurance landing page via navigation bar menu
    Given Open landing page
    When User hovers pointer over "carInsurance" vertical in the navigation bar menu
    And User clicks on Car Insurance dropdown option
    Then the Car Insurance page is displayed

  Scenario: User successfully navigates to Credit Card landing page via navigation bar menu
    Given Open landing page
    When User hovers pointer over "creditCard" vertical in the navigation bar menu
    And User clicks on Credit Card dropdown option
    Then the Credit Card page is displayed

  Scenario: User successfully navigates to Personal Loan landing page via navigation bar menu
    Given Open landing page
    When User hovers pointer over "personalLoan" vertical in the navigation bar menu
    And User clicks on Personal Loans dropdown option
    Then the Personal Loans page is displayed

#  Scenario: User successfully navigates to Articles landing page via navigation bar menu
#    Given Open landing page
#    When User hovers pointer over "articles" vertical in the navigation bar menu
#    And Click on All Articles dropdown option
#    Then the All Articles page is displayed

  Scenario: User successfully navigates to About Us landing page via navigation bar menu
    Given Open landing page
    When User hovers pointer over "aboutUs" vertical in the navigation bar menu
    Then the About Us page is displayed

  Scenario: User successfully navigates to Contact Us modal via navigation bar menu
    Given Open landing page
    When User hovers pointer over "talkToUs" vertical in the navigation bar menu
    Then the Talk To Us Section is displayed

    #  - Privacy
  Scenario: User successfully navigates to Privacy and Policy page via footer menu
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks on Privacy Policy
    Then the Privacy Policy page is displayed

    #  - Terms
  Scenario: User successfully navigates to Terms and Conditions page via footer menu
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks on Terms & Conditions
    Then the Terms & Conditions page is displayed

  Scenario: User successfully navigates to homepage with complete page sections
    Given Open landing page
    Then Homepage headline and sub headline is displayed
    Then Homepage partners bar is displayed
    Then Homepage Youtube video section is displayed
    Then Homepage Latest Articles is displayed
    Then Homepage Moneymax is Accredited by Top Institutions section is displayed
    Then Homepage testimonial section is displayed
    Then Homepage business model section is displayed
    Then Homepage newsletter section is displayed
    Then Homepage footer section is displayed
    Then Homepage social media bar section is displayed

  Scenario: User successfully navigates to MoneyMax Homepage via MoneyMax logo in CI landing p
    Given Open landing page
    When User hovers pointer over "carInsurance" vertical in the navigation bar menu
    And User clicks on Car Insurance dropdown option
    And the Car Insurance page is displayed
    And User clicks the MoneyMax logo
    Then Homepage headline and sub headline is displayed

  Scenario: User successfully navigates to MoneyMax homepage via MoneyMax logo in CC landing page
    Given Open landing page
    When User hovers pointer over "creditCard" vertical in the navigation bar menu
    And User clicks on Credit Card dropdown option
    And the Credit Card page is displayed
    And User clicks the MoneyMax logo
    Then Homepage headline and sub headline is displayed

  Scenario: User successfully navigates to MoneyMax homepage via MoneyMax logo in Personal Loan landing page
    Given Open landing page
    When User hovers pointer over "personalLoan" vertical in the navigation bar menu
    And User clicks on Personal Loans dropdown option
    And the Personal Loans page is displayed
    And User clicks the MoneyMax logo
    Then Homepage headline and sub headline is displayed

#  Scenario: User successfully navigates to MoneyMax homepage via MoneyMax logo in Articles page
#    Given Open landing page
#    When User hovers pointer over "articles" vertical in the navigation bar menu
#    And Click on All Articles dropdown option
#    And the All Articles page is displayed
#    And User clicks the MoneyMax logo
#    Then Homepage headline and sub headline is displayed

  Scenario: Car Insurance Landing Page
    Given Open landing page
    When Click on CI CTA button
    Then Verify CI page displayed

  Scenario: Credit Cards Landing Page
    Given Open landing page
    When Click on CC CTA button
    Then Credit Card result page is displayed

  Scenario: Personal Loans Landing Page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    Then Verify PL Funnel Page

  Scenario: OR/CR Loan Landing Page
    Given Open landing page
    When Click on ORCRLoan CTA button
    Then Verify ORCR Loan page displayed

  @desktop @mobile
  Scenario: PH follow us Newsletter subscription
    Given Open landing page
    When Check newsletter subscription page is displayed
    And Enter a invalid email address "test123"
    And Check validation Messages is displayed
    And Enter and submit a valid email address "refapp.automation@gmail.com"
    Then Verify Newsletter subscription successful message is displayed
