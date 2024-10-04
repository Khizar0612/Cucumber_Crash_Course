package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private final WebDriver driver;

    private final By emailInputLocator = By.name("email");
    private final By passwordInputLocator = By.name("password");
    private final By loginButtonLocator = By.xpath("//input[@value='Login']");
    private final By forgottenPasswordLinkLocator = By.linkText("Forgotten Password");
//    private By logOutLinkLocator = By.linkText("Logout");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterEmail(String email){
        WebElement emailInput = driver.findElement(emailInputLocator);
        emailInput.sendKeys(email);
    }

    public void enterPass(String password){
        WebElement passInput = driver.findElement(passwordInputLocator);
        passInput.sendKeys(password);
    }

    public void clickLoginButton(){
        WebElement passInput = driver.findElement(loginButtonLocator);
        passInput.click();
    }

    public void clickForgottenPasswordLink(){
        WebElement forgottenPasswordLink = driver.findElement(forgottenPasswordLinkLocator);
        forgottenPasswordLink.click();
    }

    public boolean checkForgotPwdLink(){
        return driver.findElement(forgottenPasswordLinkLocator).isDisplayed();
    }

//    public boolean checkLogoutLink(){
//        return driver.findElement(forgottenPasswordLinkLocator).isDisplayed();
//    }

    public void login(String email, String password){
        enterEmail(email);
        enterPass(password);
        clickLoginButton();
    }

    public String getForgetPwdPageUrl(){
        String forgotPwdPageUrl;
        forgotPwdPageUrl = driver.getCurrentUrl();
        return forgotPwdPageUrl;
    }

}
