
package com.alejandro.tests;

import com.alejandro.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;

public class IFrameTest extends BaseTest {

    public static void main(String[] args) {

        IFrameTest test = new IFrameTest();
        test.setup("https://webdriveruniversity.com/IFrame/index.html");

        test.driver.switchTo().frame("frame");
        test.driver.findElement(By.xpath("//button[text()='Find Out More!']")).click();
        test.driver.switchTo().defaultContent();

        test.driver.get("https://webdriveruniversity.com/Popup-Alerts/index.html");

        test.driver.findElement(By.id("button1")).click();
        Alert alert = test.driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();

        test.tearDown();
    }
}
