package com.facebook.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.facebook.utility.ExtentManager;

public class BaseTest {

    public WebDriver driver;
    public Properties config;
    ExtentReports extentReports;

    @BeforeSuite
    public void startReport() {
        extentReports = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUp() throws IOException {

        config = new Properties();
        FileInputStream fileInputStream = new FileInputStream("B69_Framework/resources/config.properties");
        config.load(fileInputStream);

        String browser = System.getProperty("browser", "chrome");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void captureScreenshotsOnFailure(ITestResult results) {

        if (results.getStatus() == ITestResult.FAILURE) {

            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String dest = System.getProperty("user.dir") + "/screenshots/" + results.getMethod() + ".png";
            try {
                Files.copy(src.toPath(), Paths.get(dest));

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
