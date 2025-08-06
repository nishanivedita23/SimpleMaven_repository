package assignment;


import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Assignment1 {
	@Test 
	public void demoWebShopReport() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("disha@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("disha@123");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		String screenshot = ts.getScreenshotAs(OutputType.BASE64);
		
		String timestamp = LocalDateTime.now().toString().replace(":", "-");
		
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTML_reports/ExtentReport1"+timestamp+".html");
		ExtentReports ereport=new ExtentReports();
		ereport.attachReporter(spark);
		ExtentTest test = ereport.createTest("demoWebShopReport");
		test.log(Status.INFO, "Adding screenshot");
		test.addScreenCaptureFromBase64String(screenshot);
		ereport.flush();
		
		
	}

}
