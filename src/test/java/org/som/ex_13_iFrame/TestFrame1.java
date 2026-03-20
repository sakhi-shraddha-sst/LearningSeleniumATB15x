package org.som.ex_13_iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestFrame1 {

    @Test
    public void testIFrame(){
        WebDriver driver = new ChromeDriver();
        String URL = "https://codepen.io/AbdullahSajjad/full/LYGVRgK";
        driver.get(URL);
        driver.manage().window().maximize();

        // switching to child
        driver.switchTo().frame("result");

        driver.findElement(By.id("username")).sendKeys("Sakhi");

        // switch to parent frame
//        parentFrame or defaultContent

//        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();

        driver.quit();
    }
}
