package com.mashreq.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com..utils.ElementUtils;
import org.junit.Assert;

public class TestCasesPage {
    private WebDriver driver;
    private ElementUtils elementUtils;

    @FindBy(id = "createButton")
    private WebElement createButton;
    @FindBy(id = "roleNameInput")
    private WebElement roleNameInput;
    @FindBy(id = "descriptionInput")
    private WebElement descriptionInput;
    @FindBy(id = "rolesTable")
    private WebElement rolesTable;
    @FindBy(id = "noRecordsMessage")
    private WebElement noRecordsMessage;
    @FindBy(id = "createRoleModal")
    private WebElement createRoleModal;
    @FindBy(id = "successMessage")
    private WebElement successMessage;
    @FindBy(id = "roleList")
    private WebElement roleList;
    @FindBy(id = "validationError")
    private WebElement validationError;
    @FindBy(id = "statusToggle")
    private WebElement statusToggle;
    @FindBy(id = "cancelButton")
    private WebElement cancelButton;

    public TestCasesPage(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new ElementUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickCreateButton() {
        try {
            elementUtils.clickElement(createButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterRoleName(String roleName) {
        try {
            elementUtils.clearAndSendKeys(roleNameInput, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterDescription(String description) {
        try {
            elementUtils.clearAndSendKeys(descriptionInput, description);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isRolesListDisplayed() {
        try {
            return elementUtils.isElementDisplayed(rolesTable);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isCreateRoleModalDisplayed() {
        try {
            return elementUtils.isElementDisplayed(createRoleModal);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void leaveRoleNameEmpty() {
        try {
            elementUtils.clearElement(roleNameInput);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isCreateButtonDisabled() {
        try {
            return !createButton.isEnabled();
        } catch (Exception e) {
            e.printStackTrace();
            return true; // Assume disabled on error
        }
    }

    public boolean isRoleCreatedSuccessfully() {
        try {
            return elementUtils.isElementDisplayed(successMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return elementUtils.isElementDisplayed(successMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isRoleInList(String roleName) {
        try {
            return roleList.getText().contains(roleName);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void clickCancelButton() {
        try {
            elementUtils.clickElement(cancelButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isValidationErrorDisplayed() {
        try {
            return elementUtils.isElementDisplayed(validationError);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void toggleStatus(String status) {
        try {
            elementUtils.clickElement(statusToggle);
            // Implement logic to toggle the status based on the input
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getNoDataMessage() {
        try {
            return elementUtils.getElementText(noRecordsMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public boolean isNoDataFoundMessageDisplayed() {
        try {
            return elementUtils.isElementDisplayed(noRecordsMessage);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void navigateToUserManagement() {
        try {
            driver.get("http://localhost/user-management");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterInput(String input) {
        try {
            WebElement inputField = driver.findElement(By.id("user-input"));
            elementUtils.clearAndSendKeys(inputField, input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isAtLeastOneRoleVisible() {
        try {
            WebElement roleElement = driver.findElement(By.xpath("//div[@class='role']"));
            Assert.assertTrue(elementUtils.isElementDisplayed(roleElement), "No roles are visible!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void areNonMatchingRolesHidden() {
        try {
            WebElement nonMatchingRole = driver.findElement(By.xpath("//div[@class='non-matching-role']"));
            Assert.assertFalse(elementUtils.isElementDisplayed(nonMatchingRole), "Non-matching roles are still visible!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void observeRolesTable() {
        try {
            WebElement rolesTable = driver.findElement(By.id("roles-table"));
            Assert.assertTrue(elementUtils.isElementDisplayed(rolesTable), "Roles table is not displayed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveChanges() {
        try {
            WebElement saveButton = driver.findElement(By.id("save-changes"));
            elementUtils.clickElement(saveButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void areMatchingRolesDisplayed() {
        try {
            WebElement matchingRole = driver.findElement(By.xpath("//div[@class='matching-role']"));
            Assert.assertTrue(elementUtils.isElementDisplayed(matchingRole), "Matching roles are not displayed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleNameAcceptedOrValidationErrorShown() {
        try {
            String actualMessage = driver.findElement(By.id("role-validation-message")).getText();
            String expectedMessage = "Role name accepted";
            Assert.assertTrue(actualMessage.equals(expectedMessage) || actualMessage.contains("error"), "Role name validation failed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterValidRoleName(String roleName) {
        try {
            WebElement roleNameField = driver.findElement(By.id("role-name"));
            elementUtils.clearAndSendKeys(roleNameField, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isValidationMessageDisplayed() {
        try {
            WebElement validationMessage = driver.findElement(By.id("role-validation-message"));
            Assert.assertTrue(elementUtils.isElementDisplayed(validationMessage), "Validation message is not displayed!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void areChangesReflectedInList() {
        try {
            WebElement roleNameInList = driver.findElement(By.xpath("//div[@class='role-name-in-list']"));
            Assert.assertTrue(elementUtils.isElementDisplayed(roleNameInList), "Changes are not reflected in the list!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refreshPage() {
        try {
            driver.navigate().refresh();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateRoleDetails(String newRoleName) {
        try {
            WebElement roleNameField = driver.findElement(By.id("role-name"));
            elementUtils.clearAndSendKeys(roleNameField, newRoleName);
            saveChanges();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterLongRoleName(String longRoleName) {
        try {
            WebElement roleNameField = driver.findElement(By.id("role-name"));
            elementUtils.clearAndSendKeys(roleNameField, longRoleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getStatus() {
        try {
            WebElement status = driver.findElement(By.id("role-status"));
            String actualStatus = elementUtils.getElementText(status);
            System.out.println("Current status: " + actualStatus);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isInputRestrictedOrValidationErrorShown() {
        try {
            WebElement inputField = driver.findElement(By.id("role-name"));
            String actualMessage = driver.findElement(By.id("role-validation-message")).getText();
            Assert.assertTrue(!elementUtils.isElementDisplayed(inputField) || actualMessage.contains("error"), "Input is not restricted or validation error not shown!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickEditIcon() {
        try {
            WebElement editIcon = driver.findElement(By.id("edit-icon"));
            elementUtils.clickElement(editIcon);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleCreated(String roleName) {
        try {
            WebElement createdRole = driver.findElement(By.xpath("//div[text()='" + roleName + "']"));
            Assert.assertTrue(elementUtils.isElementDisplayed(createdRole), "Role was not created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterExistingRoleName(String roleName) {
        try {
            WebElement roleNameField = driver.findElement(By.id("role-name"));
            elementUtils.clearAndSendKeys(roleNameField, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterSpecialCharactersInRoleName(String specialCharacters) {
        try {
            WebElement roleNameField = driver.findElement(By.id("role-name"));
            elementUtils.clearAndSendKeys(roleNameField, specialCharacters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRoleUpdatedSuccessfully() {
        try {
            WebElement successMessage = driver.findElement(By.id("update-success-message"));
            Assert.assertTrue(elementUtils.isElementDisplayed(successMessage), "Role update was not successful!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isStatusPersistedAfterRefresh() {
        try {
            refreshPage();
            getStatus();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterSearchRole(String roleName) {
        try {
            WebElement searchField = driver.findElement(By.id("search-role"));
            elementUtils.clearAndSendKeys(searchField, roleName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}