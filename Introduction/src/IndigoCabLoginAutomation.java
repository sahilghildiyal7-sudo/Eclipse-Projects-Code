import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class IndigoCabLoginAutomation {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final String LOGIN_URL = "https://admin.indigocab.com/login";
    
    // Constructor
    public IndigoCabLoginAutomation() {
        setupDriver();
    }
    
    // Setup ChromeDriver with options
    private void setupDriver() {
        try {
            // Set ChromeDriver path (update this path according to your system)
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\my pc\\Documents\\chromedriver-win64");
            // Chrome options for better automation
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--disable-extensions");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            
            // Initialize driver and wait
            driver = new ChromeDriver(options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Set implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            System.out.println("WebDriver initialized successfully");
            
        } catch (Exception e) {
            System.err.println("Error setting up WebDriver: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Navigate to login page
    public void navigateToLoginPage() {
        try {
            driver.get(LOGIN_URL);
            System.out.println("Navigated to: " + LOGIN_URL);
            
            // Wait for page to load
            wait.until(ExpectedConditions.titleContains("Login"));
            
        } catch (Exception e) {
            System.err.println("Error navigating to login page: " + e.getMessage());
        }
    }
    
    // Perform login action
    public boolean login(String username, String password) {
        try {
            // Wait for login form to be visible
            WebElement loginForm = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.tagName("form")));
            
            // Find username field (common selectors)
            WebElement usernameField = findElement(
                By.id("username"),
                By.name("username"), 
                By.id("email"),
                By.name("email"),
                By.cssSelector("input[type='text']"),
                By.cssSelector("input[type='email']")
            );
            
            // Find password field
            WebElement passwordField = findElement(
                By.id("password"),
                By.name("password"),
                By.cssSelector("input[type='password']")
            );
            
            // Find login button
            WebElement loginButton = findElement(
                By.id("login"),
                By.name("login"),
                By.cssSelector("button[type='submit']"),
                By.cssSelector("input[type='submit']"),
                By.xpath("//button[contains(text(),'Login')]"),
                By.xpath("//button[contains(text(),'Sign In')]")
            );
            
            if (usernameField != null && passwordField != null && loginButton != null) {
                // Clear and enter credentials
                usernameField.clear();
                usernameField.sendKeys(username);
                System.out.println("Username entered successfully");
                
                passwordField.clear();
                passwordField.sendKeys(password);
                System.out.println("Password entered successfully");
                
                // Add small delay before clicking
                Thread.sleep(1000);
                
                // Click login button
                clickElement(loginButton);
                System.out.println("Login button clicked");
                
                // Wait for page to change (either success or error)
                Thread.sleep(3000);
                
                // Check if login was successful
                return isLoginSuccessful();
                
            } else {
                System.err.println("Could not find all required login elements");
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("Error during login: " + e.getMessage());
            return false;
        }
    }
    
    // Helper method to find element using multiple locators
    private WebElement findElement(By... locators) {
        for (By locator : locators) {
            try {
                WebElement element = driver.findElement(locator);
                if (element.isDisplayed() && element.isEnabled()) {
                    System.out.println("Element found using: " + locator);
                    return element;
                }
            } catch (Exception e) {
                // Continue to next locator
            }
        }
        return null;
    }
    
    // Helper method to click element with JavaScript fallback
    private void clickElement(WebElement element) {
        try {
            // Try regular click first
            element.click();
        } catch (Exception e) {
            try {
                // Fallback to JavaScript click
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", element);
                System.out.println("Used JavaScript click as fallback");
            } catch (Exception jsError) {
                System.err.println("Both regular and JavaScript click failed: " + jsError.getMessage());
            }
        }
    }
    
    // Check if login was successful
    private boolean isLoginSuccessful() {
        try {
            // Check for common indicators of successful login
            String currentUrl = driver.getCurrentUrl();
            String pageTitle = driver.getTitle();
            
            // Check if redirected away from login page
            if (!currentUrl.contains("login")) {
                System.out.println("Login appears successful - redirected to: " + currentUrl);
                return true;
            }
            
            // Check for dashboard/admin indicators
            if (currentUrl.contains("dashboard") || currentUrl.contains("admin") || 
                pageTitle.toLowerCase().contains("dashboard") || pageTitle.toLowerCase().contains("admin")) {
                System.out.println("Login successful - detected dashboard/admin page");
                return true;
            }
            
            // Check for error messages
            try {
                WebElement errorMessage = driver.findElement(By.cssSelector(
                    ".error, .alert-danger, .text-danger, [class*='error'], [class*='invalid']"));
                if (errorMessage.isDisplayed()) {
                    System.err.println("Login failed - Error message: " + errorMessage.getText());
                    return false;
                }
            } catch (Exception e) {
                // No error message found, could be good
            }
            
            // If still on login page, likely failed
            System.err.println("Login appears to have failed - still on login page");
            return false;
            
        } catch (Exception e) {
            System.err.println("Error checking login status: " + e.getMessage());
            return false;
        }
    }
    
    // Take screenshot for debugging
    public void takeScreenshot(String fileName) {
        try {
            org.openqa.selenium.TakesScreenshot takesScreenshot = (org.openqa.selenium.TakesScreenshot) driver;
            OutputType<File> outputType = org.openqa.selenium.OutputType.FILE;
            java.io.File screenshot = takesScreenshot.getScreenshotAs(outputType);
            java.nio.file.Files.copy(screenshot.toPath(), 
                java.nio.file.Paths.get(fileName + ".png"), 
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + fileName + ".png");
        } catch (Exception e) {
            System.err.println("Error taking screenshot: " + e.getMessage());
        }
    }
    
    // Close browser and cleanup
    public void cleanup() {
        try {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        } catch (Exception e) {
            System.err.println("Error during cleanup: " + e.getMessage());
        }
    }
    
    // Main method for testing
    public static void main(String[] args) {
        IndigoCabLoginAutomation automation = new IndigoCabLoginAutomation();
        
        try {
            // Navigate to login page
            automation.navigateToLoginPage();
            
            // Take screenshot of login page
            automation.takeScreenshot("login_page");
            
            // Attempt login (replace with actual credentials)
            String username = "saurabhkmr606@gmail.com";
            String password = "saurabh62";
            
            boolean loginSuccess = automation.login(username, password);
            
            if (loginSuccess) {
                System.out.println("✅ Login automation completed successfully!");
                automation.takeScreenshot("after_login");
                
                // Add any post-login actions here
                // e.g., navigate to specific pages, perform actions, etc.
                
            } else {
                System.err.println("❌ Login automation failed");
                automation.takeScreenshot("login_failed");
            }
            
            // Wait a bit to see the result
            Thread.sleep(5000);
            
        } catch (Exception e) {
            System.err.println("Error in main execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always cleanup
            automation.cleanup();
        }
    }
}