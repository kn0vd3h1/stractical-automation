Feature: Verify Article URL

  Scenario Outline: TH Tag Article Verify <URL-PATH>
    Given Open landing page
    When user redirect to Tag articles
    Then Verify Tag Article <URL-PATH> is appears

    Examples:
      | URL-PATH |
      | /tag/ขับรถเดินทางไก/  |
      | /tag/คริสต์มาส/ |
      | /tag/การทำใบขับขี/ |

  Scenario Outline: TH Category Article Verify <URL-PATH>
    Given Open landing page
    When user redirect to Category articles
    Then Verify Category Article <URL-PATH> is appears

    Examples:
      | URL-PATH |
      | /articles/car-insurance/ |
      | /articles/credit-card/ |
      | /articles/personal-loan/ |
      | /articles/lifestyle/ |
      | /articles/financial-tips/ |
      | /articles/car-for-cash/ |

  Scenario Outline: TH Author Article Verify <URL-PATH>
    Given Open landing page
    When user redirect to Author articles
    Then Verify Author Article <URL-PATH> is appears

    Examples:
      | URL-PATH |
      | /author/korkit/ |

  Scenario: TH All Single Article Verify URL
    Given Open landing page
    When user redirect to Single articles
    Then Verify All Single Article URL is appears
