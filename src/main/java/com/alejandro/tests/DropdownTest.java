
package com.alejandro.tests;

import com.alejandro.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest extends BaseTest {

    public static void main(String[] args) {

        DropdownTest test = new DropdownTest();
        test.setup("https://webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");

        Select select = new Select(test.driver.findElement(By.id("dropdowm-menu-1")));
        select.selectByVisibleText("SQL");
        select.selectByValue("java");
        select.selectByIndex(2);

        test.tearDown();
    }
}
