package Solutions;

import org.apache.tools.ant.taskdefs.condition.Equals;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class VulnerabilitiesScraper {

	// Method 1: Scrape all CVE IDs for given WordPress version
//	public static List<String> scrapeVulnerabilitiesOf(WebDriver driver, String vulnPageUrl, String wpVersion) {
//		driver.get(vulnPageUrl);
//		List<String> cveid = new ArrayList<>();
//		List<WebElement> row = driver.findElements(By.tagName("tr"));
//		for (int i = 1; i < row.size(); i++) {
//			List<WebElement> cell = row.get(i).findElements(By.tagName("td"));
//			String version = cell.get(4).getText();
//			if (version.equals(wpVersion)) {
//				cveid.add(cell.get(0).getText());
//			}
//		}
//		return cveid;
//	}
//
//	// Method 2: Find CVE ID with highest score for given WordPress version
//	public static String topVulnerabilityOf(WebDriver driver, String vulnPageUrl, String wpVersion) {
//		String cveid = " ";
//		driver.get(vulnPageUrl);
//
//		List<WebElement> row = driver.findElements(By.tagName("tr"));
//		double highest_score = 0.0;
//		for (int i = 1; i < row.size(); i++) {
//			List<WebElement> cell = row.get(i).findElements(By.tagName("td"));
//			String version = cell.get(4).getText();
//			if (version.equals(wpVersion)) {
//				String s = cell.get(3).getText();
//				double score = Double.parseDouble(s);
//				if (score > highest_score) {
//					highest_score = score;
//					cveid = cell.get(0).getText().trim();
//				}
//			}
//		}
//		return cveid;
//	}

	public static List<String> scrapeVulnerabilitiesOf(WebDriver driver, String vulnPageUrl, String wpVersion) {
		driver.get(vulnPageUrl);
		List<String> cveid = new ArrayList<>();
		List<WebElement> rows = driver.findElements(By.tagName("tr"));
		for (int i = 1; i < rows.size(); i++) {
			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
			String version = cell.get(4).getText();
			if (version.equals(wpVersion)) {
				cveid.add(cell.get(0).getText());
			}
		}
		return cveid;
	}

	public static String topVulnerabilityOf(WebDriver driver, String vulnPageUrl, String wpVersion) {
		String cveid = " ";
		driver.get(vulnPageUrl);
		List<WebElement> rows = driver.findElements(By.tagName("tr"));
		double highest_score = 0.0;
		for (int i = 1; i < rows.size(); i++) {
			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
			String version = cell.get(4).getText();
			if (version.equals(wpVersion)) {
				String s = cell.get(3).getText();
				double score = Double.parseDouble(s);
				if (score > highest_score) {
					highest_score = score;
					cveid = cell.get(0).getText();

				}
			}
		}
		return cveid;
	}


	// Main method for testing
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); // Headless browser
		String vulnPageUrl = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Vuln-practice/vuln-page.html";

		System.out.println(scrapeVulnerabilitiesOf(driver, vulnPageUrl, "4.5"));
		System.out.println(topVulnerabilityOf(driver, vulnPageUrl, "4.3"));

		driver.quit();
	}
}