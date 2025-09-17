package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.AuthenticationPage;
import com.e2etests.automation.utils.Setup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class AuthenticationStepDefinition {

    private AuthenticationPage authentificationPage;

    public AuthenticationStepDefinition() {
        this.authentificationPage = new AuthenticationPage();
    }

    @Given("User connect on mercury site")
    public void userConnectOnMercurySite() {
        authentificationPage.goToUrl();
    }

    @When("User enters username as {string}")
    public void userEntersUsernameAs(String username) {
        authentificationPage.fillUserName(username);
    }

    @When("User enters password as {string}")
    public void userEntersPasswordAs(String password) {
        authentificationPage.fillPassword(password);
    }

    @When("User clicks on Submit button")
    public void userClicksOnSubmitButton() {
        authentificationPage.clickOnBtnSubmit();
    }

    @Then("User should be redirected to the dashboard {string}")
    public void userShouldBeRedirectedToTheDashboard(String loginMsg) {
        String msgSuccessLogin = authentificationPage.getMsgLogin();
        Assert.assertEquals(loginMsg, msgSuccessLogin);

    }
}
