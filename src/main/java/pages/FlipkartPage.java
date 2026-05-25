package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlipkartPage {
    WebDriver driver;

    public FlipkartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name="q")
    WebElement searchBox;

    @FindBy(xpath="(//div[contains(text(),'realme ')])[1]")
    WebElement firstMobileName;

    @FindBy(xpath="(//div[@class=\"hZ3P6w DeU9vF\"])[1]")
    WebElement firstMobilePrice;

    @FindBy(xpath="(//li[@class='DTBslk'])[1]")
    WebElement firstMobileSpecs;

    public void searchMobile(String mobile) {
        searchBox.sendKeys(mobile);
        searchBox.submit();
    }

    public String getMobileName() { return firstMobileName.getText(); }
    public String getMobilePrice() { return firstMobilePrice.getText(); }
    public String getMobileSpecs() { return firstMobileSpecs.getText(); }
}
