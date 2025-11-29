package intellipaat.Project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.poi.xssf.usermodel.*;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

public class FlipkartTest1 {

    @Test
    public void extractMobileDataToExcel() throws Exception {
    	
    	WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");

        // Close login popup
        try {
            WebElement closeBtn = driver.findElement(By.cssSelector("button._2KpZ6l._2doB4z"));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup already closed.");
        }

        // Search for "Mobile Phone"
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Mobile Phone");
        searchBox.submit();

        Thread.sleep(3000); // Wait for results to load

        // Get product names and prices
        List<WebElement> names = driver.findElements(By.xpath("//body/div[@id='container']/div/div[@class='nt6sNV JxFEK3 _48O0EI']/div[@class='DOjaWF YJG4Cf']/div[@class='DOjaWF gdgoEp']/div[2]/div[1]/div[1]/div[1]/a[1]/div[2]/div[1]/div[1]"));
        List<WebElement> prices = driver.findElements(By.xpath("//body[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[1]/div[2]/div[2]/div[1]/div[1]/div[1]"));

        // Setup Excel file
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Mobile Data");

        // Write headers
        XSSFRow header = sheet.createRow(0);
        header.createCell(0).setCellValue("Product Name");
        header.createCell(1).setCellValue("Price");

        // Write data
        for (int i = 0; i < Math.min(names.size(), prices.size()); i++) {
            XSSFRow row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(names.get(i).getText());
            row.createCell(1).setCellValue(prices.get(i).getText());
        }

       //THIS IS THE PART YOU ASKED ABOUT
        String filePath = "src/test/resources/testresult/mobiles.xlsx";
        File file = new File(filePath);
        file.getParentFile().mkdirs();  // Create folders if not exist

        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        workbook.close();
        fos.close();
        System.out.println("Excel file saved: " + filePath);

        driver.quit();
    }
}

