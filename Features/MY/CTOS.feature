Feature: MY CTOS - Financial Health Check
#https://comparehero.dev.cag.codes/financial-health-check

#Step 1: Entry points - Homepage
  @desktop @mobile
  Scenario: The CTOS image button on the Homepage is displayed and clickable
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    Then Verify the page is redirect to financial health check page

#Step 1: Entry points - MY - CTOS - Frontend - Entry point on CC Result Page
  @desktop
  Scenario: The CTOS image button on the banner header Credit Card page - Desktop
    Given User is on CC results page with CTOS page
    And CTOS image button is displayed on the header page
    When Click the CTOS image button on the CC page header for Apply CTOS
    Then Verify the page is redirect to financial health check page

  @mobile
  Scenario: The CTOS image button on 1th Credit Card lists - Mobile
    Given User is on CC results page with CTOS page
    And CTOS image button is displayed on first CC lists
    When Click the CTOS image button on the first CC lists
    Then Verify the page is redirect to financial health check page

  @desktop
  Scenario: The CTOS image button on 4th Credit Card lists - Desktop
    Given User is on CC results page with CTOS page
    And CTOS image button are displayed on 4th CC lists
    When Click the CTOS image button on the 4th CC lists
    Then Verify the page is redirect to financial health check page

#Step 1: Entry points - MY - CTOS- Frontend - Entry point on Megamenu
#  @desktop @mobile
#  Scenario: Open The CTOS Pre-qualification journey via megamenu - Desktop / Mobile
#    Given User is on landing page with CTOS page
#    When Click on "CTOS Score" navigation bar menu
#    Then Verify the page is redirect to financial health check page

#  @desktop @mobile
#  Scenario: Best Credit Card For Me is in the first CC dropdown option on megamenu - Desktop / Mobile
#    Given User is on landing page with CTOS page
#    When Hover pointer over "Credit Cards" menu in the navigation bar
#    Then Verify Best Credit Card For Me is in the first dropdown option
#
#  @desktop @mobile
#  Scenario: The Bell icon at navbar for CTOS journey - Desktop
#    Given User is on landing page with CTOS page
#    When Hover pointer over "Credit Cards" menu in the navigation bar
#    Then Verify Bell icon is display

#  @desktop @mobile
#  Scenario: The CTOS icon displayed in Megamenu
#    Given User is on landing page with CTOS page
#    When User check megamenu CTOS
#    Then Verify CTOS icon displayed in Megamenu

#Step 2 : PII Form

  #ctos-score validation
  @desktop @upload
  Scenario Outline: CTOS Score Validation - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "<mykad-name>", Email "<email>", MyKad number "<mykad-num>", Mobile number "<mobile-num>", and Monthly income "<income>"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    Then Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
#    And Verify the Credit Card Score will be displayed on the header banner of the Credit Card page and the best credit card list will be displayed
    And Verify the "<ctos-score>" matches "<value>" in Session Storage
    Examples:
      | mykad-name           | email                       | mykad-num    | mobile-num  | income | ctos-score | value                                                            |
#      | ASYRUL BIN MOKTHAR   | refapp.automation@gmail.com | 790104447111 | 01234456666 | 25000  | Very Good  | 388655e25e91872329272fc10128ef5354b3b19a05d7e8e8690bb2f24773d623 |
#      | PRASHANTH MURTHY     | refapp.automation@gmail.com | 790311210059 | 01234456666 | 25000  | Fair       | f7b19afcde965ea4942b878d266f89f8ba9a5a833e60f7f901358a34c1f8710c |
#      | JOHAN BIN KHAIRUL    | refapp.automation@gmail.com | 790606234105 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | ASHLEY WONG LIM      | refapp.automation@gmail.com | 790616231142 | 01234456666 | 25000  | Low        | f793de205ead5ac302c4a1627829dea41f176b1068b993a32373fc869918374b |
#      | JANE LIM SWEE PING   | refapp.automation@gmail.com | 790623085224 | 01234456666 | 25000  | Poor       | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |
#      | SHIRLEY LAM          | refapp.automation@gmail.com | 790704445331 | 01234456666 | 25000  | Very Good  | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |
#      | JACKSON THAM         | refapp.automation@gmail.com | 790807023677 | 01234456666 | 25000  | Poor       | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |
#      | SALMIAH BINTI KHALID | refapp.automation@gmail.com | 790807443332 | 01234456666 | 25000  | Fair       | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |
#      | WONG SIEW YING    | refapp.automation@gmail.com | 780209092938 | 01234456666 | 25000  | Excellent  | 0dc8ee555c28ec1beeb7adcf7b2ce3ae6bfd980068f9a2413384ab019393b4b8 |
      | CHEW PANG JOE     | refapp.automation@gmail.com | 941114105797 | 01234456666 | 25000  | Good  | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
#      | WENDY WONG        | refapp.automation@gmail.com | 770909231001 | 01234456666 | 25000  | Very Good  | 388655e25e91872329272fc10128ef5354b3b19a05d7e8e8690bb2f24773d623 |
#      | LEOW YENN HAN     | refapp.automation@gmail.com | 960122106187 | 01234456666 | 25000  | Good       | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
#      | CHONG TING CHUI   | refapp.automation@gmail.com | 810823134799 | 01234456666 | 25000  | Good       | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
##      | YANI BINTI LOH    | refapp.automation@gmail.com | 810707877710 | 01234456666 | 25000  | Fair       | f7b19afcde965ea4942b878d266f89f8ba9a5a833e60f7f901358a34c1f8710c |
#      | KATHIR KRISHNAN   | refapp.automation@gmail.com | 780924236611 | 01234456666 | 25000  | Low        | f793de205ead5ac302c4a1627829dea41f176b1068b993a32373fc869918374b |
#      | JACOB WILLIAMS    | refapp.automation@gmail.com | 780908236611 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | THOMAS JACOB      | refapp.automation@gmail.com | 771008239999 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | WONG CHOONG MENG  | refapp.automation@gmail.com | 730920105513 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | HO MENG CHAN      | refapp.automation@gmail.com | 560104105479 | 01234456666 | 25000  | No score   | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |


  @mobile @upload
  Scenario Outline: CTOS Score Validation - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "<mykad-name>", Email "<email>", MyKad number "<mykad-num>", Mobile number "<mobile-num>", and Monthly income "<income>"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    Then Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And Verify the "<ctos-rating>" matches "<value>" in Session Storage
    Examples:
      | mykad-name           | email                       | mykad-num    | mobile-num  | income | ctos-rating| value                                                            |
#      | ASYRUL BIN MOKTHAR   | refapp.automation@gmail.com | 790104447111 | 01234456666 | 25000  | Very Good  | 388655e25e91872329272fc10128ef5354b3b19a05d7e8e8690bb2f24773d623 |
#      | PRASHANTH MURTHY     | refapp.automation@gmail.com | 790311210059 | 01234456666 | 25000  | Fair       | f7b19afcde965ea4942b878d266f89f8ba9a5a833e60f7f901358a34c1f8710c |
#      | JOHAN BIN KHAIRUL    | refapp.automation@gmail.com | 790606234105 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | ASHLEY WONG LIM      | refapp.automation@gmail.com | 790616231142 | 01234456666 | 25000  | Low        | f793de205ead5ac302c4a1627829dea41f176b1068b993a32373fc869918374b |
#      | JANE LIM SWEE PING   | refapp.automation@gmail.com | 790623085224 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | SHIRLEY LAM          | refapp.automation@gmail.com | 790704445331 | 01234456666 | 25000  | Very Good  | 388655e25e91872329272fc10128ef5354b3b19a05d7e8e8690bb2f24773d623 |
#      | JACKSON THAM         | refapp.automation@gmail.com | 790807023677 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | SALMIAH BINTI KHALID | refapp.automation@gmail.com | 790807443332 | 01234456666 | 25000  | Fair       | f7b19afcde965ea4942b878d266f89f8ba9a5a833e60f7f901358a34c1f8710c |
#      | WONG SIEW YING    | refapp.automation@gmail.com | 780209092938 | 01234456666 | 25000  | Excellent  | 0dc8ee555c28ec1beeb7adcf7b2ce3ae6bfd980068f9a2413384ab019393b4b8 |
      | CHEW PANG JOE     | refapp.automation@gmail.com | 941114105797 | 01234456666 | 25000  | Good  | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
##      | WENDY WONG        | refapp.automation@gmail.com | 770909231001 | 01234456666 | 25000  | Very Good  | 388655e25e91872329272fc10128ef5354b3b19a05d7e8e8690bb2f24773d623 |
##      | LEOW YENN HAN     | refapp.automation@gmail.com | 960122106187 | 01234456666 | 25000  | Good       | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
#      | CHONG TING CHUI   | refapp.automation@gmail.com | 810823134799 | 01234456666 | 25000  | Good       | c939327ca16dcf97ca32521d8b834bf1de16573d21deda3bb2a337cf403787a6 |
##      | YANI BINTI LOH    | refapp.automation@gmail.com | 810707877710 | 01234456666 | 25000  | Fair       | f7b19afcde965ea4942b878d266f89f8ba9a5a833e60f7f901358a34c1f8710c |
#      | KATHIR KRISHNAN   | refapp.automation@gmail.com | 780924236611 | 01234456666 | 25000  | Low        | f793de205ead5ac302c4a1627829dea41f176b1068b993a32373fc869918374b |
#      | JACOB WILLIAMS    | refapp.automation@gmail.com | 780908236611 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | THOMAS JACOB      | refapp.automation@gmail.com | 771008239999 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | WONG CHOONG MENG  | refapp.automation@gmail.com | 730920105513 | 01234456666 | 25000  | Poor       | 94dfd46d9dae63e6c692415bbab8e266c777e87cdd77beab02583b8ed7bd874d |
#      | HO MENG CHAN      | refapp.automation@gmail.com | 560104105479 | 01234456666 | 25000  | No score   | 97fa618e9415c38405fa338aad33ee256cdd0ee90b956f7c212e06f59075dfdd |

  #Field validation
  @desktop @mobile
  Scenario Outline: Full Name validation on CTOS Financial health check form - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Full name as per MyKad with data "<data>"
    Then Verify the message "<error_message>" will appear and the Next button is disabled
    Examples:
      | data                  | error_message                                 |
      | TESTER123             | Please enter your name as shown on your MyKad |
      | Tester2Bdd_Automation | Please enter your name as shown on your MyKad |

  @desktop @mobile
  Scenario Outline: Email validation on CTOS Financial health check form - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Email on financial health check form step 1 with "<data>"
    Then Verify the message "<error_message>" will appear and the Next button is disabled
    Examples:
      | data           | error_message              |
      | test123@mail.c | Please enter a valid email |
      | test123@mail   | Please enter a valid email |

  @desktop @mobile
  Scenario Outline: MyKad Number validation on CTOS Financial health check form - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter MyKad number on financial health check form step 1 with "<data>"
    Then Verify the message "<error_message>" will appear and the Next button is disabled
    Examples:
      | data         | error_message               |
      | 9100123451   | You have to be 21 and above |
      | 190123123123 | You have to be 21 and above |

  @desktop @mobile
  Scenario Outline: Mobile Number validation on CTOS Financial health check form - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Mobile number on financial health check form step 1 with "<data>"
    Then Verify the message "<error_message>" will appear and the Next button is disabled
    Examples:
      | data   | error_message                     |
      | 012345 | Please enter a valid phone number |
      | abc    | Please enter a valid phone number |

  @desktop @mobile
  Scenario Outline: Monthly Income validation on CTOS Financial health check form - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Monthly income on financial health check form step 1 with "<data>"
    Then Verify the message "<error_message>" will appear and the Next button is disabled
    Examples:
      | data | error_message                    |
      | 0    | Please enter your monthly income |
      | abcd | Please enter your monthly income |

#Step 3 : eKYC and SCORE / Technical Spec Requirements

  #MY - CTOS - CTA Back Button
  @mobile @desktop
  Scenario: Back button to be able to back to the Step 1 Form PII page
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click Back button on Financial Check Form Step 2
    Then Verify Financial Check Form will return to Step 1

  #MY - CTOS - CTA Submit Button
  @mobile @desktop
  Scenario: Disable Submit button of Financial health check form
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Verify the Step 2 appears and the back IC Image or front IC image have not been uploaded yet
    Then Verify Submit button on Financial Check Form Step 2 is disable

  @desktop @upload
  Scenario: Enabled Submit button of Financial health check form - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    Then Verify Submit button on Financial Check Form Step 2 is enable

  @mobile @upload
  Scenario: Enabled Submit button of Financial health check form - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    Then Verify Submit button on Financial Check Form Step 2 is enable

  @desktop @upload
  Scenario: Verify the success upload both of IC image - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    Then Verify label as "Successfully uploaded." is displayed after uploading front and back of the MyKad image

  @mobile @upload
  Scenario: Verify the success upload both of IC image - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Verify label as "Successfully uploaded." is displayed after uploading the front of the MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    Then Verify label as "Successfully uploaded." is displayed after uploading the back of the MyKad image

  #MY - CTOS - Label
  @desktop @mobile
  Scenario: Details of the required format for image as a label - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
#    And user wants to upload IC image
    Then Verify the following label at the top of Financial Check Form Step 2
      | Both the front and back of MyKad are required.        |
      | Recommended file format: JPEG.                        |
      | Recommended file size: less than 1MB.                 |
      | Recommended file resolution (in pixels): 720W x 440H. |
      | Each completed upload is automatically saved.         |

  @desktop @mobile
  Scenario: Details of the required format for image as a tips - Desktop/Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    Then Verify "Tips:" under the upload button on Financial Check Form Step 2
    And Verify following tips for each file upload on Financial Check Form Step 2:
      | Image must be clear, avoid any glare or shadows. |
      | Capture all four corners.                        |

  #MY - CTOS - eKYC Submission Upload
  @desktop @upload
  Scenario: Redirect to prequalification CC Result Page - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    Then Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed

  @mobile @upload
  Scenario: Redirect to prequalification CC Result Page - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    Then Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed

#Step 5 : CC Result Page
  #Session Persist until Tabs Closed
  @desktop @upload
  Scenario: The Cards filtered by CTOS Score for that category - navigate to the other page - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    Then Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
    And Verify the Cards filtered by CTOS Score for that category displaying following product:
#      | Lazada Citi Platinum Card |
      | Alliance Bank Visa Infinite Card |

  @mobile @upload
  Scenario: The Cards filtered by CTOS Score for that category - navigate to the other page - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    Then Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
    And Verify the Cards filtered by CTOS Score for that category displaying following product:
#      | Lazada Citi Platinum Card |
      | Alliance Bank Visa Infinite Card |

#  @desktop @upload
#  Scenario: The Cards filtered by CTOS Score for that category - Megamenu - Desktop
#    Given User is on landing page with CTOS page
#    When Click on "CTOS Score" navigation bar menu
#    And Verify Financial health check page is displayed
#    And Wait from CTOS skeleton
#    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
#    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
#    And Click Next Button on Financial Check Form Step 1
#    And Click the first Click to upload button to Upload the front of MyKad image
#    And Click the second Click to upload button to Upload the back of MyKad image
#    And Click Submit button to end the process
#    And Verify the loading process popup will be displayed
#    And Verify the Credit Card Score will be displayed
#    And User redirect to CC Result page
#    Then Verify redirect to prequalification CC Result Page
#    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
#    And Click the Comparehero.my logo to navigate to the homepage
#    And Comes back to CC Result Page
#    And Verify the Cards filtered by CTOS Score for that category displaying following product:
##      | Lazada Citi Platinum Card |
#      | Alliance Bank Visa Infinite Card |

  @mobile @upload
  Scenario: The Cards filtered by CTOS Score for that category - Megamenu - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Verify Financial health check page is displayed
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    Then Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
    And Click the Comparehero.my logo to navigate to the homepage
    And Comes back to CC Result Page
    And Verify the Cards filtered by CTOS Score for that category displaying following product:
#      | Lazada Citi Platinum Card |
      | Alliance Bank Visa Infinite Card |

  #MY - CTOS - Preventing users from going back to eKYC upload page
  @desktop @upload
  Scenario: Back button are disabled on CC Result - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    Then Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And Click back button on the browser
    And Verify current url is not Financial health check page

  @mobile @upload
  Scenario: Back button are disabled on CC Result - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "CHEW PANG JOE", Email "refapp.automation@gmail.com", MyKad number "941114105797", Mobile number "01234456666", and Monthly income "25000"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    Then Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And Click back button on the browser
    And Verify current url is not Financial health check page

#Step 6: Apply Now Lead Form
  #Pre-populate lead form
  @desktop @upload
  Scenario Outline: Submission of Financial health check until Success page - Desktop
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "<mykad-name>", Email "<email>", MyKad number "<mykad-num>", Mobile number "<phone-num>", and Monthly income "<mth-income>"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    And Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
    And Click Apply Now button on any credit card list
    And Verify CC Application Form Step 1
    And Verify the Full name "<mykad-name>", Phone Number "<phone-num>", Email "<email>", Monthly Income "<mth-income>" and MyKad number "<mykad-num>" is auto-filled
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "Yes" for Credit History (> 12 months)
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify success page
    Examples:
      | mykad-name         | phone-num   | email                       | mykad-num    |  mth-income |
      | ASYRUL-BIN-MOKTHAR | 01234456666 | refapp.automation@gmail.com | 790104447111 |   25000     |
      | ASYRUL-BIN-MOKTHAR | 01234456666 | refapp.automation@gmail.com | 790104447111 |   25111     |

  @mobile @upload
  Scenario Outline: Submission of Financial health check until Success page - Mobile
    Given User is on landing page with CTOS page
    When Scroll into CTOS image button on MY Homepage
    And Verify the CTOS image button for pre-qualification journey displayed
    And Click the CTOS Image button on MY homepage
    And Wait from CTOS skeleton
    And Enter Your Detail on Step 1: Full name as per MyKad "<mykad-name>", Email "<email>", MyKad number "<mykad-num>", Mobile number "<phone-num>", and Monthly income "<mth-income>"
    And Select I agree to the Terms & Conditions and Privacy Policy on Financial Check Form Step 1
    And Click Next Button on Financial Check Form Step 1
    And Click the first Click to upload button to Upload the front of MyKad image
    And Click Next button to move to the next upload
    And Click the second Click to upload button to Upload the back of MyKad image
    And Click Submit button to end the process
    And Verify the loading process popup will be displayed
    And Verify the Credit Card Score will be displayed
    And User redirect to CC Result page
    And Verify redirect to prequalification CC Result Page
    And Verify on the header banner of the Credit Card page and the best credit card list will be displayed
    And Click Apply Now button on any credit card list
    And Verify CC Application Form Step 1
    And Verify the Full name "<mykad-name>", Phone Number "<phone-num>", Email "<email>", Monthly Income "<mth-income>" and MyKad number "<mykad-num>" is auto-filled
    And Click Button Next on CC Application Form
    And Verify CC Application Form Step 2
    And Select "No" for Credit History (> 12 months)
    And Select I agree to the Terms & Conditions and Privacy Policy
    And Click on CC Submit button
    Then Verify success page
    Examples:
      | mykad-name         | phone-num   | email                       | mykad-num    |  mth-income |
      | ASYRUL-BIN-MOKTHAR | 01234456666 | refapp.automation@gmail.com | 790104447111 |   25000     |
      | ASYRUL-BIN-MOKTHAR | 01234456666 | refapp.automation@gmail.com | 790104447111 |   25111     |


