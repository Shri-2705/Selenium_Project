package Solutions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HealthCare {
	// ✅ Required method as per question
//	public static List<String> findAmountMismatchedPatients(WebDriver driver, String patientPageUrl) {
//		// List to store names of patients whose total doesn't match
//		List<String> mismatchedPatients = new ArrayList<>();
//		// Step 1️⃣: Open the patients page
//		driver.get(patientPageUrl);
//		// Step 2️⃣: Find all patient rows in the main table
//		List<WebElement> patientRows = driver.findElements(By.xpath("//table/tbody/tr"));
//		// Step 3️⃣: Loop through each patient
//		for (int i = 1; i <= patientRows.size(); i++) {
//			// Re-locate row (freshly each time) to avoid stale element issue
//			WebElement row = driver.findElement(By.xpath("//table/tbody/tr[" + i + "]"));
//			// Get patient name (2nd <td>)
//			String patientName = row.findElement(By.xpath("./td[2]")).getText();
//			// Get total paid amount (4th <td>)
//			String paidText = row.findElement(By.xpath("./td[4]")).getText();
//			int totalPaidDisplayed = Integer.parseInt(paidText);
//			// Click on total paid amount link (<a> tag inside 4th cell)
//			row.findElement(By.xpath("./td[4]/a")).click();
//			// Now we are on the claims page of that patient
//			List<WebElement> claimRows = driver.findElements(By.xpath("//table/tbody/tr"));
//			int claimSum = 0;
//			// Step 4️⃣: Sum up all claim amounts from claims table
//			for (WebElement claim : claimRows) {
//				String claimAmountText = claim.findElement(By.xpath("./td[3]")).getText();
//				claimSum += Integer.parseInt(claimAmountText);
//			}
//			// Step 5️⃣: Compare claim sum with displayed total paid
//			if (claimSum != totalPaidDisplayed) {
//				mismatchedPatients.add(patientName);
//			}
//			// Step 6️⃣: Go back to patients page
//			driver.navigate().back();
//		}
//		// Step 7️⃣: Return list of mismatched patient names
//		return mismatchedPatients;
//	}

	public static List<String> findAmountMismatchedPatients(WebDriver driver, String patientPageUrl) {
		List<String> mismatchpatients = new ArrayList<>();
		driver.get(patientPageUrl);
		List<WebElement> row = driver.findElements(By.tagName("tr"));
		for (int i = 1; i < row.size(); i++) {
			List<WebElement> rows = driver.findElements(By.tagName("tr"));
			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
			// System.out.println(cell.get(3).getText());
			int Curr = Integer.parseInt(cell.get(3).getText());
			String pname = cell.get(1).getText();
			cell.get(3).findElement(By.tagName("a")).click();
			List<WebElement> claimRows = driver.findElements(By.xpath("//table/tbody/tr"));
			int claimsum = 0;
			for (WebElement claim : claimRows) {
				String claimamounttext = claim.findElement(By.xpath("./td[3]")).getText();
				claimsum += Integer.parseInt(claimamounttext);
			}
			if (claimsum != Curr) {
				mismatchpatients.add(pname);
			}
			driver.navigate().back();

		}
		return mismatchpatients;
	}

	// ✅ Main method — just for running locally (not part of test)
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); // Enable JavaScript
		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Healthcare/patientsPage.html";
		List<String> mismatchedPatients = findAmountMismatchedPatients(driver, url);
		if (mismatchedPatients.isEmpty()) {
			System.out.println("✅ All patients' total paid amounts match the sum of their claims.");
		} else {
			System.out.println("⚠️ Patients with mismatched total paid amounts:");
			for (String name : mismatchedPatients) {
				System.out.println("- " + name);
			}
		}
		driver.quit(); // Close the driver
	}
}

//	public static List<String> findAmount(WebDriver driver, String url) throws InterruptedException {
//		List<String> ans = new ArrayList<>();
//		driver.get(url);
//
//		List<WebElement> row = driver.findElements(By.tagName("tr"));
//		for (int i = 1; i < row.size(); i++) {
//			List<WebElement> rows = driver.findElements(By.tagName("tr"));
//			List<WebElement> cell = rows.get(i).findElements(By.tagName("td"));
//			// System.out.println(cell.get(3).getText());
//			int Curr = Integer.parseInt(cell.get(3).getText());
//			String pname=cell.get(1).getText();
//			cell.get(3).findElement(By.tagName("a")).click();
//
//			WebElement spanElement = driver.findElement(By.id("sum"));
//			int claimp = Integer.parseInt(spanElement.getText());
//
//			if (claimp != Curr) {
//				ans.add(pname);
//			}
//			driver.findElement(By.tagName("a")).click();
//
//		}
//		return ans;
//	}
//
//	public static void main(String Args[]) throws InterruptedException {
//		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/Healthcare/patientsPage.html";
//		WebDriver driver = new ChromeDriver();
//		List<String> ans = findAmount(driver, url);
//		System.out.println(ans);
//
//	}
//}