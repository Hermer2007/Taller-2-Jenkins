
package com.alejandro.tests;

import com.alejandro.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;

public class LoginTest extends BaseTest {

    public static void main(String[] args) {

        LoginTest test = new LoginTest();
        test.setup("https://webdriveruniversity.com/Login-Portal/index.html");

        test.driver.findElement(By.id("text")).sendKeys("wrongUser");
        test.driver.findElement(By.id("password")).sendKeys("wrongPass");
        test.driver.findElement(By.id("login-button")).click();

        Alert alert = test.driver.switchTo().alert();
        System.out.println("Mensaje alerta: " + alert.getText());
        alert.accept();

        test.tearDown();
    }
}
