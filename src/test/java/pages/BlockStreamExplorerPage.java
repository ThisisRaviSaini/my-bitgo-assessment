package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BlockStreamExplorerPage {

    private WebDriver driver;

    private By searchBox = By.xpath("//input[@type='search' and @name='q']");
    private By searchButton = By.xpath("//button[@class='search-bar-submit']");



    public BlockStreamExplorerPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeadingText(String number) {
        WebElement element = driver.findElement(By.xpath("//h3[text()='"+number+" of 2875 Transactions']"));
        return element.getText();
    }

    public void searchItem(String item) {
        driver.findElement(searchBox).sendKeys(item);
        driver.findElement(searchButton).click();
    }

}
