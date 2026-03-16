package org.som.ex_10_Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.som.WaitHelpers;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Lab_Actions_Makemytrip {
    @Test
    public void test_makemytrip() {
        WebDriver driver = new ChromeDriver();
        String URL = "https://www.makemytrip.com/";
        driver.get(URL);
        driver.manage().window().maximize();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement signUpModal = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[@data-cy='closeModal']")));
        signUpModal.click();

//        WebElement ai_popup = wait.until(ExpectedConditions.visibilityOfElementLocated
//                (By.xpath()))


        WebElement body = driver.findElement(By.tagName("body"));
        body.click();

        WaitHelpers.waitJVM(3);

        WebElement from_city = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@data-cy='fromCity']")));

        Actions actions = new Actions(driver);

        actions.moveToElement(from_city).sendKeys("IXC").build().perform();

        WaitHelpers.waitJVM(2);

        try {
            List<WebElement> from_city_suggestions = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li"));

            for(WebElement suggestion : from_city_suggestions){
                if(suggestion.getText().contains("Chandigarh")){
                    suggestion.click();
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        WebElement to_city = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@data-cy='toCity']")));

        actions.moveToElement(to_city).sendKeys("DEL").build().perform();

        WaitHelpers.waitJVM(2);


        try {
            List<WebElement> to_city_suggestions = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li"));

            for(WebElement suggestion : to_city_suggestions){
                if(suggestion.getText().contains("Del")){
                    suggestion.click();
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        WaitHelpers.waitJVM(4);

       // driver.quit();
    }
}
