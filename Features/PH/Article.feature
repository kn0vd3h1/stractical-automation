Feature: Article

  #----------Article Category drop down redirection----------#
  Scenario: User successfully navigates to Car Insurance Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Car Insurance article category drop down option
    And Verify Car Insurance article category page is displayed

  Scenario: User successfully navigates to Credit Card Article Category page via navigation bar
    Given Open landing page
    And User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Credit Card article category drop down option
    Then Verify Credit Card article category page is displayed

  Scenario: User successfully navigates to Personal Loan Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Personal Loan article category drop down option
    Then Verify Personal Loan article category page is displayed

  Scenario: User successfully navigates to Gadget Protect Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Loans article category drop down option
    Then Verify Loans article category page is displayed

  Scenario: User successfully navigates to Personal Finance Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Personal Finance article category drop down option
    Then Verify Personal Finance article category page is displayed

  Scenario: User successfully navigates to Lifestyle Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Lifestyle article category drop down option
    Then Verify Lifestyle article category page is displayed

  Scenario: User successfully navigates to Government Services Article Category page via navigation bar
    Given Open landing page
    When User hovers pointer over "articles" vertical in the navigation bar menu
    And Click on Government Services article category drop down option
    Then Verify Government Services article category page is displayed

  #----------Article Page----------#
#  Scenario: User successfully navigates to Article details page by clicking the article thumbnail
#    Given Open landing page
#    When User hovers pointer over "articles" vertical in the navigation bar menu
#    And Click on All Articles dropdown option
#    And the All Articles page is displayed
#    And Click on any articles image form the article list
#    Then Verify article details page is displayed
#
#  Scenario: User successfully navigates to Article details page by clicking the article title
#    Given Open landing page
#    When User hovers pointer over "articles" vertical in the navigation bar menu
#    And Click on All Articles dropdown option
#    And the All Articles page is displayed
#    And Click on any articles title form the article list
#    Then Verify article details page is displayed
