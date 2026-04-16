package com.mashreq.stepdefinitions;

import com..utils.ElementUtils;
import org.junit.Assert;
import com.mashreq.driverfactory.DriverFactory;
import com.mashreq.pages.UserStoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class UserStory extends DriverFactory {
UserStoryPage userStoryPage = new UserStoryPage(driver);
@Given("the user is logged into the application")
public void the_user_is_logged_into_the_application() {
driver = DriverFactory.getDriver();
userStoryPage.loginToApplication();
}
@And("the user has access to Procurement module")
public void the_user_has_access_to_procurement_module() {
userStoryPage.accessProcurementModule();
}
@And("the user is on the Procurement module")
public void the_user_is_on_the_procurement_module() {
userStoryPage.navigateToProcurementModule();
}
@When("the user selects to create a new purchase order")
public void the_user_selects_to_create_a_new_purchase_order() {
userStoryPage.selectCreateNewPurchaseOrder();
}
@When("the user selects a vendor {string}")
public void the_user_selects_a_vendor(String vendor) {
userStoryPage.selectVendor(vendor);
}
@When("the user adds multiple chemical items {string} with quantities {string}")
public void the_user_adds_multiple_chemical_items_with_quantities(String chemical_items, String quantity) {
userStoryPage.addChemicalItems(chemical_items, quantity);
}
@When("the user enters a unique PO number {string}")
public void the_user_enters_a_unique_po_number(String po_number) {
userStoryPage.enterPONumber(po_number);
}
@When("the user saves the purchase order")
public void the_user_saves_the_purchase_order() {
userStoryPage.savePurchaseOrder();
}
@Then("the purchase order should be successfully created and saved")
public void the_purchase_order_should_be_successfully_created_and_saved() {
"Purchase order was not created successfully", userStoryPage.isPurchaseOrderCreated();
}
@Then("the saved details should include material name, PO number, and vendor name")
public void the_saved_details_should_include_material_name_po_number_and_vendor_name() {
"Saved details do not match expected values", userStoryPage.verifySavedDetails();
}
// DUPLICATE: @When("the user navigates to User Management")
public void the_user_navigates_to_user_management() {
userStoryPage.navigateToUserManagement();
}
@And("the user observes the roles table")
public void the_user_observes_the_roles_table() {
userStoryPage.observeRolesTable();
}
// DUPLICATE: @Then("the roles list should be displayed")
public void the_roles_list_should_be_displayed() {
"Roles list is not displayed", userStoryPage.isRolesListDisplayed();
}
// DUPLICATE: @Then("at least one role is visible")
public void at_least_one_role_is_visible() {
"No roles are visible", userStoryPage.isAtLeastOneRoleVisible();
}

@Given("the user enters a unique po number {string}")
public void the_user_enters_a_unique_po_number(String poNumber) {
userStoryPage.enterUniquePONumber(poNumber);
}
// DUPLICATE: @When("the user selects a vendor {string}")
public void the_user_selects_a_vendor(String vendorName) {
userStoryPage.selectVendor(vendorName);
}
@And("the user adds multiple chemical items with quantities {string}")
public void the_user_adds_multiple_chemical_items_with_quantities(String chemicalItems) {
userStoryPage.addChemicalItemsWithQuantities(chemicalItems);
}
@Then("the user should see the added items in the order summary")
public void the_user_should_see_the_added_items_in_the_order_summary() {
userStoryPage.isItemsDisplayedInOrderSummary();
}
}
}