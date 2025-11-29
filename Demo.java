package intellipaat.Project2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {

	@Test
	public void loginUsingMobileAndOtp() throws InterruptedException {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com/account/login?ret=/");

		Thread.sleep(3000); // Wait for popup to appear

		// Step 1: Enter Mobile Number
		
		WebElement mobileField = driver.findElement(By.xpath("//input[@class='r4vIwl BV+Dqf']"));
		mobileField.sendKeys("9464108205");   //Enter your mobile number here

		// Step 2: Click "Request OTP" button
		
		WebElement requestOtpButton = driver.findElement(By.xpath("//button[normalize-space()='Request OTP']"));
		requestOtpButton.click();

		System.out.println("OTP Requested. Please manually enter the OTP in the popup.");

		// Step 3: Wait for some time to manually enter OTP
		
		Thread.sleep(15000); // Wait for 15 seconds for manual OTP entry

		// Step 4: After entering OTP, click "Verify" button
		
		WebElement verifyOtpButton = driver.findElement(By.xpath("//button[@type='submit']"));
		verifyOtpButton.click();

		System.out.println("Login process attempted. Verify manually if logged in successfully.");

		Thread.sleep(5000); // Wait to see if login successful


		// Step 5: Validate login
		try {
			WebElement profileIcon = driver.findElement(By.xpath("//span[normalize-space()='Sohan']"));
			String profileName = profileIcon.getText();

			if (profileName != null && !profileName.isEmpty()) {
				System.out.println("Login Successful! Logged in as: " + profileName);
			} else {
				System.out.println("Login Failed! No profile name found.");
			}
		} catch (Exception e) {
			System.out.println("Login Failed! Exception occurred: " + e.getMessage());
		}


        // Search for iPhone 13
		
        WebElement searchBox1 = driver.findElement(By.name("q"));
        searchBox1.sendKeys("iPhone 13");
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
        searchButton.click();
        Thread.sleep(5000);

        

        // Click on iPhone 13 128GB
        
        WebElement iphone128 = driver.findElement(By.xpath("//div[contains(text(),'iPhone 13') and (contains(text(),'128 GB') or contains(text(),'128GB'))]"));
        iphone128.click();
        Thread.sleep(5000);

        // Switch to new window
        
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
        Thread.sleep(3000);
        
        

        // Add to Cart      //button[@class='QqFHMw vslbG+ In9uk2 JTo6b7']      //button[@class='QqFHMw vslbG+ In9uk2']
        
        WebElement addToCartBtn = driver.findElement(By.xpath(
        	    "//button[@class='QqFHMw vslbG+ In9uk2 JTo6b7'] | //button[@class='QqFHMw vslbG+ In9uk2']"
        	));
        	addToCartBtn.click();

        System.out.println("iPhone 13 128GB added to cart!");
        Thread.sleep(5000);
        
        //Navigate to Back
        driver.navigate().back();

        // Open Cart
        
        WebElement cartButton = driver.findElement(By.xpath("//span[normalize-space()='Cart']"));
        cartButton.click();
        Thread.sleep(5000);

        // Validate if Product is in Cart
        
        try {
            WebElement cartProduct = driver.findElement(By.xpath("//a[contains(text(),'iPhone 13') and contains(text(),'128')]"));
            if (cartProduct.isDisplayed()) {
                System.out.println("Validation Successful: iPhone 13 is present in Cart!");
            } else {
                System.out.println("Validation Failed: iPhone 13 not found in Cart!");
            }
        } catch (Exception e) {
            System.out.println("Product not found in cart. Exception: " + e.getMessage());
        }

        
        
        //After adding to Cart and validating
        
        Thread.sleep(3000);

        //Click on "Place Order" button
        
        WebElement placeOrderButton = driver.findElement(By.xpath("//button[contains(text(),'Place Order')]"));
        placeOrderButton.click();
        System.out.println("Clicked on Place Order.");
        Thread.sleep(4000);

        //Enter New Shipping Address
        // NOTE: Flipkart may already show "Add New Address" form automatically.
        // Otherwise you might need to click "Add New Address" button separately.
        
        //Click on Change Button
        
        List<WebElement> changeButtons = driver.findElements(By.xpath("//div[text()='Change']"));
        changeButtons.get(1).click(); // index 1 = 2nd "Change" (Delivery Address)
        
        //Click on Edit Button
        WebElement EditBtn = driver.findElement(By.xpath("//button[@class='_0eTOkm']"));
        EditBtn.click();


        //Fill the address form
        
        // Assume you already navigated to the Edit Address form
        
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Name field
        
        WebElement nameField = driver.findElement(By.xpath("//input[@name='name']"));
        js.executeScript("arguments[0].value='';", nameField);
        nameField.sendKeys("Sohan Dinakar");

        // Mobile field
        
        WebElement phoneField = driver.findElement(By.xpath("//input[@name='phone']"));
        js.executeScript("arguments[0].value='';", phoneField);
        phoneField.sendKeys("9464108205");

        // Pincode field
        
        WebElement pincodeField = driver.findElement(By.xpath("//input[@name='pincode']"));
        js.executeScript("arguments[0].value='';", pincodeField);
        pincodeField.sendKeys("591201");

        // Locality Area
        
        WebElement LocalityField = driver.findElement(By.xpath("//input[@name='addressLine2']"));
        js.executeScript("arguments[0].value='';", LocalityField);
        LocalityField.sendKeys("143/3");
        
        //Choose 'Home' as address type
        
        WebElement homeRadio = driver.findElement(By.xpath("//span[text()='Home (All day delivery)']"));
        homeRadio.click();

        //Click Save and Deliver Here
        
        WebElement saveBtn = driver.findElement(By.xpath("//button[text()='Save and Deliver Here']"));
        saveBtn.click();

        // Wait 
        
        Thread.sleep(3000);  

        // Validation: Check for Order Summary section heading
        
        try {
            WebElement orderSummary = driver.findElement(By.xpath("//span[text()='Order Summary']"));
            if (orderSummary.isDisplayed()) {
                System.out.println("Order Summary page displayed. Address saved and delivered successfully.");
            } else {
                System.out.println("Order Summary page NOT displayed.");
            }
        } catch (Exception e) {
            System.out.println("Failed to locate Order Summary section: " + e.getMessage());
        }

        
        
		driver.quit();
	}
}
