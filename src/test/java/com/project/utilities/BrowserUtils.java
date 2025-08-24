package com.project.utilities;


import static org.assertj.core.api.Assertions.*;
import org.openqa.selenium.*;

public class BrowserUtils {



    public static void acceptCookies(){
        Driver.get().switchTo().frame("");
    }

    public static void verifyElementDisplayed(WebElement element) {
        try {
            assertThat(element.isDisplayed()).as("Element not visible: %s", element).isTrue();
        } catch (NoSuchElementException e) {
            e.printStackTrace();
            fail("Element not found: " + element);
        }
    }


}