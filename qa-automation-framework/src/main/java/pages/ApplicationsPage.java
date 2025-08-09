package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApplicationsPage extends BasePage {

    @FindBy(xpath = "//table//tr")
    private List<WebElement> applicationRows;

    public ApplicationsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public int getApplicationsCount() {
        return applicationRows.size() - 1; // Assuming first row is header
    }
}