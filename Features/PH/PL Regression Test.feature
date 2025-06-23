@pl
Feature: PH PL Regression Test

  Scenario: PL Lead Submission until redirected to Success Screen - via results page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click Apply Now button on any pl data list
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "ReslutPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

    #GDFI (Global Dominion Financing Incorporated)
  @pl-partner
  Scenario: PL BPI Submission until redirected to Success page - via standalone page
    Given Open landing page
    When Click on PL CTA button
    And User clicks on partner logo "BPI" on Our partners bar
    And Click Apply Now button on PL partner page
    And Verify PL Funnel Page of applied partner
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "BPIstandalonePageViaCTA" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify PL application success page
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

    #SB Finance (Desktop & mobile)
  @pl-partner
  Scenario: PL SB Submission until redirected to partner site - via PL standalone page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Personal Loan" logo "SB Finance" on Partners Page
    And Click Apply Now button on PL partner page
    And Verify PL Funnel Page of applied partner
    And Select "Employed BPO" for employment status
    And Select "2 to 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "120 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "SBFstandalonePageViaPartnersPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify Redirection Partner Site URL "https://www.securitybank.com/personal-loan-online-application/?utm_source=moneymax&utm_medium=affiliates&utm_campaign=AFF-moneymax-xlnspersonal-093020&utm_content=AFF-moneymax-xlnspersonal-aff-compare-pl-093020-xklm" and number of windows "2"
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  #Personal Loan 2 TALA (Desktop & mobile)
  @pl-partner
  Scenario: PL TALA Submission until redirected to Success page - via standalone page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Personal Loan" logo "TALA" on Partners Page
    And Click Apply Now button on PL partner page
    And Verify PL Funnel Page of applied partner
    And Select "Employed BPO" for employment status
    And Select "1 to 2 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "24 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, 6 months to 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "TALAstandalonePageViaCTANotRedirectBank" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify PL application success page
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  #via Result - Product Image
#  @ignore-this
  Scenario: PL Product TALA Submission until redirected to Success page - via augmented Page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click "TALA" Product Image from loan list
        #Choose product logo TALA and can redirect to product page - augmented version
    And Verify "TALA" detail product page appearance
    And Click Apply Now on detail product page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "TALAaugmentedPageViaResult" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: PL RFC  Submission until redirected to partner site - via PL augmented page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click "EasyRFC Multi-Purpose Loan" Product Image from loan list
        #Choose product name Easy RFC and can redirect to product page - augmented version
    And Verify "EasyRFC Multi-Purpose Loan" detail product page appearance
    And Click Apply Now on detail product page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "RFCaugmentedPageViaRedirectPartnersSite" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify Redirection Partner Site URL "https://lap.rfc.com.ph/LAP/LoanApplicationForm.php?/SK=12fa5fe9c6868cfc9e577b1e7f75baea&SP=3d867bfda7872c413e6c6e21586bdf79" and number of windows "3"
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  @pl-partner
  Scenario: PL SB Submission until redirected to partner site - via PL augmented page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click "SB Finance" Product Image from loan list
      #Choose SB product logo to redirect to product page - augmented version
    And Verify "SB Finance" detail product page appearance
    And Click Apply Now on detail product page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "SBFaugmentedPageViaRedirectPartnersSite" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify Redirection Partner Site URL "https://www.securitybank.com/personal-loan-online-application/?utm_source=moneymax&utm_medium=affiliates&utm_campaign=AFF-moneymax-xlnspersonal-093020&utm_content=AFF-moneymax-xlnspersonal-aff-compare-pl-093020-xklm" and number of windows "3"
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  # Perosonal Loan Funnel Page Desktop negative scenarios
  @desktop
  Scenario: PL Funnel missing employment details - desktop
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    Then Get Results button in PL Funnel Page is disabled
    And Verify PL Funnel Page

  @desktop
  Scenario: PL Funnel missing job job tenure details - desktop
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    Then Get Results button in PL Funnel Page is disabled
    And Verify PL Funnel Page

  @desktop
  Scenario: PL Funnel missing loan amount details - desktop
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    Then Get Results button in PL Funnel Page is disabled
    And Verify PL Funnel Page

  @desktop
  Scenario: PL Funnel missing monthly income details - desktop
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Select "Yes, over 1 year" for having an active card
    Then Get Results button in PL Funnel Page is disabled
    And Verify PL Funnel Page

  @desktop
  Scenario: PL Funnel missing loan amount details - desktop
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    Then Get Results button in PL Funnel Page is disabled
    And Verify PL Funnel Page

  Scenario: Invalid loan amount input is auto-corrected with minimum/maximum loan amount
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "9999" for how much to borrow
    And Select "36 months" for how long to return
    Then Below minimum amount input is autocorrected with "10,000" as the minimum loan amount
    And Enter "10000001" for how much to borrow
    Then Above maximum amount input is autocorrected with "10,000,000" as the maximum loan amount
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click Apply Now button on any pl data list
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "InvalidLoanAmount" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  @mobile
  Scenario: Get Results button in PL Funnel Page is disabled when there are missing field details - mobile
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    Then Get Results button in PL Funnel Page is disabled
    And Select "More than 3 years" for how long have been in current job
    Then Get Results button in PL Funnel Page is disabled
    And Enter "10000" for how much to borrow
    Then Get Results button in PL Funnel Page is disabled
    And Select "36 months" for how long to return
    Then Get Results button in PL Funnel Page is disabled
    And Enter "100000" for how much to borrow
    Then Get Results button in PL Funnel Page is disabled
    And Enter "100000" for monthly income
    Then Get Results button in PL Funnel Page is disabled
    And Select "Yes, over 1 year" for having an active card
    And Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click Apply Now button on any pl data list
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestPLSelenium" and Last Name "GetResultsButtoninPLFunnelMobile" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: Edit user details from results page
    Given Open landing page
    When Click on PL CTA button
    And Click on Compare Personal Loan button on PL landing page
    And Verify PL Funnel Page
    And Select "Employed Private Sector" for employment status
    And Select "More than 3 years" for how long have been in current job
    And Enter "50000" for how much to borrow
    And Select "36 months" for how long to return
    And Enter "100000" for monthly income
    And Select "Yes, over 1 year" for having an active card
    When Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
    And Click Edit Your Details link in PL results page
    # Check previously selected answers
    Then Employment status "Employed Private Sector" is selected
    And Employment tenure "More than 3 years" is selected
    And Loan amount "50,000" is entered
    And Loan tenure "36 months" is selected
    And Monthly income amount "100,000" is entered
    And Active card status "Yes, over 1 year" is selected
    # Update details
    When Select "Employed BPO" for employment status
    And Select "1 to 2 years" for how long have been in current job
    And Enter "10000000" for how much to borrow
    And Select "18 months" for how long to return
    And Enter "300000" for monthly income
    And Select "Yes, 6 months to 1 year" for having an active card
    When Click on Get Results button in PL Funnel Page
    Then Verify PL Result Page
    When Click Edit Your Details link in PL results page
    # Check new details
    Then Employment status "Employed BPO" is selected
    And Employment tenure "1 to 2 years" is selected
    And Loan amount "10,000,000" is entered
    And Loan tenure "18 months" is selected
    And Monthly income amount "300,000" is entered
    And Active card status "Yes, 6 months to 1 year" is selected
    When Click on Get Results button in PL Funnel Page
    And Verify PL Result Page
