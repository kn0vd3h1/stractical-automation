@cc
Feature: BDD comparehero.my CC - Gift Options

  Scenario: Preferred Gift radio button is displayed on the CC application form - via CC Result page
    Given Open Credit Card Result page
    When Select "Citibank" as Filter on Credit Card result
    And Click Apply Now button on credit card with name "Lazada Citi Platinum Card"
    Then Verify the Preferred Gift radio button is displayed on the application form

  Scenario: CC Submission with the gifts that user preferred - via CC Result page
    Given Open Credit Card Result page
    When Select "Citibank" as Filter on Credit Card result
    And Click Apply Now button on credit card with name "Citi Clear Card"
    And Enter with IC Number "910123123123"
    And Enter CC Personal Information with Full Name "CC Gift Option Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select any radio button on Preferred Gift
    And Click Personal Info Next Button on Card Information form
    And Select "Yes" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "25000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: CC Submission with no gifts that user preferred - via CC Result page
    Given Open Credit Card Result page
    When Select "Hong Leong Bank" as Filter on Credit Card result
    And Click Apply Now button on credit card with name "Hong Leong Essential Card"
    And Select "Malaysian" as Nationality on Card Information form
    And Enter CC Personal Information with Full Name "CC no Gift Option Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select "Putrajaya" as State of Residence on Card Information form
    And Select "Self-employed" as Employment Type on Card Information form
    And Click Personal Info Next Button on Card Information form
    And Select "Yes" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: Preferred Gift radio button is displayed on the CC application form - via CC Partners page
    Given Open landing page
    When Click on Partner CTA button
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Click Apply Now button on credit card with name "Citi Simplicity+ Card" on partner page
    Then Verify the Preferred Gift radio button is displayed on the application form

  Scenario: Preferred Gift radio button is not displayed on the CC application form - via CC Partners page
    Given Open landing page
    When Click on Partner CTA button
    And Click "Hong Leong Bank" on Credit Card Providers
    And Click Apply Now button on credit card with name "Hong Leong Essential Card" on partner page
    Then Verify the Preferred Gift radio button is not displayed on the the application form

  Scenario: CC Submission with the gifts that user preferred - via CC Partners page
    Given Open landing page
    When Click on Partner CTA button
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Click Apply Now button on credit card with name "Citi Cash Back Platinum Card" on partner page
    And Enter with IC Number "910123123123"
    And Enter CC Personal Information with Full Name "CC Partners Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select any radio button on Preferred Gift
    And Click Personal Info Next Button on Card Information form
    And Select "No" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: CC Submission with no gifts that user preferred - via CC Partners page
    Given Open landing page
    When Click on Partner CTA button
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Hong Leong Bank" Logo button
    And Click Apply Now button on credit card with name "Hong Leong Essential Card" on partner page
    And Select "Malaysian" as Nationality on Card Information form
    And Enter CC Personal Information with Full Name "CC Autotest Partners Nogift" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select "Johor" as State of Residence on Card Information form
    And Select "Self-employed" as Employment Type on Card Information form
    And Click Personal Info Next Button on Card Information form
    And Select "Yes" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: CC Submission with the gifts that user preferred - via CC Product page-result
    Given Open Credit Card Result page
    When Select "Citibank" as Filter on Credit Card result
    And Click Title Product on credit card with name "Citi Rewards Card"
    And Click Apply Now button on CC Product page
    And Select "Malaysian" as Nationality on Card Information form
    And Enter with IC Number "910123123123"
    And Enter CC Personal Information with Full Name "Citi Prodpage Result Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select any radio button on Preferred Gift
    And Click Personal Info Next Button on Card Information form
    And Select "No" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: CC Submission with no gifts that user preferred - via CC Product page-result
    Given Open Credit Card Result page
    When Select "Hong Leong Bank" as Filter on Credit Card result
    And Click Image Product on credit card with name "Hong Leong Essential Card"
    And Scroll down cc product page until sticky bar appears
    And Click Sticky Apply Now button on CC Product page
    And Enter CC Personal Information with Full Name "Prodpage Result Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select "Johor" as State of Residence on Card Information form
    And Select "Self-employed" as Employment Type on Card Information form
    And Click Personal Info Next Button on Card Information form
    And Select "Yes" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed

  Scenario: CC Submission with the gifts that user preferred - via CC Product page-partners
    Given Open landing page
    When Click on Partner CTA button
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Citibank" Logo button
    And Click Title Product on credit card with name "Citi Cash Back Card" on partner page
    And Click Apply Now button on CC Product page
    And Enter with IC Number "910123123123"
    And Enter CC Personal Information with Full Name "Citi Prodpage Partners Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select any radio button on Preferred Gift
    And Click Personal Info Next Button on Card Information form
    And Select "No" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed
    
  Scenario: CC Submission with no gifts that user preferred - via CC Product page-partners
    Given Open landing page
    When Click on Partner CTA button
    And Click Tab "cc" Partner in Partner Page
    And click "credit-card" "Hong Leong Bank" Logo button
    And Click Image Product on credit card with name "Hong Leong Essential Card" on partner page
    And Scroll down cc product page until sticky bar appears
    And Click Sticky Apply Now button on CC Product page
    And Enter CC Personal Information with Full Name "No Gift Partners Autotest" and Phone Number "01234456789" and Email "refapp.automation@gmail.com"
    And Select "Johor" as State of Residence on Card Information form
    And Select "Government Servant" as Employment Type on Card Information form
    And Click Personal Info Next Button on Card Information form
    And Select "Yes" on the Credit History (> 12 months) form the CC Application form Step 2
    And Enter "20000" on the question What is your monthly gross income in RM
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Select Subscribe to our weekly newsletter
    And Click on CC Submit button
    Then Verify the Application success page is displayed
