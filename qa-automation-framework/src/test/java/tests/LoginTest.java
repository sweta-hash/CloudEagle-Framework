package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        test = extent.createTest("Valid Login Test");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("support+sandbox20@cloudeagle.ai", "[x1nkS6]8~f]A#U;");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}