Feature: PH White Label Form Test
  # CC https://affiliate.moneymax.ph url staging https://moneymax-affiliate.staging.cag.codes

  Scenario: User Has Successfully Submitted A CC Lead Using White Label Form With Custom Redirection
    Given user navigates to White Label Form url with redirection
    When user chooses "Apple AirPods 2" in rewards section
    And user enters "TestCC" in the first name field
    And user enters "WLFCustomRedirection" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "25000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user chooses "Employed Private Sector" in employment status dropdown
    And user chooses "More than 3 years" in employment tenure dropdown
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be redirected to the provider redirect url
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


  Scenario: User Has Successfully Submitted A CC Lead Using White Label Form Without Redirection
    Given user has navigated to White Label Form url without redirection
    When user chooses "Apple AirPods 2" in rewards section
    And user enters "TestCC" in the first name field
    And user enters "WLFNoRedirection" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "25000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user chooses "Employed Private Sector" in employment status dropdown
    And user chooses "More than 3 years" in employment tenure dropdown
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


  Scenario: User Has Successfully Submitted A CC Lead Using White Label Form Without Rewards And Address Sections - Without Redirection
    Given user has navigated to White Label Form url without rewards and address section
    When user chooses "Apple AirPods 2" in rewards section
    And user enters "TestCC" in the first name field
    And user enters "WLFNoRewardsNoAddress" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "qtest1993@gmail.com"  in the email field
    And user enters "25000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user chooses "Employed Private Sector" in employment status dropdown
    And user chooses "More than 3 years" in employment tenure dropdown
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


  Scenario: User Has Successfully Submitted A CC Lead Using White Label From With Rewards Section and Without Address Section - Without Redirection
    Given user has navigated to White Label Form url with rewards and without address section
    When user chooses "Apple AirPods 2" in rewards section
    And user enters "TestCC" in the first name field
    And user enters "WLFCustomRedirection" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "qtest1993@gmail.com"  in the email field
    And user enters "25000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user chooses "Employed Private Sector" in employment status dropdown
    And user chooses "More than 3 years" in employment tenure dropdown
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: CC - User successfully displayed the page not found
    Given User has navigated to CC White Label Form url with page not found
    When The user waits for the page to finish loading
    Then User verified page not found

    #PL
  Scenario: User Has Successfully Submitted A PL Lead Using White Label Form With Custom Redirection
    Given user navigates to PL White Label Form url with redirection
#    When user chooses "Gift Option Custom  1" in rewards section
    And user enters "10000" in the loan amount field
    And user selects "18 Months" in the loan duration dropdown menu
    And user enters "TestPL" in the first name field
    And user enters "PLWLFCustomRedirection" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "10000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be redirected to the PL provider redirect url
    And user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


  Scenario: User Has Successfully Submitted A PL Lead Using White Label Form With No Redirection
    Given user navigates to PL White Label Form url without redirection
#    When user chooses "Gift Option Custom 1" in rewards section
    And user enters "20000" in the loan amount field
    And user selects "12 Months" in the loan duration dropdown menu
    And user enters "TestPL" in the first name field
    And user enters "PLWLFNoRedirection" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "20000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


  Scenario: User Has Successfully Submitted A PL Lead Using White Label Form Without Rewards And Address Sections And Without Redirection
    Given user navigates to PL White Label Form url with no rewards and address section
    When user enters "30000" in the loan amount field
    And user selects "24 Months" in the loan duration dropdown menu
    And user enters "TestPL" in the first name field
    And user enters "PLWLFRewardsAddress" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "30000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    Then user should be redirected to the PL provider redirect url


  Scenario: User Has Successfully Submitted A PL Lead Using White Label Form With Rewards Section And No Address Section - With redirection
    Given user navigates to PL White Label Form url with rewards, no address section and with redirection
#    When user chooses "Gift Option Custom  1" in rewards section
    And user enters "40000" in the loan amount field
    And user selects "60 Months" in the loan duration dropdown menu
    And user enters "TestPL" in the first name field
    And user enters "PLWLFRewards" in the last name field
    And user enters "09999999999" in the phone number field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "40000" in the monthly income field
    And user chooses "Yes, over 1 year" in the existing card drop down
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be redirected to the PL provider redirect url
    And user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: PL - User successfully displayed the page not found
    Given User has navigated to PL White Label Form url with page not found
    When The user waits for the page to finish loading
    Then User verified page not found

  #CI
  Scenario: User Has Successfully Submitted A CI Lead Using White Label Form With Custom Redirection
    Given user navigates to CI White Label Form url with Custom Redirection
    When user selects "I need car insurance soon" in the owns Vehicle dropdown menu
    When user selects "Toyota" in the Car brand dropdown menu
    And user selects "Camry" in the Car model dropdown menu
    And user selects "2020" in the Car year dropdown menu
    And user checkbox "Comprehensive Car Insurance" in the ctpl Interest checkbox menu
    And user enters "TestCI" in the first name field
    And user enters "CIWLFCustomRedirect" in the last name field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "09999999999" in the phone number field
    And user enters "promoCode" in the Promo Code field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: User Has Successfully Submitted A CI Lead Using White Label Form Without Redirection
    Given user navigates to CI White Label Form url with Redirection
    When user selects "I need car insurance soon" in the owns Vehicle dropdown menu
    When user selects "Toyota" in the Car brand dropdown menu
    And user selects "Camry" in the Car model dropdown menu
    And user selects "2020" in the Car year dropdown menu
    And user checkbox "Comprehensive Car Insurance" in the ctpl Interest checkbox menu
    And user enters "TestCI" in the first name field
    And user enters "CIWLFCustomRedirect" in the last name field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "09999999999" in the phone number field
    And user enters "promoCode" in the Promo Code field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: User Has Successfully Submitted A CI Lead Using White Label Form Without Rewards And Address Sections And Without Redirection
    Given user navigates to CI White Label Form url Without Rewards And Address Sections And Without Redirectio
    When user selects "I need car insurance soon" in the owns Vehicle dropdown menu
    When user selects "Toyota" in the Car brand dropdown menu
    And user selects "Camry" in the Car model dropdown menu
    And user selects "2020" in the Car year dropdown menu
    And user checkbox "Comprehensive Car Insurance" in the ctpl Interest checkbox menu
    And user enters "TestCI" in the first name field
    And user enters "CIWLFCustomRedirect" in the last name field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "09999999999" in the phone number field
    And user enters "promoCode" in the Promo Code field
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: User Has Successfully Submitted A CI Lead Using White Label Form Without Rewards And Address Sections And Without Redirection
    Given user navigates to CI White Label Form url Without Rewards And Address Sections And Without Redirectio
    When user selects "I need car insurance soon" in the owns Vehicle dropdown menu
    When user selects "Toyota" in the Car brand dropdown menu
    And user selects "Camry" in the Car model dropdown menu
    And user selects "2020" in the Car year dropdown menu
    And user checkbox "Comprehensive Car Insurance" in the ctpl Interest checkbox menu
    And user enters "TestCI" in the first name field
    And user enters "CIWLFCustomRedirect" in the last name field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "09999999999" in the phone number field
    And user enters "promoCode" in the Promo Code field
    And user enters "123 Test Street" in street address field
    And user chooses "Metro Manila" in province dropdown
    And user chooses "Makati City" in city dropdown
    And user chooses "Poblacion" in barangay dropdown
    And user enters "12345" in zip field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: User Has Successfully Submitted A CI Lead Using White Label From With Rewards Section And Without Address Section - With Redirection
    Given user navigates to CI White Label Form url with Rewards Section And Without Address Section - With Redirection
    When user selects "I need car insurance soon" in the owns Vehicle dropdown menu
    When user selects "Toyota" in the Car brand dropdown menu
    And user selects "Camry" in the Car model dropdown menu
    And user selects "2020" in the Car year dropdown menu
    And user checkbox "Comprehensive Car Insurance" in the ctpl Interest checkbox menu
    And user enters "TestCI" in the first name field
    And user enters "CIWLFCustomRedirect" in the last name field
    And user enters "refapp.automation@gmail.com"  in the email field
    And user enters "09999999999" in the phone number field
    And user enters "promoCode" in the Promo Code field
    And user clicks the Terms and Conditions and Privacy Policy checkbox
    And user clicks the submit CTA
#    Then user should be able to see the successful pop up modal
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
