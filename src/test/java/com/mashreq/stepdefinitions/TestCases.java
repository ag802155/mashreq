package com.mashreq.stepdefinitions;

import com..utils.ElementUtils;
import org.junit.Assert;
import com..driverfactory.DriverFactory;
import com.mashreq.pages.TestCasesPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class TestCases extends DriverFactory {
TestCasesPage testCasesPage = new TestCasesPage(driver);
@Given("the user is on the User Management page")
public void the_user_is_on_the_user_management_page() {
testCasesPage.navigateToUserManagementPage();
}
@When("the user navigates to User Management")
public void the_user_navigates_to_user_management() {
testCasesPage.navigateToUserManagement();
}
@When("the user observes the roles table")
public void the_user_observes_the_roles_table() {
testCasesPage.observeRolesTable();
}
@Then("the roles list should be displayed")
public void the_roles_list_should_be_displayed() {
testCasesPage.isRolesListDisplayed();
}
@Then("at least one role is visible")
public void at_least_one_role_is_visible() {
testCasesPage.isAtLeastOneRoleVisible();
}
@When("I enter valid role name {string}")
public void i_enter_valid_role_name(String roleName) {
testCasesPage.enterValidRoleName(roleName);
}
@Then("matching roles should be displayed")
public void matching_roles_should_be_displayed() {
testCasesPage.areMatchingRolesDisplayed();
}
@Then("non-matching roles should be hidden")
public void non_matching_roles_should_be_hidden() {
testCasesPage.areNonMatchingRolesHidden();
}
@When("I enter {string} as the search role")
public void i_enter_as_the_search_role(String searchRole) {
testCasesPage.enterSearchRole(searchRole);
}
@Then("no records should be displayed")
public void no_records_should_be_displayed() {
testCasesPage.areNoRecordsDisplayed();
}
@Then("a {string} message should be shown")
public void a_message_should_be_shown(String message) {
Assert.assertEquals(message, testCasesPage.getNoDataMessage());
}
@When("the user clicks on the Create button")
public void the_user_clicks_on_the_create_button() {
testCasesPage.clickCreateButton();
}
@Then("the Create Role modal should be displayed")
public void the_create_role_modal_should_be_displayed() {
testCasesPage.isCreateRoleModalDisplayed();
}
@When("the user leaves the Role Name empty")
public void the_user_leaves_the_role_name_empty() {
testCasesPage.leaveRoleNameEmpty();
}
@Then("the Create button remains disabled")
public void the_create_button_remains_disabled() {
testCasesPage.isCreateButtonDisabled();
}
@When("the user enters Role Name {string}")
public void the_user_enters_role_name(String roleName) {
testCasesPage.enterRoleName(roleName);
}
@When("the user enters Description {string}")
public void the_user_enters_description(String description) {
testCasesPage.enterDescription(description);
}
@Then("the role is created successfully")
public void the_role_is_created_successfully() {
testCasesPage.isRoleCreatedSuccessfully();
}
@Then("a success message is displayed")
public void a_success_message_is_displayed() {
testCasesPage.isSuccessMessageDisplayed();
}
@Then("the role appears in the list")
public void the_role_appears_in_the_list() {
testCasesPage.isRoleInList();
}
@When("the user enters an existing Role Name {string}")
public void the_user_enters_an_existing_role_name(String existingRoleName) {
testCasesPage.enterExistingRoleName(existingRoleName);
}
@Then("a validation error should be shown")
public void a_validation_error_should_be_shown() {
testCasesPage.isValidationErrorDisplayed();
}
@Then("the Role should not be created")
public void the_role_should_not_be_created() {
testCasesPage.isRoleCreated();
}
@When("the user clicks the Cancel button")
public void the_user_clicks_the_cancel_button() {
testCasesPage.clickCancelButton();
}
@Then("the modal should close")
public void the_modal_should_close() {
testCasesPage.isCreateRoleModalDisplayed();
}
@Then("no role should be created")
public void no_role_should_be_created() {
testCasesPage.isRoleCreated();
}
@When("the user clicks the Edit icon")
public void the_user_clicks_the_edit_icon() {
testCasesPage.clickEditIcon();
}
@When("the user updates the details")
public void the_user_updates_the_details() {
testCasesPage.updateRoleDetails();
}
@When("the user saves the changes")
public void the_user_saves_the_changes() {
testCasesPage.saveChanges();
}
@Then("the role should be updated successfully")
public void the_role_should_be_updated_successfully() {
testCasesPage.isRoleUpdatedSuccessfully();
}
@Then("the changes should be reflected in the list")
public void the_changes_should_be_reflected_in_the_list() {
testCasesPage.areChangesReflectedInList();
}
@When("the admin toggles status to {string}")
public void the_admin_toggles_status_to(String status) {
testCasesPage.toggleStatus(status);
}
@Then("the status should change to {string}")
public void the_status_should_change_to(String expectedStatus) {
Assert.assertEquals(expectedStatus, testCasesPage.getStatus());
}
@When("the admin refreshes the page")
public void the_admin_refreshes_the_page() {
testCasesPage.refreshPage();
}
@Then("the updated status should persist after the refresh")
public void the_updated_status_should_persist_after_the_refresh() {
testCasesPage.isStatusPersistedAfterRefresh();
}
@When("the admin leaves the Role Name empty")
public void the_admin_leaves_the_role_name_empty() {
testCasesPage.leaveRoleNameEmpty();
}
@Then("a validation message should be shown")
public void a_validation_message_should_be_shown() {
testCasesPage.isValidationMessageDisplayed();
}
@When("I enter special characters in the role name {string}")
public void i_enter_special_characters_in_the_role_name(String roleName) {
testCasesPage.enterSpecialCharactersInRoleName(roleName);
}
@Then("either the role name is accepted or a validation error is shown")
public void either_the_role_name_is_accepted_or_a_validation_error_is_shown() {
testCasesPage.isRoleNameAcceptedOrValidationErrorShown();
}
@When("I enter a Role Name exceeding the limit")
public void i_enter_a_role_name_exceeding_the_limit() {
testCasesPage.enterLongRoleName();
}
@Then("input should be restricted or a validation error should be shown")
public void input_should_be_restricted_or_a_validation_error_should_be_shown() {
testCasesPage.isInputRestrictedOrValidationErrorShown();
}
//    @When("the user clicks on the Create button")
//    @Then("the Create Role modal should be displayed")

@Then("a no data found message should be shown")
public void a_no_data_found_message_should_be_shown() {
testCasesPage.isNoDataFoundMessageDisplayed();
}
@When("i clickElement create")
public void i_click_create() {
testCasesPage.clickCreateButton();
}
@When("the user enters an existing role name")
public void the_user_enters_an_existing_role_name() {
testCasesPage.enterExistingRoleName();
}
@When("the admin toggles the status to {string}")
public void the_admin_toggles_the_status_to(String status) {
testCasesPage.toggleStatus(status);
}
@When("the user enters {string}")
public void the_user_enters(String input) {
testCasesPage.enterInput(input);
}
@When("the user clicks on create")
public void the_user_clicks_on_create() {
testCasesPage.clickCreateButton();
}
}
}