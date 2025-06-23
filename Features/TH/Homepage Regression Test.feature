Feature: Homepage and Articles Regression Test

Scenario: TH CI Navigation bar redirection
  Given Open landing page
  When Hover pointer over TH "CI" menu in the navigation bar
  And Click on TH Car Insurance dropdown option
  Then Verify TH Car Insurance page is displayed

Scenario: TH CC Navigation bar redirection
  Given Open landing page
  When Hover pointer over TH "CC" menu in the navigation bar
  And Click on TH Credit Card dropdown option
  Then Verify TH Credit Card page is displayed

Scenario: TH PL Navigation bar redirection
  Given Open landing page
  When Hover pointer over TH "PL" menu in the navigation bar
  And Click on TH Personal Loans dropdown option
  Then Verify TH Personal Loans page is displayed

Scenario Outline: TH Articles Navigation bar redirection
  Given Open landing page
  When Hover pointer over TH "articles" menu in the navigation bar
  And Click on TH "<sub_article>" dropdown option
  Then Verify  TH "<verify_url>" page is displayed
  Examples:
    | sub_article       | verify_url      |
    | Car insurance     | insurance       |
    | Credit card       | cards           |
    | Personal loan     | loans           |
    | Lifestyle         | lifestyle       |
    | Financial-tips    | financial-tips  |

Scenario: TH About Us Navigation bar redirection
  Given Open landing page
  When Click on TH About Us navigation bar menu
  Then Verify TH About page is displayed

#Scenario: TH Contact Us Navigation bar
#  Given Open landing page
#  When Click on TH Talk To Us navigation bar menu
#  Then Verify TH Talk To Us Section is displayed
#
#Scenario: TH Webboard Navigation bar
#  Given Open landing page
#  When Click on TH Webboard navigation bar menu
#  Then Verify TH Webboard Section is displayed

    #  - Privacy
Scenario: TH Privacy Policy redirection
  Given Open landing page
  When Scroll into More menu in the Moneyguru footer
  And Click on TH Privacy Policy
  Then Verify TH Privacy Policy page is displayed

    #  - Terms
Scenario: TH Terms & Conditions redirection
  Given Open landing page
  When Scroll into More menu in the Moneyguru footer
  And Click on TH Terms & Conditions
  Then Verify TH Terms & Conditions page is displayed

#Scenario: TH follow us Newsletter subscription
#  Given Open landing page
#  When Check newsletter subscription page is displayed
#  And Enter a invalid email address "test123"
#  And Check validation Messages is displayed
#  And Enter and submit a valid email address "refapp.automation@gmail.com"
#  Then Verify Newsletter subscription successful message is displayed

  Scenario: TH Car Insurance Landing Page
    Given Open landing page
    When Click on CI CTA button
    And Click on Get a free quote button on CI landing page
    Then Verify the funnel Page appears

  Scenario: TH Credit Cards Landing Page
    Given Open landing page
    When Click on CC CTA button
    Then Verify the Credit Card Page appears

  Scenario: TH Personal Loans Landing Page
    Given Open landing page
    When Click on PL CTA button
    Then Verify the Personal Loans funnel page appears

  Scenario: User successfully navigates to homepage with complete page sections
    Given Open landing page
    Then Homepage headline and sub headline is displayed
    Then Homepage partners bar is displayed
    Then Homepage Youtube video section is displayed
    Then Homepage Latest Articles is displayed
    Then Homepage testimonial section is displayed
    Then Homepage business model section is displayed
    Then Homepage newsletter section is dis played
    Then Homepage footer section is displayed
    Then Homepage social media bar section is displayed

  Scenario: Verify Facebook on Scammer popup Home Page
    Given Open landing Homepage
    When Verify Scammer popup is Appears
    And Click Facebook Image on Scammer popup
    Then verify redirect to facebook site

  Scenario: Verify Line on Scammer popup Home Page
    Given Open landing Homepage
    When Verify Scammer popup is Appears
    And Click Line Image on Scammer popup
    Then verify redirect to Line site

  Scenario: Verify email on Scammer popup Home Page
    Given Open landing Homepage
    When Verify Scammer popup is Appears
    Then verify redirect to Email editor

  Scenario: Verify phone on Scammer popup Home Page
    Given Open landing Homepage
    When Verify Scammer popup is Appears
    And Click phone Image on Scammer popup
    Then verify redirect to phone caller

  Scenario: Verify Scammer popup Home Page is not appears after close
    Given Open landing Homepage
    When Verify Scammer popup is Appears
    And Click close on Scammer popup
    And Refresh the Page
    Then verify Scammer popup is not appears

#Scenario: TH - BAU - Adding banner to article page
#  Given Open Article single page
#  When Check for banner in artcle page
#  And Click for banner
#  Then Verify redirect in singsaver page
#
#  Scenario: TH Article Verify url from HTTPs and trailing slash
#    Given Open landing page
#    When user redirect to articles
#    And check url article from page
#    Then Verify strailing slash and HTTPs from redirect page
#
#  Scenario: TH Verify url form HTTPs and trailing slash Non Blog
#    Given Open landing page
#    When user redirect to Non Blog
#    Then Verify url HTTPs and stailing slash
#
#  Scenario: TH Verify HTTPs form Content in the Articles
#    Given Open landing page
#    When user redirect to articles Page
#    Then Verify HTTPs form Content in the Article
#
#  @dataFile:resources/data/article_url.csv
#  Scenario: TH Verify HTTPs form Content in the Articles data
#    Given Open Article single page url '${link_url_article}'
#    When clear cache browser
#    Then Verify HTTPs form Content in the Article
#
#  Scenario: TH Verify trailing Slash form Content in the Articles
#    Given Open landing page
#    When user redirect to TH URl
#    And user Filter url from Content
#    Then Verify trailing slash url
#
#  Scenario Outline: TH Article Verify Some of the dates are missing in article Snippets
#    Given Open landing page
#    When Hover pointer over TH "articles" menu in the navigation bar
#    And Click on TH "<sub_article>" dropdown option
#    Then Verify Some of the dates are missing in article Snippets
#    Examples:
#      | sub_article       |
#      | Car insurance     |
#      | Credit card       |
#      | Personal loan     |
#      | Lifestyle         |
#      | Financial-tips    |
#
#  Scenario: TH Verify trailing Slash wp admin
#    Given Open landing page
#    When user redirect to TH URl wp admin
#    And user click menu post
#    Then user add trailing slash premilnk url
#
#  Scenario: TH Check trailing slash and error 404 page on the articles old
#    Given Open landing page
#    When user redirect to articles old
#    Then user check trailing slash and error 404
#
#  Scenario: TH Check trailing slash and error 404 from list
#    Given Open landing page
#    When user redirect to articles from list
#    Then user check trailing slash and error 404 from list
