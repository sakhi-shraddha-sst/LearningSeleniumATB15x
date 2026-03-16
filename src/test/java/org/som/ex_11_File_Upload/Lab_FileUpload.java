package org.som.ex_11_File_Upload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.som.WaitHelpers;

public class Lab_FileUpload {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/selenium/upload.html");
        driver.manage().window().maximize();

        WebElement uploadFileInput = driver.findElement(By.id("fileToUpload"));
        String user_dir_path = System.getProperty("user.dir");
        System.out.println(user_dir_path);

        String FilePath = user_dir_path + "/src/test/java/org/som/ex_11_File_Upload/data.json";

        uploadFileInput.sendKeys(FilePath);

        WaitHelpers.waitJVM(4);

        driver.quit();



    }
    }
