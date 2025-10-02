package test;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BlockStreamExplorerPage;
import utils.ExcelDataProvider;

import static utils.DriverFactory.driver;


public class BitGoTest extends BaseTest {


    @Test
    public void validateHeadingTest() {
        ExcelDataProvider excelDataProvider = new ExcelDataProvider();
        String pageNumber = excelDataProvider.getData("TC-01", "Page-Number");
        System.out.println("Page Number : "+pageNumber);
        BlockStreamExplorerPage blockStreamExplorerPage = new BlockStreamExplorerPage(driver);

        blockStreamExplorerPage.searchItem(excelDataProvider.getData("TC-01", "Block-Id"));

        String heading = blockStreamExplorerPage.getHeadingText(pageNumber);

        Assert.assertEquals(heading, excelDataProvider.getData("TC-01", "Heading-Message").replace("myNumber", pageNumber));
    }



    @Test
    public void validateOneOutput() {
//Didn't get the Question
    }
}
