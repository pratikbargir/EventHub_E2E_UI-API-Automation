Feature: EventHub E2E flows
  #@Run
  Scenario Outline: User Login to EventHub
    Given I hit EventHub "<URL>" endpoint
    When I provide "<username>" and "<password>"
    Then I click on Sign In button
    Examples:
      | URL                                           | username               | password    |
      | https://eventhub.rahulshettyacademy.com/login | savitabargir@gmail.com | Savita@1234 |

    #@Run
    Scenario Outline: User Login to EventHub and add new event
      Given I hit EventHub "<URL>" endpoint
      When I provide "<username>" and "<password>"
      Then I click on Sign In button
      Then I Click on Admin tab
      Then I Click on Add Event button
      Then I provide event details and click on Save button
      Then I verify the event is added successfully
      Examples:
        | URL                                           | username               | password    |
        | https://eventhub.rahulshettyacademy.com/login | savitabargir@gmail.com | Savita@1234 |

    @Run
    Scenario Outline: User Login to EventHub and Book an event
      Given I hit EventHub "<URL>" endpoint
      When I provide "<username>" and "<password>"
      Then I click on Sign In button
      Then I click on Events tab
      And I search for the event and click on Book button
      Then I provide booking details and click on Book button
      Then I verify the event is booked successfully
      Examples:
        | URL                                           | username               | password    |
        | https://eventhub.rahulshettyacademy.com/login | savitabargir@gmail.com | Savita@1234 |
