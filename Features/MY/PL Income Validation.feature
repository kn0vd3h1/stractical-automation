Feature: PL Pop-Up Income Validation

Scenario: PL Results Page - Verify Pop-Up Income Validation
  Given Open landing page
  When Click on PL CTA button
  And Verify PL Funnel Page
  And Enter with Loan Amount "5000"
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
  And Verify PL Pop-Up Income Validation Form
  And Verify PL Click Button "Return to personal loan selection screen"
  And Verify URL Button "Return to personal loan selection screen"  is going to PL Result Page
  And Click PL Button "Update my monthly income"
  And Select "5000" for Monthly Base Salary
  And Click on PL Submit button
  Then Verify Thank you Page PL


  Scenario: PL Partners Page - BM - Verify Pop-Up Income Validation
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "Al Rajhi" Logo button
    And Verify "personal-loan" "al-rajhi" Partner Page
    And Click Product language tab "BM"
    And Select "2 tahun / 24 bulan" for Loan Tenure Partner Page
    And Click Apply Now button on Partner "PL" with name "Al-Rajhi Personal Financing-i"
    And Verify PL Application Form Langkah 1
    * Enter PL Personal Information with Full Name "TestPartnersBM" and Phone Number "0123333333" and Email "refapp.automation@gmail.com"
    * Select "Malaysian" as Nationality on Loan Information form
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
    * Click Button Next on PL Application Form
    And Verify PL Application Form Langkah 2
    * Select "5000" for Monthly Base Salary
    * Select BM "Berpengalaman (> 12 bulan)" for long have you been working
    * Select "Pekerjaan Bergaji (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select BM "Ya" for do you have an existing Credit Card or Loan
    * Select BM "Tiada" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
    And Verify PL Pop-Up Income Validation Form
    And Verify PL Click Button "Return to personal loan selection screen"
    And Verify URL Button "Return to personal loan selection screen"  is going to PL Result Page
    And Click PL Button "Update my monthly income"
    And Select "5000" for Monthly Base Salary
    And Click on PL Submit button
    Then Verify Thank you Page PL
