package Solutions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DashboardLinksValidator {

	// Method 1: Return all links from the dashboard page
	public List<String> findAllDashboardLinks(WebDriver driver, String homePageUrl) {
		driver.get(homePageUrl);
		List<WebElement> links = driver.findElements(By.tagName("a"));
		Set<String> allLinks = new HashSet<>();
		for (WebElement link : links) {
			String url = link.getAttribute("href");
			if (url != null && !url.isEmpty()) {
				allLinks.add(url);
			}
		}
		return new ArrayList<>(allLinks);
	}

	// Method 2: Return all valid links (same title as homepage)
	public List<String> findAllValidDashboardLinks(WebDriver driver, String homePageUrl) {
		driver.get(homePageUrl);
		String homePageTitle = driver.getTitle();

		List<String> allLinks = findAllDashboardLinks(driver, homePageUrl);
		List<String> validLinks = new ArrayList<>();

		for (String link : allLinks) {
			driver.get(link);
			if (driver.getTitle().equals(homePageTitle)) {
				validLinks.add(link);
			}
		}
		return validLinks;
	}

	// Method 3: Return all invalid links (different title)
	public List<String> findAllInvalidDashboardLinks(WebDriver driver, String homePageUrl) {
		driver.get(homePageUrl);
		String homePageTitle = driver.getTitle();
		List<String> allLinks = findAllDashboardLinks(driver, homePageUrl);
		List<String> invalidLinks = new ArrayList<>();
		for (String link : allLinks) {
			driver.get(link);
			if (!driver.getTitle().equals(homePageTitle)) {
				invalidLinks.add(link);
			}
		}
		return invalidLinks;
	}

	// Main method for quick test
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		DashboardLinksValidator validator = new DashboardLinksValidator();

		String homePageUrl = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/dashboard-links/index.html";

		System.out.println("All Links: " + validator.findAllDashboardLinks(driver, homePageUrl));
		System.out.println("Valid Links: " + validator.findAllValidDashboardLinks(driver, homePageUrl));
		System.out.println("Invalid Links: " + validator.findAllInvalidDashboardLinks(driver, homePageUrl));

		driver.quit();
	}
}