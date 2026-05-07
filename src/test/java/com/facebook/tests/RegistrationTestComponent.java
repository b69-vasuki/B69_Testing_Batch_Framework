package com.facebook.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.facebook.base.BaseTest;
import com.facebook.model.RegistrationModel;
import com.facebook.pages.LoginPageComponent;
import com.facebook.pages.RegistrationPageComponent;
import com.facebook.utility.ExtentListener;
import com.facebook.utility.FakerUtil;
import com.facebook.utility.RetryClass;

@Listeners(ExtentListener.class)
public class RegistrationTestComponent extends BaseTest {

    LoginPageComponent loginPage;
    RegistrationPageComponent registrationPageComponent;

    @Test(priority = 1, description = "Navigating to Facebook Registration page", retryAnalyzer = RetryClass.class)
    public void navigateToRegistrationPage() throws InterruptedException {
        loginPage = new LoginPageComponent(driver);
        loginPage.clickOnCreateNewAccountBtn();
    }

    @Test(priority = 2, description = "Verified Registration Screen title", retryAnalyzer = RetryClass.class)
    public void verifyRegistrationScreenTitle() {
        loginPage = new LoginPageComponent(driver);
        loginPage.clickOnCreateNewAccountBtn();
        registrationPageComponent = new RegistrationPageComponent(driver);
        registrationPageComponent.verifyRegistrationScreenTitle();
    }

    @Test(priority = 3, description = "Fill Reg form")
    public void fillRegForm() throws InterruptedException {
        loginPage = new LoginPageComponent(driver);
        loginPage.clickOnCreateNewAccountBtn();
        registrationPageComponent = new RegistrationPageComponent(driver);
        registrationPageComponent.enterFirstName(FakerUtil.getFirstName());
        registrationPageComponent.enterLastName(FakerUtil.getLastName());
        registrationPageComponent.selectDay("2");
        registrationPageComponent.selectMonth("January");
        registrationPageComponent.selectYear("2026");
        registrationPageComponent.selectGender("Female");
        registrationPageComponent.enterMobileNumber("785387564875");
        registrationPageComponent.enterPassword("PasswordSecure1234");

    }

    @Test(priority = 4, dataProvider = "RegistrationFormData", description = "Fill Reg form")
    public void fillRegForm1(RegistrationModel model) {
        loginPage = new LoginPageComponent(driver);
        loginPage.clickOnCreateNewAccountBtn();
        registrationPageComponent = new RegistrationPageComponent(driver);

        registrationPageComponent.fillRegistrationForm(model);
    }

    @DataProvider(name = "RegistrationFormData")
    public Object[][] getRegistrationModel() {
        RegistrationModel registrationModel = new RegistrationModel();
        registrationModel.setFirstNname("abc");
        registrationModel.setLastName("xyz");
        registrationModel.setDay("2");
        registrationModel.setMonth("January");
        registrationModel.setYear("2027");
        registrationModel.setGender("Female");
        registrationModel.setMobileNumber("988324264872");
        registrationModel.setPassword("PassSecure111");

        return new Object[][] {
                { registrationModel }
        };
    }

}
