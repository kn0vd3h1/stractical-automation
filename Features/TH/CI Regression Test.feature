Feature: CI Regression Test


  @ci
  Scenario: Car Insurance Run Submission
    Given Open landing page
    When Click on CI CTA button
    And Click on Get a free quote button on CI landing page
    And Verify the funnel Page appears
    And Enter your car's details with click the dropdown: "Toyota", "Camry", "2007" and "Sedan 4dr E Auto 4sp Front Wheel Drive 2.0i"
    And Enter your specify the nature of the car used by select "Personal" as Car usage characteristic question and "1" as The type of car insurance you need
    And Click on To Proceed button
    And Verify PI form appearance
    And Enter Personal Information with First Name "TestCi" and Lastname "ResultCITesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "tesci" and PromoCode "test"
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    And Click Apply Now button on any data in the given list
    Then the application success page will be displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser


  @ci
  Scenario: TH CI Promotion Submission
    Given Open landing page
    When Scroll down and verify categories of banner promotions
    When Click on CI CTA Promotions section
    And Click on Details Product "TH.MNG.CI" Promotions
    And Click on Get Promotion button on Top Promotion Detail and PI Form popup appears
    And Enter Personal Information with First Name "TestCi" and Lastname "PromotionsCITesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "tesci" and PromoCode ""
    And Enter your car's details with click the dropdown: "Toyota", "Camry", and "2015"
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then the application success page will be displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser
