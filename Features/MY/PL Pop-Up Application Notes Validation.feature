Feature: PL Pop-Up Application Notes Validation

  Scenario: PL Result Page - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on PL CTA button
    And Verify PL Funnel Page
    And Enter with Loan Amount "50000"
    * Select "2 years / 24 months" for Loan Tenure
    * Click Get Result Button
    And Verify PL Result Page
    * Click Filter "Citibank" checkbox
    * Click Apply Now button on loan with name "Personal Loan"
#    And Verify Pop-Up Application Notes Validation Form
#    * Click Back Button
#    * Click Apply Now button on loan with name "Personal Loan"
#    * Click Continue Button
    And Verify PL Application Form Step 1
    * Select "Malaysian" as Nationality on Loan Information form
    * Enter with IC Number "910123333333"
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
#    * Select "10/08/1991" for Date of Birth
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL

  Scenario: PL Result Page - Verify Application Notes when Status is No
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
    * Enter with IC Number "910123333333"
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL

  Scenario: PL Partner Page - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "Citibank" Logo button
    And Verify "personal-loan" "citibank" Partner Page
    And Select "2 years / 24 months" for Loan Tenure Partner Page
    And Click Apply Now button on Partner "PL" with name "Personal Loan"
#    And Verify Pop-Up Application Notes Validation Form
#    * Click Back Button
#    * Click Apply Now button on Partner "PL" with name "Personal Loan"
#    * Click Continue Button
    And Verify PL Application Form Step 1
    * Select "Malaysian" as Nationality on Loan Information form
    * Enter with IC Number "910123333333"
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
#    * Select "10/08/1991" for Date of Birth
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL

  Scenario: PL Partner Page - Verify Application Notes when Status is No
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "HSBC" Logo button
    And Verify "personal-loan" "hsbc" Partner Page
    And Select "2 years / 24 months" for Loan Tenure Partner Page
    And Click Apply Now button on Partner "PL" with name "Personal Financing-i"
    And Verify PL Application Form Step 1
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Loan Information form
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL

  Scenario: PL Partners Product Page - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "Citibank" Logo button
    And Verify "personal-loan" "citibank" Partner Page
    And Select "2 years / 24 months" for Loan Tenure Partner Page
    And Click on any product Image from the list
    And Click on Apply now CTA
#    And Verify Pop-Up Application Notes Validation Form
#    * Click Back Button
#    * Click on any product Image from the list
#    * Click Continue Button
    And Verify PL Application Form Step 1
    * Select "Malaysian" as Nationality on Loan Information form
    * Enter with IC Number "910123333333"
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
#    * Select "10/08/1991" for Date of Birth
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page Redirect

  Scenario: PL Results Product Page - Verify Application Notes when Status is No
    Given Open landing page
    When Click on PL CTA button
    And Verify PL Funnel Page
    And Enter with Loan Amount "50000"
    * Select "2 years / 24 months" for Loan Tenure
    * Click Get Result Button
    And Verify PL Result Page
    * Click Filter "Alliance Bank" checkbox
    * Click "text" Product name "CashFirst Personal Loan"
    * Click on Apply now CTA
    And Verify PL Application Form Step 1
    * Enter PL Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Loan Information form
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
    * Enter with IC Number "910123333333"
    * Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    * Select "5000" for Monthly Base Salary
    * Select "Experienced (> 12 months)" for long have you been working
    * Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select "Yes" for do you have an existing Credit Card or Loan
    * Select "None" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    Then Verify Thank you Page PL
