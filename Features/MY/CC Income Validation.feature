@cc
Feature: CC Pop-Up Income Validation

  Scenario: CC Result Page - Income Less then three thousand
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click Apply Now button on credit card with name "Standard Chartered Smart Credit Card"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Verify the PlaceHolder "3000"
    * Enter with Range Income "999"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    And Verify Pop-Up Income Validation Form
    And Verify Click Button "Return to credit card selection screen"
    And Verify URL Button "Return to credit card selection screen"  is going to CC Result Page
    And Click Button "Update my monthly income"
    And Enter with Range Income "3001"
    And Click on CC Submit button
    Then Verify Thank you Page Redirect

  Scenario: CC Result Page - Income is three thousand
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click Apply Now button on credit card with name "Standard Chartered Smart Credit Card"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "refapp.automation@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "3000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: CC Result Page - Income Bigger then three thousand
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click Apply Now button on credit card with name "Standard Chartered Smart Credit Card"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "9000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    And Verify success page

  Scenario: CC Partner Page - check Income with divide is not round
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Maybank" Logo button
    And Verify "credit-card" "maybank" Partner Page
    And Click Apply Now button on Partner "CC" with name "Maybank 2 Cards Premier"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    When Select "Yes" for Credit History (> 12 months)
    And Verify the PlaceHolder "3000"
    * Enter with Range Income "8334"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    And Verify success page
