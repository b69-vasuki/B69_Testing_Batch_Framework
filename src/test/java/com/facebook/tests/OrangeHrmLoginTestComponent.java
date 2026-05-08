package com.facebook.tests;

import org.testng.annotations.Test;

import com.facebook.base.BaseTest;

public class OrangeHrmLoginTestComponent extends BaseTest{

    //Prajakta needs to complete test case automation for this

    @Test
    public void loginWithCorrectCred(){
         driver.get(config.getProperty("OrangeHRM_URL"));
    }
    
}
