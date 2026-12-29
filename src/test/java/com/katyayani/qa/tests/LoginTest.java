package com.katyayani.qa.tests;

import com.katyayani.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "TC-01 Login with an unregistered email shows an error")
    public void unregisteredUserCannotLogin() {
        LoginPage page = new LoginPage(driver).open()
                .login("not.registered.qa@example.com", "wrong-password");
        Assert.assertEquals(page.errorMessage(), "Your email or password is incorrect!");
    }

    @Test(description = "TC-02 Login with a badly formed email is blocked")
    public void malformedEmailIsBlocked() {
        LoginPage page = new LoginPage(driver).open().login("not-an-email", "wrong-password");
        Assert.assertTrue(page.emailIsRejectedByBrowser());
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/login"));
    }
}
