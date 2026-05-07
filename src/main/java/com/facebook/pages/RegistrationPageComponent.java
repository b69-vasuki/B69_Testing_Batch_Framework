package com.facebook.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.facebook.base.basePage;
import com.facebook.model.RegistrationModel;
import com.facebook.utility.WaitUtil;

public class RegistrationPageComponent extends basePage {

    private WaitUtil waitUtil;

    public RegistrationPageComponent(WebDriver driver) {
        super(driver);
        this.waitUtil= new WaitUtil(driver);
    }

    By titleText = By.xpath("//span[text()='Get started on Facebook']");
    By facebookInfo = By.xpath(
            "//span[text()='Create an account to connect with friends, family and communities of people who share your interests.']");
    By firstName = By.xpath("//label[text()='First name']/preceding-sibling::input");
    By lastName = By.xpath("//label[text()='Surname']/preceding-sibling::input");
    By day = By.xpath("//span[text()='Day']/parent::div");
    By month = By.xpath("//span[text()='Month']/parent::div");
    By year = By.xpath("//span[text()='Year']/parent::div");
    By gender = By.xpath("//span[text()='Select your gender']/parent::div");
    By mobileNumber = By.xpath("//label[text()='Mobile number or email address']/preceding-sibling::input");
    By password = By.xpath("//label[text()='Password']/preceding-sibling::input");

    // action
    public void verifyRegistrationScreenTitle() {
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Get started on Facebook.");
    }

    public void enterFirstName(String first) {
        driver.findElement(firstName).sendKeys(first);
    }

    public void enterLastName(String last) throws InterruptedException {
        driver.findElement(lastName).sendKeys(last);
        Thread.sleep(2000);
    }

    public void selectDay(String dayValue) throws InterruptedException {
        driver.findElement(day).click();
        By dayOption = By.xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='" + dayValue + "']");
        waitUtil.waitForElementToBeVisible(dayOption);
        driver.findElement(dayOption).click();
    }
 
    public void selectMonth(String monthValue) throws InterruptedException {
        driver.findElement(month).click();
        By monthOption = By
                .xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='" + monthValue + "']");
        waitUtil.waitForElementToBeVisible(monthOption);
        driver.findElement(monthOption).click();
    }
 
    public void selectYear(String yearValue) {
        driver.findElement(year).click();
        By yearOption = By
                .xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='" + yearValue + "']");
        waitUtil.waitForElementToBeVisible(yearOption);
        driver.findElement(yearOption).click();
    }
 
    public void selectGender(String genderValue) {
        driver.findElement(gender).click();
        By genderOption = By
                .xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='" + genderValue + "']");
        waitUtil.waitForElementToBeVisible(genderOption);
        driver.findElement(genderOption).click();
    }

    public void enterMobileNumber(String mobileNumber) {
        driver.findElement(this.mobileNumber).sendKeys(mobileNumber);
    }

    public void enterPassword(String password) {
        driver.findElement(this.password).sendKeys(password);
    }

    // public void clickSubmitButton() {
    //     driver.findElement().click();
    // }

    public void fillRegistrationForm(RegistrationModel registrationModel) {
        driver.findElement(this.firstName).sendKeys(registrationModel.getFirstName());
        driver.findElement(this.lastName).sendKeys(registrationModel.getLastName());
        driver.findElement(day).click();
        By dayOption = By.xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='"
                + registrationModel.getDay() + "']");
        waitUtil.waitForElementToBeVisible(dayOption);
        driver.findElement(dayOption).click();
 
        driver.findElement(month).click();
        By monthOption = By.xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='"
                + registrationModel.getMonth() + "']");
        waitUtil.waitForElementToBeVisible(monthOption);
        driver.findElement(monthOption).click();
 
        driver.findElement(year).click();
        By yearOption = By.xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='"
                + registrationModel.getYear() + "']");
        waitUtil.waitForElementToBeVisible(yearOption);
        driver.findElement(yearOption).click();
 
        driver.findElement(gender).click();
        By genderOption = By.xpath("//div[@role='listbox']//div[@role='option' and normalize-space()='"
                + registrationModel.getGender() + "']");
        waitUtil.waitForElementToBeVisible(genderOption);
        driver.findElement(genderOption).click();
 
        driver.findElement(this.mobileNumber).sendKeys(registrationModel.getMobileNumber());
        driver.findElement(this.password).sendKeys(registrationModel.getPassword());
    }

}
