@cc
Feature: CC Regression Test

  Scenario: CC Result Page - Filter by Bank and Apply SCB - IC Number
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click Apply Now button on credit card with name "Standard Chartered JustOne Platinum Mastercard"
    * Verify Pop-Up Application Notes Validation Form
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
#    And Close browser

  Scenario: CC Results Page - Filter and Apply HSBC - IC Number
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "HSBC"
    * Click Apply Now button on credit card with name "HSBC Amanah MPower Visa Platinum Credit Card-i"
    And Verify Pop-Up Application Notes Validation Form
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" for Employment Type as CC Info
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Result Page - Filter by Bank and Apply Maybank - Redirect
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Islamic"
    * Select Filter By Checkbox "Maybank"
    * Click Apply Now button on credit card with name "Maybank Islamic PETRONAS Ikhwan Visa Gold Card-i"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify Thank you Page Redirect

  Scenario: CC Partner Page - Apply MayBank - Redirect
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Maybank" Logo button
    And Verify "credit-card" "maybank" Partner Page
    And Click Apply Now button on Partner "CC" with name "Maybank World Mastercard®"
    And Verify CC Application Form Step 1
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Partners Page Submit - HSBC Lead
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "HSBC" Logo button
    And Verify "credit-card" "hsbc" Partner Page
    And Click Apply Now button on Partner "CC" with name "HSBC Amanah MPower Visa Platinum Credit Card-i"
    And Verify Pop-Up Application Notes Validation Form
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Expatriate" as Nationality on Card Information form
    * Enter with IC Number "B12345HC"
    * Enter CC Personal Information with Full Name "TestPartnersHSBC" and Phone Number "0123333333" and Email "refapp.automation@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
#    And Close browser

  Scenario: CC Partners Page Submit - Citibank Lead
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Verify "credit-card" "citibank" Partner Page
    And Click Apply Now button on Partner "CC" with name "Citi Rewards Card"
    And Verify CC Application Form Step 1
    * Enter with IC Number "910123123123"
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify Thank you Page Redirect
#    And Close browser

  Scenario: CC Result Page - Apply SCB Liverpool FC Cashback - Click Text
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click "text" Product name "Standard Chartered Smart Credit Card"
    * Click Apply Now button on credit card Product Page with name "standard-chartered-smart-credit-card"
    * Verify Pop-Up Application Notes Validation Form
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
#    And Close browser

  Scenario: CC Result Page - Apply SCB Liverpool FC Cashback - Click Image
    Given Open landing page
    When Click on CC CTA button
    And Verify CC Result Page
    * Select Category "Cashback"
    * Select Filter By Checkbox "Standard Chartered"
    * Click "logo" Product name "Standard Chartered Smart Credit Card"
    * Click Apply Now button on credit card Product Page with name "standard-chartered-smart-credit-card"
    * Verify Pop-Up Application Notes Validation Form
    * Click Continue Button
    And Verify CC Application Form Step 1
    * Select "Malaysian" as Nationality on Card Information form
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "Test" and Phone Number "0123333333" and Email "test@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Card Information form
    * Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify success page
#    And Close browser


  Scenario: CC Partners Product Page Submit - Citibank - Click Image
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Click "text" Partner Product name "Citi Rewards Card"
    And Click Apply Now button on credit card Product Page with name "citi-premiermiles-card"
    And Verify CC Application Form Step 1
    * Enter with IC Number "910123123123"
    * Enter CC Personal Information with Full Name "TestCCICNumberOnly" and Phone Number "0123333333" and Email "refapp.automation@gmail.com"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    * Enter with Range Income "11000"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on CC Submit button
    Then Verify Thank you Page Redirect
#    And Close browser

  Scenario: CC Partners Product Page Submit - CIMB - Click Logo
    Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "CIMB" Logo button
    And Verify "credit-card" "cimb" Partner Page
    And Click "logo" Partner Product name "CIMB e Credit Card"
    And Click Apply Now button on credit card Product Page with name "cimb-e-credit-card-new"
    And Verify CC Application Form Step 1
    * Enter with IC Number "910123333333"
    * Enter CC Personal Information with Full Name "test CIMB eCC" and Phone Number "0123456789" and Email "test@gmail.com"
    * Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    * Select "No" for Credit History (> 12 months)
    * Enter with Range Income "13333"
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Untick Subscribe to our weekly newsletter
    * Click on CC Submit button
    Then Verify success page

  Scenario: CC Affiliate Journey remove as tab closed
    Given Open CC Affiliate Journey
    When Check skeleton loader
    And Verify Affiliate Logo and label
    And Add Newtab and close tab
    Then Check skeleton loader
    And Verify NOT Affiliate Logo and label

#  @run-this
#  Scenario: Banner Image Navigation bar (enable in Prod)
#    Given Open landing page
#    When Check Banner Image
#    Then Verify banner Image Navigation bar
