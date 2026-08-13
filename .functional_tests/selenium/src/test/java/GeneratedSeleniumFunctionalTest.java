import java.io.ByteArrayInputStream;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

class GeneratedSeleniumFunctionalTest {

    /**
     * Capture a screenshot and attach it to the Allure report.
     * Called automatically on test failure.
     */
    static void captureScreenshot(WebDriver driver) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Screenshot on failure", "image/png",
                new ByteArrayInputStream(screenshot), ".png");
        } catch (Exception ignored) {
            // Driver may already be closed
        }
    }

    @Description("Verify /about.jsp displays heading About")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__aboutjsp_displays_heading_About() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /about.jsp");
            driver.get(baseUrl + "/about.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: About");
            assertTrue(driver.getPageSource().contains("About"), "Expected text on page: About");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /about.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__aboutjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /about.jsp");
            driver.get(baseUrl + "/about.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: About");
            assertTrue(driver.getPageSource().contains("About"), "Expected text on page: About");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /department-details.jsp displays heading Department Details")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__departmentdetailsjsp_displays_heading_Department_Details() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /department-details.jsp");
            driver.get(baseUrl + "/department-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Department Details");
            assertTrue(driver.getPageSource().contains("Department Details"), "Expected text on page: Department Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /department-details.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__departmentdetailsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /department-details.jsp");
            driver.get(baseUrl + "/department-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Department Details");
            assertTrue(driver.getPageSource().contains("Department Details"), "Expected text on page: Department Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /departments.jsp displays heading Departments")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__departmentsjsp_displays_heading_Departments() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /departments.jsp");
            driver.get(baseUrl + "/departments.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Departments");
            assertTrue(driver.getPageSource().contains("Departments"), "Expected text on page: Departments");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /departments.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__departmentsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /departments.jsp");
            driver.get(baseUrl + "/departments.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Departments");
            assertTrue(driver.getPageSource().contains("Departments"), "Expected text on page: Departments");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /employee-details.jsp displays heading Employee Details")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__employeedetailsjsp_displays_heading_Employee_Details() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-details.jsp");
            driver.get(baseUrl + "/employee-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employee Details");
            assertTrue(driver.getPageSource().contains("Employee Details"), "Expected text on page: Employee Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /employee-details.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__employeedetailsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-details.jsp");
            driver.get(baseUrl + "/employee-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employee Details");
            assertTrue(driver.getPageSource().contains("Employee Details"), "Expected text on page: Employee Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /employee-report.jsp displays heading Employee Report")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__employeereportjsp_displays_heading_Employee_Report() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-report.jsp");
            driver.get(baseUrl + "/employee-report.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employee Report");
            assertTrue(driver.getPageSource().contains("Employee Report"), "Expected text on page: Employee Report");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
            Allure.step("Assert text visible: Department");
            assertTrue(driver.getPageSource().contains("Department"), "Expected text on page: Department");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /employee-report.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__employeereportjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-report.jsp");
            driver.get(baseUrl + "/employee-report.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employee Report");
            assertTrue(driver.getPageSource().contains("Employee Report"), "Expected text on page: Employee Report");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /employees.jsp displays heading Employees")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__employeesjsp_displays_heading_Employees() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employees.jsp");
            driver.get(baseUrl + "/employees.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
            Allure.step("Assert text visible: ID");
            assertTrue(driver.getPageSource().contains("ID"), "Expected text on page: ID");
            Allure.step("Assert text visible: Name");
            assertTrue(driver.getPageSource().contains("Name"), "Expected text on page: Name");
            Allure.step("Assert text visible: Role");
            assertTrue(driver.getPageSource().contains("Role"), "Expected text on page: Role");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /employees.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__employeesjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employees.jsp");
            driver.get(baseUrl + "/employees.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employees");
            assertTrue(driver.getPageSource().contains("Employees"), "Expected text on page: Employees");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /help.jsp displays heading Help")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__helpjsp_displays_heading_Help() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /help.jsp");
            driver.get(baseUrl + "/help.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Help");
            assertTrue(driver.getPageSource().contains("Help"), "Expected text on page: Help");
            Allure.step("Assert text visible: How to use the portal");
            assertTrue(driver.getPageSource().contains("How to use the portal"), "Expected text on page: How to use the portal");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /help.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__helpjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /help.jsp");
            driver.get(baseUrl + "/help.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Help");
            assertTrue(driver.getPageSource().contains("Help"), "Expected text on page: Help");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /home.jsp displays heading Home")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__homejsp_displays_heading_Home() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /home.jsp");
            driver.get(baseUrl + "/home.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Home");
            assertTrue(driver.getPageSource().contains("Home"), "Expected text on page: Home");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /home.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__homejsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /home.jsp");
            driver.get(baseUrl + "/home.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Home");
            assertTrue(driver.getPageSource().contains("Home"), "Expected text on page: Home");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Navigate to /index.jsp and verify page content renders correctly")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Navigate_to__indexjsp_and_verify_page_content_renders_correctly() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /index.jsp");
            driver.get(baseUrl + "/index.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /index.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__indexjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /index.jsp");
            driver.get(baseUrl + "/index.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Fill and submit /login.jsp form (username, password) and verify response")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Fill_and_submit__loginjsp_form_username_password_and_verify_response() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Employee Portal Login");
            assertTrue(driver.getPageSource().contains("Employee Portal Login"), "Expected text on page: Employee Portal Login");
            Allure.step("Fill field: [name=username]");
            field = driver.findElement(By.cssSelector("[name=username]"));
            assertNotNull(field, "Form field should exist: [name=username]");
            field.clear();
            field.sendKeys("TestUser");
            Allure.step("Fill field: [name=password]");
            field = driver.findElement(By.cssSelector("[name=password]"));
            assertNotNull(field, "Form field should exist: [name=password]");
            field.clear();
            field.sendKeys("TestPassword123!");
            Allure.step("Click element: button:has-text(\"Submit\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Submit\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Submit\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500");
            assertFalse(driver.getPageSource().contains("500"), "Text should not appear: 500");
            Allure.step("Assert text not visible: Exception");
            assertFalse(driver.getPageSource().contains("Exception"), "Text should not appear: Exception");
            Allure.step("Assert element visible: a[href*='home.jsp']");
            assertNotNull(driver.findElement(By.cssSelector("a[href*='home.jsp']")), "Element should be visible: a[href*='home.jsp']");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /login.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__loginjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Employee Portal Login");
            assertTrue(driver.getPageSource().contains("Employee Portal Login"), "Expected text on page: Employee Portal Login");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit empty form on /login.jsp shows validation error")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_empty_form_on__loginjsp_shows_validation_error() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Click element: button:has-text(\"Submit\"), input[type=submit], button");
            btn = driver.findElement(By.xpath("//button[contains(text(), \"Submit\")] | //input[@type=\"submit\"] | //button"));
            assertNotNull(btn, "Clickable element should exist: button:has-text(\"Submit\"), input[type=submit], button");
            btn.click();
            Allure.step("Assert text not visible: 500 Internal Server Error");
            assertFalse(driver.getPageSource().contains("500 Internal Server Error"), "Text should not appear: 500 Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /profile.jsp displays heading User Profile")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__profilejsp_displays_heading_User_Profile() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile.jsp");
            driver.get(baseUrl + "/profile.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: User Profile");
            assertTrue(driver.getPageSource().contains("User Profile"), "Expected text on page: User Profile");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /profile.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__profilejsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /profile.jsp");
            driver.get(baseUrl + "/profile.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: User Profile");
            assertTrue(driver.getPageSource().contains("User Profile"), "Expected text on page: User Profile");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /project-details.jsp displays heading Project Details")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__projectdetailsjsp_displays_heading_Project_Details() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /project-details.jsp");
            driver.get(baseUrl + "/project-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Project Details");
            assertTrue(driver.getPageSource().contains("Project Details"), "Expected text on page: Project Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /project-details.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__projectdetailsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /project-details.jsp");
            driver.get(baseUrl + "/project-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Project Details");
            assertTrue(driver.getPageSource().contains("Project Details"), "Expected text on page: Project Details");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /projects.jsp displays heading Projects")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__projectsjsp_displays_heading_Projects() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /projects.jsp");
            driver.get(baseUrl + "/projects.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Projects");
            assertTrue(driver.getPageSource().contains("Projects"), "Expected text on page: Projects");
            Allure.step("Assert element visible: table");
            assertNotNull(driver.findElement(By.cssSelector("table")), "Element should be visible: table");
            Allure.step("Assert text visible: Project");
            assertTrue(driver.getPageSource().contains("Project"), "Expected text on page: Project");
            Allure.step("Assert text visible: Owner");
            assertTrue(driver.getPageSource().contains("Owner"), "Expected text on page: Owner");
            Allure.step("Assert text visible: Status");
            assertTrue(driver.getPageSource().contains("Status"), "Expected text on page: Status");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /projects.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__projectsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /projects.jsp");
            driver.get(baseUrl + "/projects.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Projects");
            assertTrue(driver.getPageSource().contains("Projects"), "Expected text on page: Projects");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /reports.jsp displays heading Reports")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__reportsjsp_displays_heading_Reports() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /reports.jsp");
            driver.get(baseUrl + "/reports.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Reports");
            assertTrue(driver.getPageSource().contains("Reports"), "Expected text on page: Reports");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /reports.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__reportsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /reports.jsp");
            driver.get(baseUrl + "/reports.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Reports");
            assertTrue(driver.getPageSource().contains("Reports"), "Expected text on page: Reports");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify /settings.jsp displays heading Settings")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify__settingsjsp_displays_heading_Settings() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /settings.jsp");
            driver.get(baseUrl + "/settings.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Settings");
            assertTrue(driver.getPageSource().contains("Settings"), "Expected text on page: Settings");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Page /settings.jsp renders without errors")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Page__settingsjsp_renders_without_errors() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /settings.jsp");
            driver.get(baseUrl + "/settings.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text not visible: Internal Server Error");
            assertFalse(driver.getPageSource().contains("Internal Server Error"), "Text should not appear: Internal Server Error");
            Allure.step("Assert text not visible: NullPointerException");
            assertFalse(driver.getPageSource().contains("NullPointerException"), "Text should not appear: NullPointerException");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
            Allure.step("Assert text visible: Settings");
            assertTrue(driver.getPageSource().contains("Settings"), "Expected text on page: Settings");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify servlet /portal (PortalServlet) business logic")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    void Verify_servlet__portal_PortalServlet_business_logic() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /portal");
            driver.get(baseUrl + "/portal");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert element visible: body");
            assertNotNull(driver.findElement(By.cssSelector("body")), "Element should be visible: body");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Login with valid credentials")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Login_with_valid_credentials() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /login.jsp");
            driver.get(baseUrl + "/login.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Fill field: [name=username]");
            field = driver.findElement(By.cssSelector("[name=username]"));
            assertNotNull(field, "Form field should exist: [name=username]");
            field.clear();
            field.sendKeys("admin");
            Allure.step("Fill field: [name=password]");
            field = driver.findElement(By.cssSelector("[name=password]"));
            assertNotNull(field, "Form field should exist: [name=password]");
            field.clear();
            field.sendKeys("password");
            Allure.step("Click element: button[type=submit]");
            btn = driver.findElement(By.cssSelector("button[type=submit]"));
            assertNotNull(btn, "Clickable element should exist: button[type=submit]");
            btn.click();
            Allure.step("Assert text visible: Employee Portal Login");
            assertTrue(driver.getPageSource().contains("Employee Portal Login"), "Expected text on page: Employee Portal Login");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Submit CI Request form with valid data")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Submit_CI_Request_form_with_valid_data() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /home.jsp");
            driver.get(baseUrl + "/home.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Fill field: [name=appName]");
            field = driver.findElement(By.cssSelector("[name=appName]"));
            assertNotNull(field, "Form field should exist: [name=appName]");
            field.clear();
            field.sendKeys("TestApp");
            Allure.step("Fill field: [name=requestedBy]");
            field = driver.findElement(By.cssSelector("[name=requestedBy]"));
            assertNotNull(field, "Form field should exist: [name=requestedBy]");
            field.clear();
            field.sendKeys("admin");
            Allure.step("Click element: button[type=submit]");
            btn = driver.findElement(By.cssSelector("button[type=submit]"));
            assertNotNull(btn, "Clickable element should exist: button[type=submit]");
            btn.click();
            Allure.step("Assert text visible: CI Request submitted successfully");
            assertTrue(driver.getPageSource().contains("CI Request submitted successfully"), "Expected text on page: CI Request submitted successfully");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Navigate to About page")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Navigate_to_About_page() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /about.jsp");
            driver.get(baseUrl + "/about.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: About");
            assertTrue(driver.getPageSource().contains("About"), "Expected text on page: About");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify Department Details page content")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_Department_Details_page_content() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /department-details.jsp");
            driver.get(baseUrl + "/department-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Department: Engineering");
            assertTrue(driver.getPageSource().contains("Department: Engineering"), "Expected text on page: Department: Engineering");
            Allure.step("Assert text visible: Manager: Priya Kumar");
            assertTrue(driver.getPageSource().contains("Manager: Priya Kumar"), "Expected text on page: Manager: Priya Kumar");
            Allure.step("Assert text visible: Employees: 25");
            assertTrue(driver.getPageSource().contains("Employees: 25"), "Expected text on page: Employees: 25");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify Employee Report page content")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_Employee_Report_page_content() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employee-report.jsp");
            driver.get(baseUrl + "/employee-report.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Department: Engineering");
            assertTrue(driver.getPageSource().contains("Department: Engineering"), "Expected text on page: Department: Engineering");
            Allure.step("Assert text visible: Employees: 25");
            assertTrue(driver.getPageSource().contains("Employees: 25"), "Expected text on page: Employees: 25");
            Allure.step("Assert text visible: Quality: 12");
            assertTrue(driver.getPageSource().contains("Quality: 12"), "Expected text on page: Quality: 12");
            Allure.step("Assert text visible: Business: 8");
            assertTrue(driver.getPageSource().contains("Business: 8"), "Expected text on page: Business: 8");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify Employees page content")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_Employees_page_content() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /employees.jsp");
            driver.get(baseUrl + "/employees.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: ID: 101");
            assertTrue(driver.getPageSource().contains("ID: 101"), "Expected text on page: ID: 101");
            Allure.step("Assert text visible: Name: Anitha");
            assertTrue(driver.getPageSource().contains("Name: Anitha"), "Expected text on page: Name: Anitha");
            Allure.step("Assert text visible: Role: Java Developer");
            assertTrue(driver.getPageSource().contains("Role: Java Developer"), "Expected text on page: Role: Java Developer");
            Allure.step("Assert text visible: Department: Engineering");
            assertTrue(driver.getPageSource().contains("Department: Engineering"), "Expected text on page: Department: Engineering");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify Reports page content")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_Reports_page_content() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /reports.jsp");
            driver.get(baseUrl + "/reports.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Available reports:");
            assertTrue(driver.getPageSource().contains("Available reports:"), "Expected text on page: Available reports:");
            Allure.step("Assert text visible: Employee Summary");
            assertTrue(driver.getPageSource().contains("Employee Summary"), "Expected text on page: Employee Summary");
            Allure.step("Assert text visible: Department Summary");
            assertTrue(driver.getPageSource().contains("Department Summary"), "Expected text on page: Department Summary");
            Allure.step("Assert text visible: Project Status");
            assertTrue(driver.getPageSource().contains("Project Status"), "Expected text on page: Project Status");
            Allure.step("Assert text visible: Monthly Activity");
            assertTrue(driver.getPageSource().contains("Monthly Activity"), "Expected text on page: Monthly Activity");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
    @Description("Verify Project Details page content")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void Verify_Project_Details_page_content() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:53227");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            // Selenium 4.25+ has built-in SeleniumManager — no WebDriverManager needed
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            WebElement field = null;
            WebElement btn = null;
            Allure.step("Navigate to /project-details.jsp");
            driver.get(baseUrl + "/project-details.jsp");
            // Verify page loaded successfully
            String pageTitle = driver.getTitle();
            assertNotNull(pageTitle, "Page title should not be null");
            String source = driver.getPageSource();
            assertFalse(source.contains("404"), "Page should not return 404");
            assertFalse(source.contains("500"), "Page should not return 500 error");
            assertFalse(source.contains("Service Unavailable"), "Service should be available");
            Allure.step("Assert text visible: Project: Migration Accelerator");
            assertTrue(driver.getPageSource().contains("Project: Migration Accelerator"), "Expected text on page: Project: Migration Accelerator");
            Allure.step("Assert text visible: Technology: Java, JSP, Open Liberty");
            assertTrue(driver.getPageSource().contains("Technology: Java, JSP, Open Liberty"), "Expected text on page: Technology: Java, JSP, Open Liberty");
            Allure.step("Assert text visible: Status: Active");
            assertTrue(driver.getPageSource().contains("Status: Active"), "Expected text on page: Status: Active");
        } catch (Exception | AssertionError e) {
            captureScreenshot(driver);
            throw e;
        } finally {
            driver.quit();
        }
    }
}
