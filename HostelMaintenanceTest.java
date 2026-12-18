import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.*;

public class HostelMaintenanceTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
               .implicitlyWait(Duration.ofSeconds(5));

        File file = new File(
            "src/main/resources/HostelMaintainance.html"
        );

        driver.get(file.toURI().toString());
    }

    // 1. ENTER DETAILS AND SUBMIT REQUEST
    @Test(priority = 1)
    public void submitRequest() {

        driver.findElement(By.id("student"))
              .sendKeys("Rahul");

        driver.findElement(By.id("room"))
              .sendKeys("101");

        Select category = new Select(
            driver.findElement(By.id("category"))
        );

        category.selectByVisibleText("Electrical");

        driver.findElement(By.id("issue"))
              .sendKeys("Fan Repair");

        driver.findElement(By.id("date"))
              .sendKeys("2026-12-20");

        driver.findElement(By.id("urgent")).click();

        driver.findElement(By.id("submit")).click();

        String result = driver.findElement(By.id("result")).getText();

        Assert.assertEquals(
            result,
            "Maintenance Request Submitted Successfully!"
        );

        Assert.assertTrue(
            driver.findElement(By.id("recordBody"))
                  .getText().contains("Rahul")
        );
    }

    // 2. SEARCH BY ROOM NUMBER
    @Test(priority = 2)
    public void searchRecord() {

        driver.findElement(By.id("search"))
              .sendKeys("101");

        driver.findElement(By.id("searchBtn")).click();

        String data = driver.findElement(By.id("recordBody")).getText();

        Assert.assertTrue(data.contains("101"));

        System.out.println("Search Successful");
    }

    // 3. SHOW ALL RECORDS
    @Test(priority = 3)
    public void showAllRecords() {

        driver.findElement(By.id("showAll")).click();

        Assert.assertTrue(
            driver.findElement(By.id("recordBody"))
                  .getText().contains("Rahul")
        );

        System.out.println("All Records Displayed");
    }

    // 4. CLEAR FORM
    @Test(priority = 4)
    public void clearForm() {

        driver.findElement(By.id("student"))
              .sendKeys("Test Student");

        driver.findElement(By.id("clear")).click();

        String value = driver.findElement(By.id("student")).getAttribute("value");

        Assert.assertEquals(value, "");

        System.out.println("Form Cleared");
    }

    // 5. DELETE RECORD
    @Test(priority = 5)
    public void deleteRecord() {

        driver.findElement(By.id("recordBody"))
              .findElement(By.tagName("button"))
              .click();

        String data = driver.findElement(By.id("recordBody")).getText();

        Assert.assertFalse(data.contains("Rahul"));

        System.out.println("Record Deleted");
    }

    // 6. BROWSER NAVIGATION
    @Test(priority = 6)
    public void navigation() throws InterruptedException {

        driver.navigate().refresh();

        System.out.println("Page Refreshed");
        Thread.sleep(5000);

        File help = new File("src/main/resources/Help.html");

        driver.navigate().to(help.toURI().toString());

        System.out.println("Help Page Opened");
        Thread.sleep(5000);

        driver.navigate().back();

        System.out.println("Navigated Back");
        Thread.sleep(5000);

        driver.navigate().forward();

        System.out.println("Navigated Forward");
        Thread.sleep(5000);

        driver.navigate().back();
    }

    // 7. BROWSER MANAGEMENT
    @Test(priority = 7)
    public void manageBrowser() {

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        System.out.println("Browser Managed Successfully");
    }

    // 8. MULTIPLE WINDOWS
    @Test(priority = 8)
    public void windows() {

        String mainWindow = driver.getWindowHandle();

        driver.findElement(By.id("help")).click();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(
            ExpectedConditions.numberOfWindowsToBe(2)
        );

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(mainWindow)) {

                driver.switchTo().window(window);

                System.out.println(driver.getTitle());

                driver.close();
            }
        }

        driver.switchTo().window(mainWindow);

        System.out.println("Returned to Main Window");
    }

    @AfterClass
    public void closeBrowser() {
    	driver.quit();

       
    }
}