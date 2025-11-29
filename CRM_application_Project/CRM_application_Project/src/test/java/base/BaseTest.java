package base;

import factory.DriverFactory;
import org.testng.annotations.*;
import utils.PropertiesUtils;

public class BaseTest {

    @BeforeClass(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional String browser) {
        String browserFromFile = PropertiesUtils.getProperty("browser");
        String useBrowser = (browser == null || browser.isBlank()) ? browserFromFile : browser;
        DriverFactory.initDriver(useBrowser);
        DriverFactory.getDriver().get(PropertiesUtils.getProperty("url"));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
