package com.e2etests.automation.page_objects;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class AuthenticationPage {

    private ConfigFileReader configfilereader;

    /**
     * @FindBy
     **/
    @FindBy(how = How.NAME, using = "userName")
    public static WebElement userName;

    @FindBy(how = How.NAME, using = "password")
    public static WebElement password;

    @FindBy(how = How.NAME, using = "submit")
    public static WebElement btnSubmit;

    @FindBy(how = How.TAG_NAME, using = "h3")
    public static WebElement welcomeMsg;

    public AuthenticationPage() {
        PageFactory.initElements(Setup.getDriver(), this);
        this.configfilereader = new ConfigFileReader();
    }

    /**
     * Create methods
     **/
    public void goToUrl() {

        Setup.getDriver().get(configfilereader.getProperties("home.url"));
    }

    public void fillUserName(String name) {
        userName.sendKeys(name);

    }

    public void fillPassword(String pwd) {
        password.sendKeys(pwd);

    }

    public void clickOnBtnSubmit() {
        btnSubmit.click();

    }

    public String getMsgLogin() {
        return welcomeMsg.getText();
    }


}
