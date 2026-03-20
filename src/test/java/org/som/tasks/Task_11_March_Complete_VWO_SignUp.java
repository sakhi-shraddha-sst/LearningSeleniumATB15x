package org.som.tasks;

import com.github.javafaker.Faker;
import org.openqa.selenium.*;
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
        JavascriptExecutor js = (JavascriptExecutor) driver;


        String URL = "https://app.vwo.com/";
        driver.get(URL);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebDriverWait longwait = new WebDriverWait(driver, Duration.ofSeconds(60));

        String parent_Id = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);

        driver.get("https://1sec-mail.com/"); //https://1sec-mail.com/

        By locator = By.id("mainEmail"); //mainEmail

        String get_mail_id = longwait.until(driver1 -> {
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

                WebElement skip = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@data-step='free-trial-thankyou']")));
                js.executeScript("arguments[0].scrollIntoView(true);", skip);
                skip.click();


                //  https://app.vwo.com/#/onboarding/welcome?accountId=1211351
//                https://app.vwo.com/#/dashboard/get-started

                String onboard_welcome = "onboarding/welcome?accountId";
                String onboard_dashboard = "dashboard/get-started";


                if(driver.getCurrentUrl().contains(onboard_welcome)){
                    String headerText = longwait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='main-container']/div/h3"))).getText();
                    Assert.assertTrue(headerText.contains("Welcome"));

                    WebElement continue_setup = wait.until((ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[@id='main-container']/div/div[1]/div[2]/button"))));

                    continue_setup.click();

                    WebElement verify_your_account = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@data-qa='btn-account-upgrade']")
                    ));
//                js.executeScript("arguments[0].scrollIntoView(true);", verify_your_account);
                    verify_your_account.click();
                    WebElement btn_resend_mail = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@data-qa='fusudegibu']")
                    ));
                    btn_resend_mail.click();

                } else if(driver.getCurrentUrl().contains(onboard_dashboard)){

                    WebElement verify_your_account_dash = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//h5[@data-qa='pawoziqeku']")
                    ));
                      js.executeScript("arguments[0].scrollIntoView(true);", verify_your_account_dash);
                    verify_your_account_dash.click();

                    WebElement btn_resend_mail = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@data-qa='wiyogilimo']")
                    ));
                    btn_resend_mail.click();
                }





                WaitHelpers.waitJVM(5);

                String parent_Id_new = driver.getWindowHandle();

                driver.switchTo().newWindow(WindowType.TAB);

                driver.get("https://1sec-mail.com/"); //https://1sec-mail.com/
                WaitHelpers.waitJVM(10);

                String get_mail_id2 = wait.until(driver1 -> {
                    String value = driver1.findElement(locator).getAttribute("value");
                    return (value != null && value.contains("@")) ? value : null;
                });
                System.out.println("Step 2 > Mail ID: " + get_mail_id2);

                //*[contains(text(),'Activate VWO Workspace - Email Verification Pending')]
                String activateEmail = "//*[contains(text(),'Email Verification Pending')]";

                WebElement activateEmail_btn = longwait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath(activateEmail)));

                System.out.println("Visible >> " + activateEmail_btn.isDisplayed());

                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", activateEmail_btn);

                longwait.until(ExpectedConditions.elementToBeClickable(activateEmail_btn));

                activateEmail_btn.click();

                String btn_verify_text = "//*[contains(text(),'Verify Email')]";
                WebElement btn_verify = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath(btn_verify_text)
                ));

                btn_verify.click();

                driver.switchTo().window(parent_Id_new);


                WebElement choose_data_center = wait.until(ExpectedConditions.elementToBeClickable(
                   By.xpath("//div[@data-qa='koxaloyezi']/h5[text()='Verify your account']")
                ));
                choose_data_center.click();

                WebElement btn_save = wait.until(ExpectedConditions.elementToBeClickable(
                   By.xpath("//button[@data-qa='boxasuraza']")
                ));
                btn_save.click();



            }
        }

        driver.quit();







    }
}
