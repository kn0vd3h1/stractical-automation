Feature: CC Pop-Up Application Notes Validation

  Scenario: CC Result Page - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Citibank"
    * Click Apply Now button on credit card with name "Citi Cash Back Card"
    And Verify Pop-Up Application Notes Validation Form
    * Click Back Button
    * Click Apply Now button on credit card with name "Citi Cash Back Card"
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "App Notes Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    * Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "10000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Result Page  - Verify Application Notes when Status is No
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click Apply Now button on credit card with name "Standard Chartered JustOne Platinum Mastercard"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "App Notes Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "10000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Partner Page - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Verify "credit-card" "citibank" Partner Page
    And Click Apply Now button on Partner "CC" with name "Citi Cash Back Card"
    And Verify Pop-Up Application Notes Validation Form
    * Click Back Button
    * Click Apply Now button on Partner "CC" with name "Citi Cash Back Card"
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "App Notes Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    * Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "10000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Partner Page - Verify Application Notes when Status is No
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Standard Chartered" Logo button
    And Verify "credit-card" "standard-chartered" Partner Page
    And Click Apply Now button on Partner "CC" with name "Standard Chartered JustOne Platinum Mastercard"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "App Notes Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "10000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    And Verify success page


  Scenario: CC Partners Product Page Submit - Verify Application Notes when Status is Yes
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Click "text" Partner Product name "Citi PremierMiles Card"
    And Click Apply Now button on credit card Product Page with name "citi-premiermiles-card"
    And Verify Pop-Up Application Notes Validation Form
    * Click Back Button
    * Click Apply Now button on credit card Product Page with name "citi-premiermiles-card"
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "TestCCICNumberOnly" and Phone Number "0123333333" and Email "refapp.automation@gmail.com"
    * Enter with IC Number "910123123123"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify Thank you Page Redirect

  Scenario: CC Result Product Page Submit - Verify Application Notes when Status is No
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click "text" Product name "Standard Chartered Liverpool FC Cashback"
    * Click Apply Now button on credit card Product Page with name "standard-chartered-liverpool-fc-cashback"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Malaysian" as Nationality on Card Information form
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Enter with IC Number "910123333333"
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
