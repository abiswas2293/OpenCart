package utility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.concurrent.TimeUnit;

public class Baseclass {
    public static WebDriver driver;
@BeforeTest
    public void OpenBrowser() throws InterruptedException {
        driver=new FirefoxDriver();
        WebDriverManager.firefoxdriver().setup();

        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/");
        driver.manage().timeouts().implicitlyWait(2000, TimeUnit.MILLISECONDS);
    }

   // @AfterTest
    //public void closeBrowser(){
    //driver.quit();
   // }
}
