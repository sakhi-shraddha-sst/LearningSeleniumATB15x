package org.som.ex_13_iFrame;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IFrameUtils {
    WebDriver driver;


    public IFrameUtils(WebDriver driver){
        this.driver = driver;
    }

    // Switch back to main page
    public void switchToDefault() {
    driver.switchTo().defaultContent();
        System.out.println("Switched back to main page");
    }

    // Switch back one level
    public void switchToParent(){
        driver.switchTo().parentFrame();
        System.out.println("Switched to parent frame");
    }

    // Switch into frame safely with explicit wait
    public void switchToFrame(String frameID){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameID));

        System.out.println("Swithced to frame : " + frameID);
    }

    // Switch into frame safely with explicit wait with time
    public void switchToFrame(String frameID, int timeInSeconds){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameID));

        System.out.println("Swithced to frame : " + frameID);
    }






}
