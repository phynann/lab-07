Feature: UC-01 Borrow book
  @task-4

  Background:
    Given member "s1234" holds a valid university card
    And the IdP authenticates card "s1234"

  Scenario: Main success scenario
    Given copy "C-778" of "Clean Code" is on the shelf
    And "s1234" has no outstanding fine
    When "s1234" borrows copy "C-778"
    Then a loan for "C-778" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN

  Scenario: 2a IdP rejects the card
    Given member "s1234" holds a valid university card
    And the IdP does not authenticate card "s1234"
    When "s1234" borrows copy "C-778"
    Then authentication is rejected
    And no loan is recorded for copy "C-778"

  Scenario: 3a Outstanding fine above the limit
    Given "s1234" owes a fine of 12.50
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason FINE_LIMIT
    And copy "C-778" is still AVAILABLE

  Scenario: 4a Copy reserved for another member
    Given copy "C-778" is reserved for "s9999"
    When "s1234" borrows copy "C-778"
    Then the loan is refused with reason RESERVED
    And copy "C-778" is still AVAILABLE