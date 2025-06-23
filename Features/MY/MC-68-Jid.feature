Feature: BDD MC-68 Generate Journey ID for Affiliate Connect

#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when applying CC product via CC results page (Direct CH website)
    Given Open Credit Card Result page
    When Select Filter By Checkbox "Citibank"
    And Click Apply Now button on credit card with name "Lazada Citi Platinum Card"
    And Verify Affiliate journey id is display
    And Enter with IC Number "850101011234"
    And Enter CC Personal Information with Full Name "TestCCJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify Thank you Page Redirect

#  Add Affiliate journey id check
   Scenario: Verify journey ID is generated when applying PL product via PL results page (Direct CH website)
    Given Open landing page
    When Click on PL CTA button
    And Verify PL Funnel Page
    And Enter with Loan Amount "10000"
    And Select "2 years / 24 months" for Loan Tenure
    And Click Get Result Button
    And Verify PL Result Page
    And Click Filter "Citibank" checkbox
    And Click Apply Now button on loan with name "Personal Loan"
    And Verify Affiliate journey id is display
    And Verify PL Application Form Step 1
     * Select "Malaysian" as Nationality on Loan Information form
     * Enter with IC Number "910123333333"
    And Enter PL Personal Information with Full Name "TestPLJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
     * Select "Kuala Lumpur" as State of Residence on Loan Information form
#     * Select "10/08/1991" for Date of Birth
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

#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when applying PL product via PL partners page (BM) (Direct CH website)
   Given Open landing page
    When Click on Partner CTA button
    And Verify Partner Page
    And Click Tab "pl" Partner in Partner Page
    And click "personal-loan" "Citibank" Logo button
    And Verify "personal-loan" "citibank" Partner Page
    And Click Product language tab "BM"
    And Select "2 tahun / 24 bulan" for Loan Tenure Partner Page
    And Click Apply Now button on Partner "PL" with name "Pinjaman Peribadi"
    And Verify Affiliate journey id is display
    And Verify PL Application Form Langkah 1
    * Select "Malaysian" as Nationality on Loan Information form
    * Enter with IC Number "910123333333"
    * Enter PL Personal Information with Full Name "TestPLJIDBM" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    * Select "Kuala Lumpur" as State of Residence on Loan Information form
#    * Select "10/08/1991" for Date of Birth
    * Click Button Next on PL Application Form
    And Verify PL Application Form Langkah 2
    * Select "5000" for Monthly Base Salary
    * Select BM "Berpengalaman (> 12 bulan)" for long have you been working
    * Select "Pekerjaan Bergaji (MNC/GLC/Berhad)" for Employment Type as PL Info
    * Select BM "Ya" for do you have an existing Credit Card or Loan
    * Select BM "Tiada" for Any overdue payment in the past 12 months
    * Select I agree to the Terms & Conditions and Privacy Policy
    * Click on PL Submit button
#    Then Verify Thank you Page Redirect

#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when applying CC product with CC form load (Direct)
    Given Open CC lead form directly
    And Verify Affiliate journey id is display
    And Enter with IC Number "850101011234"
    And Enter CC Personal Information with Full Name "TestCCJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify success page

#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when applying PL product with PL form load (Direct)
    Given Open PL lead form directly
    And Verify Affiliate journey id is display
    And Select "Malaysian" as Nationality on Loan Information form
    And Enter with IC Number "860101011234"
    And Enter PL Personal Information with Full Name "TestPLJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Select "Kuala Lumpur" as State of Residence on Loan Information form
#    And Select "10/08/1991" for Date of Birth
    And Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    And Select "5000" for Monthly Base Salary
    And Select "Experienced (> 12 months)" for long have you been working
    And Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    And Select "Yes" for do you have an existing Credit Card or Loan
    And Select "None" for Any overdue payment in the past 12 months
    And Select I agree to the Terms & Conditions and Privacy Policy
    Then Click on PL Submit button
#    Then Verify Thank you Page Redirect

#  Pending URL format to be used for Affiliate
#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when redirect from Affiliate site and no new JID at lead form (AF Connect Campaign setup) (CC)
#    Given Open https://comparehero.staging.cag.codes/credit-card/all?journey_id=xxxx
    Given Open the Credit Card journeyID "Je1bdc554462c7d8e"
    And Verify Affiliate journey id is display
    When Select Filter By Checkbox "Citibank"
    And Click Apply Now button on credit card with name "Citi Cash Back Card"
    And Verify same Affiliate journey id is display
    And Enter with IC Number "850101011234"
    And Enter CC Personal Information with Full Name "TestCCJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify success page

#  Pending URL format to be used for Affiliate
#  Add Affiliate journey id check
  Scenario: Verify journey ID is generated when redirect from Affiliate site and no new JID at lead form (AF Connect Campaign setup) (PL)
#    Given Open  https://comparehero.staging.cag.codes/personal-loan/results?journey_id=xxxx
    Given Open the Personal Loan journeyID "Je4e4576dfc224ba2"
    And Verify Affiliate journey id is display
    And Select "2 years / 24 months" for Loan Tenure Partner Page
    And Click Apply Now button on Partner "PL" with name "Personal Loan"
    And Verify same Affiliate journey id is display
    And Verify PL Application Form Step 1
    And Select "Malaysian" as Nationality on Loan Information form
    And Enter with IC Number "850101011234"
    And Enter PL Personal Information with Full Name "TestPLJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Select "Kuala Lumpur" as State of Residence on Loan Information form
#    And Select "10/08/1991" for Date of Birth
    And Click Button Next on PL Application Form
    And Verify PL Application Form Step 2
    And Select "5000" for Monthly Base Salary
    And Select "Experienced (> 12 months)" for long have you been working
    And Select "Salaried Employment (MNC/GLC/Berhad)" for Employment Type as PL Info
    And Select "Yes" for do you have an existing Credit Card or Loan
    And Select "None" for Any overdue payment in the past 12 months
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on PL Submit button
    Then Verify Thank you Page Redirect

#  Add Affiliate journey id check (A) & (B)
  Scenario: Verify new journey ID is generated when applying more than 1 product (AF Connect Campaign setup) (CC)
    Given Open Credit Card Result page
    When Select Filter By Checkbox "Citibank"
    And Click Apply Now button on credit card with name "Lazada Citi Platinum Card"
    And Verify Affiliate journey id (A) is display
    And Enter CC Personal Information with Full Name "TestCCJIDA" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Enter with IC Number "850101011234"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    And Verify Thank you Page Redirect
#    And Hover pointer over "Credit Cards" menu in the navigation bar
#    And Click on "All Credit Cards" dropdown option
    And Open Credit Card Result page
    And Select Filter By Checkbox "Citibank"
    And Click Apply Now button on credit card with name "Citi PremierMiles Card"
    And Verify new Affiliate journey id (B) is display
    And Enter with IC Number "860101011234"
    And Enter CC Personal Information with Full Name "TestCCJIDB" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify Thank you Page Redirect

#  Add Affiliate journey id check
#  Add validation to check journey id is removed from session storage after Submit lead form
  Scenario: Verify journey ID is cleared from session storage when lead is submitted (CC)
    Given Open Credit Card Result page
    When Select Filter By Checkbox "Citibank"
    And Click Apply Now button on credit card with name "Citi Cash Back Card"
    And Verify Affiliate journey id is display
    And Enter with IC Number "850101011234"
    And Enter CC Personal Information with Full Name "TestCCJID" and Phone Number "0123456789" and Email "refapp.automation@gmail.com"
#    And Select "Multinational corporation (MNC,Berhad,GLC)" as Employment Type on Card Information form
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Enter with Range Income "11000"
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
   Then Verify Affiliate journey id is not display
