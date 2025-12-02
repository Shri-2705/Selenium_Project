package Solutions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

class WebAuthenticatorEx {

	public static String authenticateAndGetText(WebDriver driver, String securePageUrl) {

		// Navigate to the secure page URL
		driver.get(securePageUrl);

		// Locate Username field and enter "admin"
		driver.findElement(By.name("username")).sendKeys("admin");

		// Locate Password field and enter "admin"
		driver.findElement(By.name("password")).sendKeys("admin");

		// Click on the Login button
		WebElement loginButton = driver.findElement(By.tagName("button"));
		loginButton.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body")));

		String text = driver.findElement(By.xpath("//body")).getText();
		// After login, return the body text of the page
		return text;
	}
}

public class WebAuthenticator {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Login/login.html"; // Replace
		String bodyText = WebAuthenticatorEx.authenticateAndGetText(driver, url);
		System.out.println("Text after authentication:\n" + bodyText);
		driver.quit();
	}
}







//public static String authenticateAndGetText(WebDriver driver, String securePageUrl) { 
//
//    try { 
//
//        // Navigate to the secure page URL 
//
//        driver.get(securePageUrl); 
//
//
//
//        // Locate Username field and enter "admin" 
//
//        WebElement usernameField = driver.findElement(By.name("username")); 
//
//        usernameField.sendKeys("admin"); 
//
//
//
//        // Locate Password field and enter "admin" 
//
//        WebElement passwordField = driver.findElement(By.name("password")); 
//
//        passwordField.sendKeys("admin"); 
//
//
//
//        // Click on the Login button 
//
//        WebElement loginButton = driver.findElement(By.tagName("button")); 
//
//        loginButton.click(); 
//
//
//
//        // After login, return the body text of the page 
//
//        return driver.findElement(By.tagName("body")).getText(); 
//
//
//
//    } catch (Exception e) { 
//
//        e.printStackTrace(); 
//
//        return null; 
//
//    } 
//
//} 
//
//
//
//// Test example 
//
//public static void main(String[] args) { 
//
//    WebDriver driver = new org.openqa.selenium.htmlunit.HtmlUnitDriver(); 
//
//
//
//    String url = "http://localhost:8080/admin"; // Replace with actual secure page URL 
//
//    String bodyText = authenticateAndGetText(driver, url); 
//
//    System.out.println("Text after authentication: \n" + bodyText); 
//
//
//
//    driver.quit(); 
//
//} 
//
//} 