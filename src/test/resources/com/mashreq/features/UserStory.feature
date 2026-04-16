
@feature_user_procurement
Feature: UserStory

  Background: 
    Given the user is logged into the application
    And the user has access to Procurement module
    And the user is on the Procurement module

  @create-purchase-order
  Scenario Outline: Procurement – Manage Purchase Orders
    When the user selects to create a new purchase order
    And the user selects a vendor
    And the user adds multiple chemical items with quantities
    And the user enters a unique PO number
    And the user saves the purchase order
    Then the purchase order should be successfully created and saved
    And the saved details should include material name, PO number, and vendor name

    Examples:
      | <vendor>      | <chemical_items> | <po_number> | <quantity> |
      | Vendor A     | Item 1, Item 2   | PO12345     | 5          |
      | Vendor B     | Item 3, Item 4   | PO12346     | 3          |
      | Vendor C     | Item 5, Item 6   | PO12347     | 2          |
      | Vendor D     | Item 7           | PO12348     | 1          |
      
@verify-roles-list-test
Scenario Outline: Verify Roles List is Displayed
  When the user navigates to User Management
  And the user observes the roles table
  Then the roles list should be displayed
  And at least one role is visible

Examples:
  | Role Name | Type   | Status | Actions |
  | Admin     | Full   | Active | Edit    |
  | User      | Limited| Active | View    |
