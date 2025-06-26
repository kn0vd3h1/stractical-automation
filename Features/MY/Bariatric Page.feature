Feature: Bariatric Page

  Scenario: Load comparehero Bariatric Page with url
    Given Open the Personal Loan page
    When Click on Get Result button and open the Personal Loan result page
    And Click on any Product Name
    Then Verify the augmented Product page is displayed

#  Scenario: Bariatric Lead Submission
#    Given Open Bariatric page
#    When Enter the Bariatric application form step 1: "25000" on the question How much would you like to borrow and Select "2 years / 24 months" on the question For how long
#    And Select I agree to the Terms & Conditions and Privacy Policy
#    And Click on Proceed CTA
#    And Enter the Bariatric application form Step 2: Full Name "MY Bariatric Test", Phone Number "01234456789",  Email "test@gmail.com"
#    And Click "Malaysian" on Nationality
#    And Select "Labuan" on State of residence
#    And Click on Next CTA to be redirected to step 3
#    And Enter "5000" on Monthly base salary
#    And Click "Experienced (> 12 months)" on the question How long have you been working
#    And Select "Commision Based" on the question Employment type
#    And Click "Yes" on the question Do you have an existing Credit Card or Loan
#    And Click "Twice" on the question Any overdue payment in the past 12 months
#    And Click Submit CTA on Bariatric form on last step
#    Then Verify the Thank you Message is displayed
