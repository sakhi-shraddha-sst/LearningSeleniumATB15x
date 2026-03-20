package org.som.ex_12_Windows;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.util.Strings;

import java.util.Set;

public class Lab_Window_NewTab {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        String URL = "https://the-internet.herokuapp.com/windows";
        driver.get(URL);
        driver.manage().window().maximize();

        String parent_id = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parent_id);


        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com");

        Set<String> windows = driver.getWindowHandles();
        System.out.println(windows);

        for(String window : windows ){
            driver.switchTo().window(window);
            String title = driver.getTitle();
            System.out.println(title);
        }

        driver.switchTo().window(parent_id);

        driver.quit();



    }
}
