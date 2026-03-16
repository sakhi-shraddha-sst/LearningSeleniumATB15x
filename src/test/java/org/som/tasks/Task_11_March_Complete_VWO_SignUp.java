package org.som.tasks;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.som.WaitHelpers;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

public class Task_11_March_Complete_VWO_SignUp {

    @Test
    public static void testCompleteSignUp() throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String URL = "https://app.vwo.com/";
        driver.get(URL);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String parent_Id = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://1sec-mail.com/"); //https://1sec-mail.com/

        By locator = By.id("mainEmail"); //mainEmail

        String get_mail_id = wait.until(driver1 -> {
            String value = driver1.findElement(locator).getAttribute("value");
            return (value != null && value.contains("@")) ? value : null;
        });

        System.out.println("Mail ID: " + get_mail_id);

        driver.close();

        driver.switchTo().window(parent_Id);

        WebElement sign_up_link = driver.findElement(By.xpath("//span[text()='Start a FREE TRIAL']"));
        sign_up_link.click();

        Set<String> window_handle_ids = driver.getWindowHandles();
        for(String window : window_handle_ids){
            if(!window.equalsIgnoreCase(parent_Id)){
                driver.switchTo().window(window);

                WebElement business_email_input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@data-qa='page-su-step1-v1-email']")));

                business_email_input.sendKeys(get_mail_id);

                WebElement chk_agree = driver.findElement(By.xpath("//input[@data-qa='page-free-trial-step1-gdpr-consent-checkbox']"));
                chk_agree.click();

                WebElement btn_create_acc = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-qa='page-su-submit']")));
                btn_create_acc.click();

//                WebElement expected_email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-qa='page-su-step2-v1-email']")));
//                String expected_business_email = expected_email.getText();
//
//                Assert.assertEquals(expected_business_email, get_mail_id);

                WebElement first_name = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@data-qa='page-su-v1-fname']")));
                first_name.sendKeys(new Faker().name().firstName());

                WebElement last_name = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@data-qa='page-su-v1-lname']")));
                last_name.sendKeys(new Faker().name().lastName());

                WebElement phone = driver.findElement(By.xpath("//input[@data-qa='page-su-v1-pnumber']"));
                phone.sendKeys(new Faker().phoneNumber().cellPhone());

                WebElement btn_create_acc2 = driver.findElement(By.xpath("//button[text()='Create Account']"));
                btn_create_acc2.click();

                WaitHelpers.waitJVM(10);

               boolean logo = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//img[@alt='VWO Logo']"))).isDisplayed();
               Assert.assertTrue(logo);
            }
        }

        driver.quit();







    }
}
