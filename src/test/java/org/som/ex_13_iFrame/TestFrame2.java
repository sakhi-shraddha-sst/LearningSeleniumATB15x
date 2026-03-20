package org.som.ex_13_iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestFrame2 {
    @Test
    public void testIFrame2(){
        WebDriver driver = new ChromeDriver();
        String URL = "https://codepen.io/AbdullahSajjad/full/LYGVRgK";
        driver.get(URL);
        driver.manage().window().maximize();
        // switching to child
        new IFrameUtils(driver).switchToFrame("result");

        driver.findElement(By.id("username")).sendKeys("Sakhi");

        //        driver.switchTo().parentFrame();
       new IFrameUtils(driver).switchToDefault();

        driver.quit();


    }
}
