
package com.alejandro.tests;

import com.alejandro.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class ToDoTest extends BaseTest {

    public static void main(String[] args) {

        ToDoTest test = new ToDoTest();
        test.setup("https://webdriveruniversity.com/To-Do-List/index.html");

        test.driver.findElement(By.xpath("//input[@placeholder='Add new todo']")).sendKeys("Estudiar Selenium");
        test.driver.findElement(By.xpath("//input[@placeholder='Add new todo']")).sendKeys(Keys.ENTER);

        test.driver.findElement(By.xpath("//li[contains(text(),'Estudiar Selenium')]")).click();
        test.driver.findElement(By.xpath("//li[contains(text(),'Estudiar Selenium')]//span")).click();

        test.tearDown();
    }
}
