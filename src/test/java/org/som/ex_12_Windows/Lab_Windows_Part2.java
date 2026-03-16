package org.som.ex_12_Windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.som.WaitHelpers;

import java.util.Set;

public class Lab_Windows_Part2 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        String URL = "https://app.vwo.com/";
        driver.get(URL);
        driver.manage().window().maximize();

        String parent_id = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parent_id);

        WebElement sign_Up_link = driver.findElement(By.xpath("//span[text()='Start a FREE TRIAL']"));
        sign_Up_link.click();

        Set<String> window_handle_ids = driver.getWindowHandles();
        System.out.println(window_handle_ids);

        for(String window : window_handle_ids){
            if(!window.equalsIgnoreCase(parent_id)){
                driver.switchTo().window(window);
                if(driver.getTitle().contains("Free Trial")){
                    System.out.println("Correct window");
                }
            }
        }


        WaitHelpers.waitJVM(3);

        driver.quit();





    }
}
