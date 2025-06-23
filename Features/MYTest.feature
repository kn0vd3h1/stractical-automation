Feature: CC/PL/TI/HSBC Submit data

  @pl
  Scenario: PL Results Page - Filter and Apply Alliance
    Given Open landing page
    When Click on PL CTA button
    And Verify PL Funnel Page
    And Enter with Loan Amount "50000"
    * Select "2 years / 24 months" for Loan Tenure
    * Click Get Result Button
    And Verify PL Result Page
    * Click Filter "Alliance Bank" checkbox
    * Click Apply Now button on loan with name "Medical Loan - Bariatric Surgery"
    And Verify PL Application Form Step 1
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Loan Information form
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "Below RM 2,000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL
#    And Close browser

  @cc
  Scenario: CC Partners Page Submit - HSBC Lead
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "HSBC" Logo button
    And Verify "credit-card" "hsbc" Partner Page
    And Click Apply Now button on Partner "CC" with name "HSBC Amanah MPower Visa Platinum Credit Card-i"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "1000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
#    And Close browser

  @pl
  Scenario: PL Partners Page - Apply - CITI - DOB
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "Citibank" Logo button
    And Verify "personal-loan" "citibank" Partner Page
    And Click Apply Now button on Partner "PL" with name "Personal Loan"
    And Verify PL Application Form Step 1
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Loan Information form
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
    * Select "10/08/1991" for Date of Birth
    * Enter with IC Number "910123333333"
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "Below RM 2,000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page Redirect
#    And Close browser
