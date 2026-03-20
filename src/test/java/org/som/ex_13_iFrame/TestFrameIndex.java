package org.som.ex_13_iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class TestFrameIndex {
    @Test
    public void testFrameWithIndex(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        String URL = "https://vinothqaacademy.com/iframe/";
        driver.get(URL);

        List<WebElement> allFrames = driver.findElements(By.tagName("iframe"));
        System.out.println("Total no. of Frames : " + allFrames.size());

        // Loop through each frame
        for(int i = 1; i < allFrames.size(); i++){
            driver.switchTo().frame(i);
            System.out.println("Inside Frame " + i);

            // Do your actions here
            System.out.println("Page Source" + driver.getPageSource());
            System.out.println("=".repeat(160));
            System.out.println("=".repeat(160));

            // go back to main page before next iteration
            driver.switchTo().defaultContent();

        }


        driver.quit();

    }
}
