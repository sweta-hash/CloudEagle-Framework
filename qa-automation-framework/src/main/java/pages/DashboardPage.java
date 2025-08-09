package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//div[contains(text(),'Managed Applications')]/following-sibling::div")
    private WebElement managedAppCount;

    @FindBy(xpath = "//div[contains(text(),'Managed Applications')]")
    private WebElement managedApplicationsCard;

    public DashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public int getManagedApplicationsCount() {
        return Integer.parseInt(getText(managedAppCount).trim());
    }

    public void clickManagedApplicationsCard() {
        click(managedApplicationsCard);
    }
}