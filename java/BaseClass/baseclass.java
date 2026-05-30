package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class baseclass {

    protected Properties prop;
    public static WebDriver driver;

    public void loadconfig() throws IOException {

        prop = new Properties();

        FileInputStream fil = new FileInputStream(
                "src/test/resources/properties/config.properties");

        prop.load(fil);
    }

    public void setup() {

        launchbrowser();
        configurebrowser();
    }

    private void launchbrowser() {

        String browser = prop.getProperty("browser");

        if(browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        } else if(browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else if(browser.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        } else {

            throw new IllegalArgumentException(
                    "Browser not supported " + browser);
        }
    }

    private void configurebrowser() {

        int implicitwait =
                Integer.parseInt(prop.getProperty("implicitwait"));

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(implicitwait));

        driver.manage().window().maximize();

        driver.get(prop.getProperty("url"));
    }

    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}