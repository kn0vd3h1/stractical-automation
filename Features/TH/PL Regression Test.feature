Feature: PL Regression Test


  @pl
  Scenario: Create Personal Loans
    Given Open landing page
    When Click on PL CTA button
    And Verify the Personal Loans funnel page appears
    And select "Private company employee" as career question with click the dropdown
    And select "More than 6 months - 1 year" as Working age question
    And fill "100000" in Monthly income field
    And fill "20000" in Loan amount needed
    And select "18 months" as Loan borrowing period with click the dropdown
    And Click on To Proceed button then wait for it to change to the Loan Result page
    And Click on the filter PL "TH.MNG.CITI.CitiBank"
    And click Register Now on any data in the given list
    And Verify PI form appearance
    And Enter Personal Information with First Name "TestPL" and Lastname "ResultPLTesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "tespl" and PromoCode ""
    And Check I agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then verify loan redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser

  @pl
  Scenario: TH Personal Loans Car registration loan
    Given Open landing page
    When Click on PL CTA button
    And Verify the Personal Loans funnel page appears
    And Click on Car registration loan
    And Click product list to see product details
    And Verify CarforCash product detail
    And Click Submit Car Loan
    Then verify Car Loan redirect site
#    And Close browser

  @pl
  Scenario: TH PL Promotion Submission
    Given Open landing page
    When Scroll down and verify categories of banner promotions
    And Click on PL CTA Promotions section
    And Click on Details Product "TH.MNG.PL.KK0022.KKPersonalLoan" Promotions
    And Click on Get Promotion button and PI Form popup appears
    And Enter Personal Information with First Name "TestPL" and Lastname "PromotionsPLTesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "220" and PromoCode ""
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then verify loan redirect site promotions
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser
