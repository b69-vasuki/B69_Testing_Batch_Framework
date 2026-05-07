package com.facebook.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.facebook.pages.LoginPageComponent;

public class LoginTestComponent {

    WebDriver driver;
     LoginPageComponent loginPage;

    public void setUp() {

        driver = new ChromeDriver();
        driver.get("");

          loginPage = new LoginPageComponent(driver);

       
    }
    
}
