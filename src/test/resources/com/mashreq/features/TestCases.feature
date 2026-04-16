
Feature: TestCases @feature_user_management

Background: 
  Given the user is on the User Management page

@verify-roles-list
Scenario Outline: Verify Roles List is Displayed
  When the user navigates to User Management
  And the user observes the roles table
  Then the roles list should be displayed
  And at least one role is visible

Examples:
  | Role Name | Type   | Status | Actions |
  | Admin     | Full   | Active | Edit    |
  | User      | Limited| Active | View    |

@valid-search
Scenario Outline: Verify Search Functionality – Valid Input
  When I enter valid role name "<role_name>"
  Then matching roles should be displayed
  And non-matching roles should be hidden

Examples:
  | role_name |
  | Auditor   |

@invalid-search-input
Scenario Outline: Verify Search Functionality – Invalid Input
  When I enter "<search_role>" as the search role
  Then no records should be displayed
  And a "No data found" message should be shown

Examples:
  | search_role |
  | XYZ123      |

  Scenario Outline: Verify Create Role Popup Opens
    When the user clicks on the Create button
    Then the Create Role modal should be displayed

    Examples:
      | role_name | description |
      | <role_name> | <description> |

@check_create_button_disabled
Scenario Outline: Verify Create Button Disabled Without Mandatory Field
  When the user leaves the Role Name empty
  And the user clicks the Create button
  Then the Create button remains disabled

Examples:
  | Role Name |
  |           |

  @valid-role-creation
  Scenario Outline: Verify Role Creation with Valid Data
    When the user clicks Create
    And the user enters Role Name "<role_name>"
    And the user enters Description "<description>"
    And the user clicks Create
    Then the role is created successfully
    And a success message is displayed
    And the role appears in the list

    Examples:
      | role_name        | description         |
      | TestRole_Auto   | Automation Role     |

  @duplicate-role-name
  Scenario Outline: Verify Role Creation with Duplicate Name
    When the user clicks on Create
    And the user enters an existing Role Name
    And the user clicks on Create
    Then a validation error should be shown
    And the Role should not be created

    Examples:
      | existing Role Name |
      | DuplicateRoleName  |

@verify-cancel-button
Scenario Outline: Verify Cancel Button in Create Popup
  When the user clicks the Create button
  And the user enters <data>
  And the user clicks the Cancel button
  Then the modal should close
  And no role should be created

Examples:
  | data         |
  | valid data   |

  @edit-role
  Scenario Outline: Verify Edit Role Functionality
    When the user clicks the Edit icon
    And the user updates the details
    And the user saves the changes
    Then the role should be updated successfully
    And the changes should be reflected in the list

  Examples:
    | details          |
    | Updated Role Info|

  @verify_activate_role
  Scenario Outline: Verify Activate Role
    When the admin toggles status to <status>
    Then the status should change to <expected_status>

    Examples:
      | status  | expected_status |
      | Active  | Active          |

@verify_deactivate_role
Scenario Outline: Verify Deactivate Role
  When the admin toggles the status to <status>
  Then the status should change to <expected_status>

  Examples:
    | status    | expected_status |
    | Inactive  | Inactive        |

@verify-toggle-persistence
Scenario Outline: Verify Toggle Persistence After Refresh
  When the admin refreshes the page
  Then the updated status should persist after the refresh

Examples:
  | role_status       |
  | <role_status>     |

  @empty-role-name
  Scenario Outline: Verify Role Name Field Validation
    When the admin clicks Create
    And the admin leaves the Role Name empty
    And the admin clicks Create
    Then a validation message should be shown
    And the role should not be created

    Examples:
      | role_name |
      |           |

@valid-role-creation
Scenario Outline: Verify Special Characters in Role Name
  When I enter special characters in the role name <role_name>
  And I click Create
  Then either the role name is accepted or a validation error is shown

Examples:
  | role_name  |
  | @@@###     |

@max-length-error
Scenario Outline: Verify Maximum Length of Role Name
  Given the admin is on the Role Creation Page
  When I enter a Role Name exceeding the limit
  And I click Create
  Then input should be restricted or a validation error should be shown

Examples:
  | role_name                  |
  | A very long role name that exceeds the maximum length |
