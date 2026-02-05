package com.CRM.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.CRM.Utility.Utility;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locators
    private By email = By.id("email-id");
    private By pwd = By.id("password");
    private By btn = By.name("submit-name");
    private By signOut = By.xpath("//a[contains(text(),'Sign')]");

    // login
    public String doLogin(String em, String ps) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(em);
        driver.findElement(pwd).sendKeys(ps);
        driver.findElement(btn).click();

        Utility.getScreenshot(driver);
        return driver.getCurrentUrl();
    }

    // logout
    public String doLogout() {

        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();

        Utility.getScreenshot(driver);
        return driver.getCurrentUrl();
    }
}
