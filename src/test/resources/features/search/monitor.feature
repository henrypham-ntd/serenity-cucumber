Feature: Monitor screen

  @monitor
  Scenario: Verify monitor list
    When Henry click on monitor tab
    And he gets all monitor name
    Then he should see that all monitor are
      | Apple monitor 24 |
      | ASUS Full HD     |

#    Given Sergey is researching things on the internet
#    When he looks up "red"
#    Then he should see information about "red"