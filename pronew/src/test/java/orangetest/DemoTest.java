package orangetest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

public class DemoTest {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com");

	}

	@Test(priority = 1)
	public void invalidUserName() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("invalidname");

		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		WebElement toastError = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//p[contains(@class, 'oxd-alert-content-text')]")));

		String actualMsg = toastError.getText();
		Assert.assertEquals(actualMsg, "Invalid credentials");

	}

	@Test(priority = 2)
	public void invalidPass() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("invalidpassword");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		WebElement toastError = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//p[contains(@class, 'oxd-alert-content-text')]")));

		String actualMsg = toastError.getText();
		Assert.assertEquals(actualMsg, "Invalid credentials");

	}

	@Test(priority = 3)
	public void validCred() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		String currentUrl = driver.getCurrentUrl();
		Assert.assertNotEquals(currentUrl, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		WebElement dashboardHeader = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//h6[contains(@class, 'oxd-topbar-header-breadcrumb-module')]")));
		Assert.assertTrue(dashboardHeader.isDisplayed());

		System.out.println("Successful Login");

	}

	@Test(priority = 4)
	public void addUserNavigation() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		WebElement adminButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Admin']")));
		adminButton.click();

		WebElement addButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Add']")));
		addButton.click();

		System.out.println("Successfully navigated to Add user page");

	}

	@Test(priority = 5)
	public void userSuccess() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		// admin

		WebElement adminButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Admin']")));
		adminButton.click();

		WebElement addButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Add']")));
		addButton.click();

		WebElement userRole = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//label[text() = 'User Role']/../following-sibling::div//div[contains(@class, 'oxd-select-text--active')]")));
		userRole.click();
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role = 'option']/span[text()='ESS']")))
				.click();

		WebElement employeeName = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder = 'Type for hints...']")));
		employeeName.sendKeys("Mark");

		Thread.sleep(5000);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role = 'listbox']"))).click();

		WebElement status = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//label[text()= 'Status']/../following-sibling::div//div[contains(@class, 'oxd-select-text--active')]")));
		status.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role= 'option']"))).click();

		WebElement userNamee = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text()= 'Username']/../following-sibling::div//input")));
		userNamee.sendKeys("Peter123");

		WebElement userPass = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text()='Password']/../following-sibling::div//input")));
		userPass.sendKeys("Peter@123");

		WebElement confirmPass = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[text()='Confirm Password']/../following-sibling::div//input")));
		confirmPass.sendKeys("Peter@123");

		driver.findElement(By.xpath("//button[normalize-space() = 'Save']")).click();

		System.out.println("User created successfully");

	}

	@Test(priority = 6)

	public void userVerify() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		// admin

		WebElement adminButton = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Admin']")));
		adminButton.click();

		WebElement user = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text() = 'Username']/../following-sibling::div//input")));
 
		user.sendKeys("Peter123");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Search']")).click();
		
		WebElement userFind = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table-card']//div[@role='cell'][2]")));
		
		String actualUser = userFind.getText();
		
		Assert.assertEquals(actualUser, "Peter123", "User not found in the list");
		
		System.out.println("Verified that the user 'Peter123' is found on the list");
		
	}

	@Test(priority = 7)
	public void editUser() throws InterruptedException{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		WebElement adminTag = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Admin']")));
		adminTag.click();
		
		WebElement user = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text() = 'Username']/../following-sibling::div//input")));
 
		user.sendKeys("Peter123");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Search']")).click();
		
		Thread.sleep(10000);
		
		WebElement editBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class, 'bi-pencil-fill')]")));
		editBtn.click();
		
		WebElement userRole = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//label[text() = 'User Role']/../following-sibling::div//div[contains(@class, 'oxd-select-text--active')]")));
		userRole.click();
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role = 'option']/span[text()='Admin']")))
				.click();
		
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Save']")).click();
		
		Thread.sleep(5000);
		
		user = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text() = 'Username']/../following-sibling::div//input")));
		user.sendKeys("Peter123");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Search']")).click();
		
		WebElement roleCell = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'oxd-table-row')]//div[@role = 'cell'][3]")));
		
		String actualRole = roleCell.getText();
		
		Assert.assertEquals(actualRole, "Admin", "Role updation failed!");
		
		System.out.println("Role for 'Peter123' updated to Admin successfully");
	}
	
	
	@Test(priority = 8)
	public void logoutUser() throws InterruptedException{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		WebElement dropDown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class, 'oxd-userdropdown-tab')]")));
		dropDown.click();
		
		WebElement logOut = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text() = 'Logout']")));
		logOut.click();
		
		Thread.sleep(5000);
		
		String currentUrl = driver.getCurrentUrl();
		Assert.assertEquals(currentUrl, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login", "User is not Logged out");
		
		System.out.println("Successfully Logged Out");
		
	}
	
	
	@Test(priority = 9)
	public void resetPass() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		WebElement forgetPass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class, 'orangehrm-login-forgot-header')]")));
		forgetPass.click();
		
		WebElement resetHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text() = 'Reset Password']")));
		
		Assert.assertTrue(resetHeader.isDisplayed(), "Not navigated to Reset Password page!");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Reset Password']")).click();
		
		WebElement resetSuccessful = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text() = 'Reset Password link sent successfully']")));
		
		Assert.assertTrue(resetSuccessful.isDisplayed(), "Reset Password message is not displayed");
	}
	
	@Test(priority = 10)
	public void deleteUser()throws InterruptedException{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		userName.sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		WebElement adminTag = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'Admin']")));
		adminTag.click();
		
		WebElement user = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text() = 'Username']/../following-sibling::div//input")));
 
		user.sendKeys("Peter123");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Search']")).click();
		
		Thread.sleep(10000);
		
		WebElement delete = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class, 'bi-trash')]")));
		delete.click();
		
		WebElement confDel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space() = 'Yes, Delete']")));
		confDel.click();
		
		user = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text() = 'Username']/../following-sibling::div//input")));
        user.clear();
		user.sendKeys("Peter123");
		
		driver.findElement(By.xpath("//button[normalize-space() = 'Search']")).click();
		
		Thread.sleep(5000);
		
		WebElement popUp = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text() = 'No Records Found']")));
		
		String noRecord = popUp.getText();
		
		Assert.assertEquals(noRecord, "No Records Found", "User deletion failed!");
		
		System.out.println("Successfully deleted User details");
		
	}
	
	
	@AfterMethod
	public void exit() {

		driver.quit();
	}

}
