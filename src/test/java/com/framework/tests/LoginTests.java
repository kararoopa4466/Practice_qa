package com.framework.tests;

import com.framework.core.BaseTest;
import com.framework.pages.LoginPage;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(enabled = false)
    public void verifyLogin() {
        LoginPage login = new LoginPage(driver);
        login.enterUsername("kara.roopa4466@gmail.com");
        login.enterPassword("@SmallWorld");
        login.clickLogin();

        // simple assertion - change as per app behavior
        Assert.assertEquals(login.getLoginTitle(),"ログイン");
        Assert.assertEquals(login.getTitleDescription(),"VISA Cloud 申請サービスβ版");
    }


    @Test(enabled = true)
    public void verifyNewRegistration() throws InterruptedException{
        LoginPage login = new LoginPage(driver);

        //signup
        login.clickSignUp();
        Thread.sleep(40000);
        Assert.assertEquals(login.getSignUpTitle(),"新規登録");
        Assert.assertEquals(login.getTitleDescription(),"VISA Cloud 申請サービスβ版");

        login.enterUsername("kara.roopa46@gmail.com");
        login.enterPassword("@SmallWorld");
        login.clickAccountType();
        Thread.sleep(30000);
        login.selectAccountType();
        Thread.sleep(40000);
        login.clickSignUpSubBtn();
           }

}
