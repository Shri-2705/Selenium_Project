package Solutions;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class EBankingApp {

	public static class LoanDetails {
		String name;
		String surname;
		String email;
		String loanType;
		String loanDuration;
		public LoanDetails(String name, String surname, String email, String loanType, String loanDuration) {
			super();
			this.name = name;
			this.surname = surname;
			this.email = email;
			this.loanType = loanType;
			this.loanDuration = loanDuration;
		}
	}

	public static String applyLoan(WebDriver driver, String loanPageUrl, LoanDetails loanDetails) {
		try {
			// Navigate a the loan application page
			driver.get(loanPageUrl);

			// Fill in the form fields
			driver.findElement(By.id("firstName")).sendKeys(loanDetails.name);
			driver.findElement(By.id("lastName")).sendKeys(loanDetails.surname);
			driver.findElement(By.id("email")).sendKeys(loanDetails.email);

			// Select loan type from dropdown
			WebElement dropDownElement = driver.findElement(By.name("loanType"));
			Select dropDown = new Select(dropDownElement);
			try {
				WebElement element = driver.findElement(By.id("loanType"));
				Select dropdown = new Select(element);
				dropdown.selectByIndex(3);
			} catch (Exception ex) {
				// Ignore if loan type is not found
			}

			// Enter loan duration
			WebElement element = driver.findElement(By.id("loanDuration"));
			Select dropdown = new Select(element);
			dropdown.selectByIndex(3); // Click on the submit button
			driver.findElement(By.tagName("button")).click();

			// After redirect, get the secret code from body
			String secretCode = driver.findElement(By.id("secretCode")).getText().trim();
			return secretCode;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// Test example
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		// Example LoanDetails object
		LoanDetails loanDetail = new LoanDetails("John", "Doe", "john.doe@example.com", "Home Loan", "2 years");

		String url = "file:///C:/Users/bhagyashri.chouhan/Downloads/Selenium-practice-html-code%201/Selenium-practice-html-code%201/LoanDetails-practice/loanPage.html"; // Replace
																																											// with
																																											// //
																																											// URL
		String secretCode = applyLoan(driver, url, loanDetail);
		System.out.println("Secret Code after loan application: " + secretCode);

		driver.quit();
	}

}








