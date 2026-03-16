package org.som.ex_12_Windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.som.WaitHelpers;

import java.util.Set;

import static java.awt.SystemColor.window;

public class Lab_Windows_Part1 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        String URL = "https://the-internet.herokuapp.com/windows";
        driver.get(URL);
        driver.manage().window().maximize();

        String parent_id = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parent_id);
        //41AAC9AEC02F1EAB285FA4B50B92D7ED

        WebElement link_parent = driver.findElement(By.linkText("Click Here"));
        link_parent.click();

        WaitHelpers.waitJVM(3);

        Set<String> window_handle_ids = driver.getWindowHandles();
        System.out.println(window_handle_ids);

        for(String window : window_handle_ids){
            System.out.println(window);
            driver.switchTo().window(window);
            if(driver.getPageSource().contains("New Window")){
                System.out.println("Passed!!");
            }
        }


        // switch back to parent window
        driver.switchTo().window(parent_id);

        driver.quit();

    }
}
