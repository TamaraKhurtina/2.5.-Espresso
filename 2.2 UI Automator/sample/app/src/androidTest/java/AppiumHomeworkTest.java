package ru.netology.testing.uiautomator;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class AppiumHomeworkTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private final String INPUT_ID = "ru.netology.testing.uiautomator:id/text";
    private final String BUTTON_CHANGE_ID = "ru.netology.testing.uiautomator:id/buttonChange";
    private final String TEXT_VIEW_ID = "ru.netology.testing.uiautomator:id/text";
    private final String BUTTON_ACTIVITY_ID = "ru.netology.testing.uiautomator:id/buttonActivity";
    private final String TEXT_VIEW_SECOND_ACTIVITY_ID = "ru.netology.testing.uiautomator:id/text";

    private final String DEVICE_NAME = "R3CT60GB3JE";
    private final String APK_PATH = "E:\\mqa-homeworks\\mqa-homeworks\\2.2 UI Automator\\sample\\app\\build\\outputs\\apk\\debug\\app-debug.apk";

    @Before
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(DEVICE_NAME)
                .setApp(APK_PATH)
                .setAppPackage("ru.netology.testing.uiautomator")
                .setAppActivity(".MainActivity")
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testEmptyStringDoesNotChangeText() {
        WebElement textView = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id(TEXT_VIEW_ID)));
        String initialText = textView.getText();

        WebElement inputField = driver.findElement(AppiumBy.id(INPUT_ID));
        inputField.clear();
        inputField.sendKeys("   ");

        driver.findElement(AppiumBy.id(BUTTON_CHANGE_ID)).click();

        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        WebElement textViewAfter = driver.findElement(AppiumBy.id(TEXT_VIEW_ID));
        assertEquals("Текст не должен измениться при вводе пустой строки", initialText, textViewAfter.getText());
    }

    @Test
    public void testTextOpensInNewActivity() {
        String testText = "Hello Appium";

        WebElement inputField = driver.findElement(AppiumBy.id(INPUT_ID));
        inputField.clear();
        inputField.sendKeys(testText);

        driver.findElement(AppiumBy.id(BUTTON_ACTIVITY_ID)).click();

        WebElement textViewOnSecondActivity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.id(TEXT_VIEW_SECOND_ACTIVITY_ID))
        );

        assertEquals("Текст на второй Activity не совпадает", testText, textViewOnSecondActivity.getText());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}