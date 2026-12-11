@tag
Feature: Purchase the order from Ecommerce Website

    @Error
    Scenario Outline: Title of the Scenario Outline

        Given I landed on Ecommerce Page

        When Logged with username <email> and password <password>

        Then "Incorrect email or password." message it displayed

    Examples:
        | email | password |
        | mitali@gmail.com | Mitali@200 |