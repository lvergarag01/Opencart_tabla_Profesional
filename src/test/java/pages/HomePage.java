package pages;

import core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    private final By productCode = By.xpath("//li[contains(normalize-space(),'Product Code')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.get("base.url"));
    }

    public void openProduct(String productName) {
        WebElement product = driver.findElement(By.partialLinkText(productName));
        click(product);
        waitForPageTitleContains(productName.replace("\"", ""));
    }

    public String getProductCode() {
        return getText(driver.findElement(productCode));
    }
}
