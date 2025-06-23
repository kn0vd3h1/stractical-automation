Feature: CC Regression Test

  @cc
  Scenario: Submission of Credit Card Non Personal Information
    Given Open landing page
    When Click on CC CTA button
    And Verify the Credit Card Page appears
    And Click on the Show Only "Citibank"
    And click Apply Now on any data in the given list
    Then verify redirect site
#    And Close browser

  @cc
  Scenario: Submission of Credit Card with Personal Information
    Given Open landing page
    When Click on CC CTA button
    And Verify the Credit Card Page appears
    And Click on the Show Only "UOB"
    And click Apply Now on any data in the given list
    And Verify PI form appearance
    And Enter Personal Information with First Name "TestCC" and Lastname "ResultTesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "220" and PromoCode "test"
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser

  @cc
  Scenario: TH CC Promotion Submission
    Given Open landing page
    When Scroll down and verify categories of banner promotions
    And Click on CC CTA Promotions section
    And Click on Details Product "TH.MNG.CC.KTC0009.KTCCashBackPlatinumMastercard" Promotions
    And Click on CC Get Promotion button and PI Form popup appears
    And Enter Personal Information with First Name "TestCC" and Lastname "PromotionsCCTesting" and Email "refapp.automation@gmail.com" and Phone Number "(008) 654-321" and LineIDorRangeIncome "220" and PromoCode ""
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then verify redirect site Promotions
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    And Close browser

  Scenario: TH User verify CC Result select Category
    Given Open landing page
    When Click on CC CTA button
    And Verify the Credit Card Page appears
    And User Select Category CC Result "เติมน้ำมัน"
    Then User verifies that the selected category matches "fuel"
    And User Select Category CC Result "ผ่อน 0%"
    Then User verifies that the selected category matches "installment"
    And User Select Category CC Result "สุขภาพ/กีฬา"
    Then User verifies that the selected category matches "health-sport"
    And User Select Category CC Result "ท่องเที่ยว"
    Then User verifies that the selected category matches "travel"
    And User Select Category CC Result "ช้อปปิ้ง/ร้านอาหาร"
    Then User verifies that the selected category matches "shopping-dining"
