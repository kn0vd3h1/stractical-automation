Feature: CI Form Validation Test


  @ci
  Scenario: Car Insurance Validation Result Submission
    Given Open landing page
    When Click on CI CTA button
    And Click on Get a free quote button on CI landing page
    And Verify the funnel Page appears
    And Enter your car's details with click the dropdown: "Toyota", "Camry", "2007" and "Sedan 4dr E Auto 4sp Front Wheel Drive 2.0i"
    And Enter your specify the nature of the car used by select "Personal" as Car usage characteristic question and "1" as The type of car insurance you need
    And Click on To Proceed button
    And Verify PI form appearance
    And Validate PI form placeholder on First Name "ชื่อจริง" and Lastname "นามสกุล" and Email "abc@gmail.com" and Phone Number "012 345 6789" and PromoCode "โค้ดส่วนลด (ถ้ามี)"
    And Validate PI form placeholder appearance for Font "Open Sans" and FontSize "16px"
    And Validate PI form error message on First Name "กรุณากรอกชื่อ" and Lastname "กรุณากรอกนามสกุล" and Email "กรุณากรอกอีเมล" and Phone Number "กรุณากรอกหมายเลขโทรศัพท์ ตัวอย่าง:0811112222" and PromoCode "กรุณาใส่"
    And Validate PI form Error Message appearance for Font "Open Sans" and FontSize "12px"
    And Validate PI form when giving wrong input on First Name "Test Space" and Lastname "Test Space" and Email  "testci@gmai" and Phone Number "(111) 654-321" and PromoCode "INVALID PROMO"
    And Enter Personal Information with First Name "ณอยุธยา" and Lastname "ณ อยุธยา" and Email "testci@gmail.com" and Phone Number "(081) 654-321" and LineIDorRangeIncome "tesci" and PromoCode "test"
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    And Click Apply Now button on any data in the given list
    Then the application success page will be displayed
#    And Close browser


  @ci
  Scenario: TH CI Validation Promotion Submission
    Given Open landing page
    When Scroll down and verify categories of banner promotions
    When Click on CI CTA Promotions section
    And Click on Details Product "TH.MNG.CI" Promotions
    And Click on Get Promotion button on Top Promotion Detail and PI Form popup appears
    And Validate PI form placeholder on First Name "ชื่อจริง" and Lastname "นามสกุล" and Email "abc@gmail.com" and Phone Number "012 345 6789" and PromoCode ""
    And Validate PI form placeholder appearance for Font "Open Sans" and FontSize "16px"
    And Validate PI form error message on First Name "กรุณากรอกชื่อ" and Lastname "กรุณากรอกนามสกุล" and Email "กรุณากรอกอีเมล" and Phone Number "กรุณากรอกหมายเลขโทรศัพท์ ตัวอย่าง:0811112222" and PromoCode ""
    And Validate PI form Error Message appearance for Font "Open Sans" and FontSize "12px"
    And Validate PI form when giving wrong input on First Name "Test Space" and Lastname "Test Space" and Email  "testci@gmai" and Phone Number "(111) 654-321" and PromoCode ""
    And Enter Personal Information with First Name "ณอยุธยา" and Lastname "ณ อยุธยา" and Email "testci@gmail.com" and Phone Number "(081) 654-321" and LineIDorRangeIncome "tesci" and PromoCode ""
    And Enter your car's details with click the dropdown: "Toyota", "Camry", and "2015"
    And Check I Agree with Terms and conditions and privacy policy
    And Click Submit button on PI then wait until PI form disappear
    Then the application success page will be displayed
#    And Close browser
