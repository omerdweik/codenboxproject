
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

import java.awt.Desktop.Action;
import java.awt.print.Book;
import java.security.PublicKey;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MyTestCase {

	String WebSite = "https://codenboxautomationlab.com/practice/";

	WebDriver driver = new ChromeDriver();

	Random rand = new Random();

	SoftAssert myAssert = new SoftAssert();

	@BeforeTest
	public void mysetup() {
		driver.get(WebSite);
		driver.manage().window().maximize();

	}

	@Test//(invocationCount = 10, enabled = false)

	public void RedioButtonTest() throws InterruptedException {

		// WebElement TheDivOFTheRadioButton =
		// driver.findElement(By.id("radio-btn-example"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement TheDivOfTheRadioButton = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.id("radio-btn-example")));

		// List<WebElement> MyRedioButtonList =
		// TheDivOFTheRadioButton.findElements(By.tagName("input"));
		List<WebElement> MyRedioButtonList = TheDivOfTheRadioButton.findElements(By.tagName("input"));

		int TotalInput = MyRedioButtonList.size();

		int myRandomITem = rand.nextInt(TotalInput);

		MyRedioButtonList.get(myRandomITem).click();

		Thread.sleep(1000);
	}

	@Test//(enabled = false)
	public void DynamicDropDownList() throws InterruptedException {

		String[] Countries = { "JO", "CA", "SA", "EG", "US", "AE", "QA", "KW", "BH", "OM", "LB", "TR", "GB", "FR",
				"DE" };

		int TotalCountries = Countries.length;

		int RandomCountry = rand.nextInt(TotalCountries);

		String theSelectedCountry = Countries[RandomCountry];

		System.out.println(theSelectedCountry);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement InputOfAutoComplete = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("autocomplete")));

		InputOfAutoComplete.sendKeys(theSelectedCountry);

		Thread.sleep(1000);

		InputOfAutoComplete.sendKeys(Keys.ARROW_DOWN);
		InputOfAutoComplete.sendKeys(Keys.ENTER);
		/*
		 * @Test public void DynamicDropDownList() throws InterruptedException {
		 * 
		 * String[] Countries = { "JO", "CA", "SA", "EG", "US", "AE", "QA", "KW", "BH",
		 * "OM", "LB", "TR", "GB", "FR", "DE" };
		 * 
		 * int TotalCountries = Countries.length;
		 * 
		 * int RandomCountry = rand.nextInt(TotalCountries); String theSelectedCountry =
		 * Countries[RandomCountry];
		 * 
		 * System.out.println(theSelectedCountry);
		 * 
		 * WebElement InputOfAutoComplete = driver.findElement(By.id("autocomplete"));
		 * 
		 * InputOfAutoComplete.sendKeys("GB");
		 * 
		 * Thread.sleep(1000);
		 * 
		 * InputOfAutoComplete.sendKeys(Keys.ARROW_DOWN);
		 * InputOfAutoComplete.sendKeys(Keys.ENTER);
		 */

	}

	@Test//(enabled = false)
	void SelectTagStaticDropDownList() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement MySelectTag = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("dropdown-class-example")));

		Select MySelector = new Select(MySelectTag);

		// method by visible text
		MySelector.selectByVisibleText("API");

		// method by value
		// MySelector.selectByValue("option3");

		// method by index
//		MySelector.selectByIndex(1);

//		for(int i =0; i<10 ;i++) {
//			int myrandomindex = rand.nextInt(1,4);
//			System.out.println(myrandomindex);
//			MySelector.selectByIndex(myrandomindex);
//		}

	}

//	@Test 
//	public void checkBox () {
//		
//    WebElement checkBoxesDiv = driver.findElement(By.id("checkbox-example"));
//
//  List<WebElement> AllCheckBoxes =  (List<WebElement>) checkBoxesDiv.findElement(By.tagName("input"));
//	
//  for(int i =0; i < AllCheckBoxes.size();i++) {
//	  
//	  if(i==2) {
//		  break;
//	  }
//	  
//  AllCheckBoxes.get(i).click();
//  
//	}
//  
//	}

	@Test//(enabled = false)
	public void checkBox() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement checkBoxesDiv = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkbox-example")));

		List<WebElement> allCheckBoxes = checkBoxesDiv.findElements(By.tagName("input"));

		for (int i = 0; i < allCheckBoxes.size(); i++) {

			if (i == 2) {
				break;
			}
			if (i == 0) {
				continue;
			}

			allCheckBoxes.get(i).click();
		}
	}

	@Test//(enabled = false)
	public void openwindow() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement openwindowButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("openwindow")));
		openwindowButton.click();

		Set<String> handles = driver.getWindowHandles();

		List<String> allTabs = new ArrayList<String>(handles);

		driver.switchTo().window(allTabs.get(1));
		System.out.println(driver.getTitle());

		driver.findElement(By.linkText("CONTACT")).click();

	}

	@Test//(enabled = false)
	public void opentab() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement openwindowButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("opentab")));
		openwindowButton.click();

		Set<String> handles = driver.getWindowHandles();

		List<String> allTabs = new ArrayList<String>(handles);

		driver.switchTo().window(allTabs.get(1));
		System.out.println(driver.getTitle());

	}

	@Test //(enabled = false)
	public void AlertAndConfirm() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement theNmaeInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
		String thename = "dweik";

		theNmaeInput.sendKeys(thename);

		// theNmaeInput.sendKeys("dweik");

		WebElement AlerButton = driver.findElement(By.id("alertbtn"));
		AlerButton.click();

		Thread.sleep(2000);
		String themassage = driver.switchTo().alert().getText();

		boolean ActualValue = themassage.contains(thename);
		boolean ExpectedValue = false;

		myAssert.assertEquals(ActualValue, ExpectedValue, "the is to test that the name in the massage ");

		System.out.println(themassage);

		driver.switchTo().alert().dismiss();
		myAssert.assertAll();

	}

	@Test//(enabled = false)
	public void thetabl() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement thetable = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("product")));

		List<WebElement> AllTableHead = driver.findElements(By.tagName("tr"));

		for (int i = 0; i < AllTableHead.size(); i++) {
			System.out.println(AllTableHead.get(i).getText());

		}
	}

	@Test//(enabled = false)
	public void HideAndShow() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,1500)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement HideButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hide-textbox")));
		WebElement TheTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("displayed-text")));
		WebElement showButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("show-textbox")));

		HideButton.click();
		boolean ExpectedValue = true;
		boolean ActualValue = TheTextBox.isDisplayed();

		assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not displayed ");

		Thread.sleep(3000);
		showButton.click();

		boolean ExpectedValue2 = true;
		boolean ActualValue2 = TheTextBox.isDisplayed();

		assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is not displayed ");

	}

	@Test//(enabled = false)
	public void EnableAndDisable() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,1500)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement DisableButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("disabled-button")));
		WebElement TheTextBox = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("enabled-example-input")));
		WebElement EnableButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("enabled-button")));

		DisableButton.click();

		boolean ExpectedValue = false;
		boolean ActualValue = TheTextBox.isEnabled();

		assertEquals(ActualValue, ExpectedValue, "this is to check that the box is not isEnabled ");

		Thread.sleep(3000);
		EnableButton.click();

		boolean ExpectedValue2 = true;
		boolean ActualValue2 = TheTextBox.isEnabled();

		assertEquals(ActualValue2, ExpectedValue2, "this is to check that the box is not isEnabled ");

	}

	@Test//(enabled = false)
	public void MouseHover() {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,1700)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement mousebutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mousehover")));

		Actions action = new Actions(driver);
		action.moveToElement(mousebutton).build().perform();

		WebElement Top = driver.findElement(By.linkText("Top"));
		Top.click();
	}

	@Test //(enabled = false)
	public void Calendar() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,19000)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement Calendar = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Booking Calendar")));
		Calendar.click();
		Thread.sleep(100);

		// open tap
		Set<String> handles = driver.getWindowHandles();

		List<String> allTabs = new ArrayList<String>(handles);

		driver.switchTo().window(allTabs.get(1));

		String[] firstname = { "omar", "dweik", "weal", "ali" };
		String[] lastname = { "dweikss", "dr3", "loai" };
		String[] email = { "omardweik@gmail.com" };
		String[] phone = { "0799709885" };
		String[] detils = { "good " };

		int randomIndexForTheFirstname = rand.nextInt(firstname.length);
		int randomIndexForTheLasttname = rand.nextInt(lastname.length);
		int randomIndexForTheemail = rand.nextInt(email.length);
		int randomIndexForThephone = rand.nextInt(phone.length);
		int randomIndexForThedetils = rand.nextInt(detils.length);

		String RandomFirstNmae = firstname[randomIndexForTheFirstname];
		String RandomLastNmae = lastname[randomIndexForTheLasttname];
		String Randomemail = email[randomIndexForTheemail];
		String Randomphone = phone[randomIndexForThephone];
		String RandomDetils = detils[randomIndexForThedetils];

		WebElement firstnameinput = driver.findElement(By.id("name1"));
		WebElement lasttnameinput = driver.findElement(By.id("secondname1"));
		WebElement emailinput = driver.findElement(By.id("email1"));
		WebElement phoneinput = driver.findElement(By.id("phone1"));
		WebElement detilsinput = driver.findElement(By.id("details1"));

		firstnameinput.sendKeys(RandomFirstNmae);
		lasttnameinput.sendKeys(RandomLastNmae);
		emailinput.sendKeys(Randomemail);
		phoneinput.sendKeys(Randomphone);
		detilsinput.sendKeys(RandomDetils);
		/*
		 * int RandomNumForTheEmail1 = rand.nextInt(123); int RandomNumForTheEmail2 =
		 * rand.nextInt(456); int RandomNumForTheEmail3 = rand.nextInt(789);
		 * 
		 * System.out.println(RandomNumForTheEmail1);
		 * System.out.println(RandomNumForTheEmail2);
		 * System.out.println(RandomNumForTheEmail3);
		 * 
		 * String Email = RandomFirstNmae + randomIndexForTheLasttname +
		 * RandomNumForTheEmail1 + RandomNumForTheEmail2 + RandomNumForTheEmail3;
		 * 
		 * WebElement EmailInput = driver.findElement(By.id("email1"));
		 * EmailInput.sendKeys(Email);
		 */

		WebElement BookAppointment = driver.findElement
				(By.xpath("//*[@id=\"calendar_booking1\"]/div/div[2]/table/tbody/tr[5]/td[1]/div"));
		BookAppointment.click();

		Thread.sleep(1000);

		WebElement sendbutton = driver.findElement(By.xpath("//button[contains(text(),'Send')]"));

		sendbutton.click();

	}

	@Test//(enabled = false)
	public void Iframe() throws InterruptedException  {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,23000)");
		
	//	driver.switchTo().frame("iframe-name");
		
		WebElement iframe1 = driver.findElement(By.id("courses-iframe"));
		driver.switchTo().frame(iframe1);

		WebElement Burgger =  driver.findElement(By.cssSelector(".ct-mobile-meta-item.btn-nav-mobile.open-menu"));
		
		Actions actions = new Actions(driver);
		
		actions.moveToElement(Burgger).build().perform();
		
		driver.findElement(By.partialLinkText("Contact Us")).click();

		
//         WebElement iframe1 = driver.findElement(By.id("courses-iframe"));
//         iframe1.click();
		
	}
	
	
}
