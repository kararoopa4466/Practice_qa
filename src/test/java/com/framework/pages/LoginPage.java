package com.framework.pages;

import com.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
    private WebDriver driver;


    private By loginEmail = By.name("email");
    private By password = By.name("password");
    private By loginBtn = By.cssSelector("button[type='submit']");
    private By signUpSubmitBtn = By.xpath("//button[@type='submit']");
    private By errorMsg = By.cssSelector(".error");
    private By loginTitle = By.xpath("//div[@data-slot='card-title']");
    private By titleDescription = By.xpath("//div[@data-slot='card-description']");
    private By signUpLink = By.xpath("//a[contains(@href,'sign-up')]");
    private By signUpTitle = By.xpath("//div[@data-slot='card-title']");
    private By accountType = By.xpath("//button[@role='combobox']");
    private By selectAccountType = By.xpath("//option[@value='member']");

    private By signupEmail = By.name("email");
    private By signuppassword = By.name("password");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String email) {
        WaitUtils.waitForElementVisible(driver,driver.findElement(signupEmail),60);
        driver.findElement(signupEmail).clear();
        driver.findElement(signupEmail).sendKeys(email);
    }

    public void enterPassword(String pwd) {
        driver.findElement(signuppassword).clear();
        driver.findElement(signuppassword).sendKeys(pwd);
    }

    public String getLoginTitle() {
        return driver.findElement(loginTitle).getText();
    }

    public String getSignUpTitle() {
        return driver.findElement(signUpTitle).getText();
    }

    public String getTitleDescription() {
        return driver.findElement(titleDescription).getText();
    }

    public void clickSignUp() {
        driver.findElement(signUpLink).click();
        WaitUtils.waitForPageLoad(driver,50000);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void clickSignUpSubBtn() {
        driver.findElement(signUpSubmitBtn).click();
    }

    public void selectAccountType(){
        driver.findElement(selectAccountType).click();
    }

    public void clickAccountType() {
        driver.findElement(accountType).click();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMsg).getText();
        } catch (Exception e) {
            return null;
        }
    }
}
