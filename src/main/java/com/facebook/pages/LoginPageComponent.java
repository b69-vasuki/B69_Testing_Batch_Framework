package com.facebook.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.facebook.base.basePage;
import com.facebook.utility.WaitUtil;

public class LoginPageComponent extends basePage {

    private WaitUtil waitUtil;

    public LoginPageComponent(WebDriver driver) {
        super(driver);
        this.waitUtil = new WaitUtil(driver);
    }

    By createNewAccountBtn = By.xpath("//a[@aria-label='Create new account']");


    //actions
    public void clickOnCreateNewAccountBtn() {
        waitUtil.waitForElementToBeclickable(createNewAccountBtn).click();
    }

}
