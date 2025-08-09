package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.ApplicationsPage;

public class DashboardTest extends BaseTest {

    @Test
    public void testDashboardToApplicationCount() {
        test = extent.createTest("Dashboard to Applications Page Count Match");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("support+sandbox20@cloudeagle.ai", "[x1nkS6]8~f]A#U;");

        DashboardPage dashboardPage = new DashboardPage(driver);
        int dashboardCount = dashboardPage.getManagedApplicationsCount();
        dashboardPage.clickManagedApplicationsCard();

        ApplicationsPage applicationsPage = new ApplicationsPage(driver);
        int applicationsCount = applicationsPage.getApplicationsCount();

        Assert.assertEquals(dashboardCount, applicationsCount, "Count mismatch!");
    }
}