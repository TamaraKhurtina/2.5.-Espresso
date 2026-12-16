package ru.netology.qa;

import io.appium.java_client.AppiumDriver;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import ru.netology.qa.screens.MainScreen;

import java.net.MalformedURLException;
import java.net.URL;

import static io.appium.java_client.remote.AndroidMobileCapabilityType.APP_ACTIVITY;
import static io.appium.java_client.remote.AndroidMobileCapabilityType.APP_PACKAGE;
import static io.appium.java_client.remote.IOSMobileCapabilityType.BUNDLE_ID;
import static io.appium.java_client.remote.MobileCapabilityType.AUTOMATION_NAME;
import static io.appium.java_client.remote.MobileCapabilityType.DEVICE_NAME;
import static org.junit.jupiter.api.TestInstance.Lifecycle;
import static org.openqa.selenium.remote.CapabilityType.PLATFORM_NAME;

@TestInstance(Lifecycle.PER_CLASS)
public class CalculatorTest {

    private AppiumDriver driver;

    @BeforeAll
    public void createDriver() throws MalformedURLException {
        String platform = System.getProperty("platform");
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();

        if ("android".equals(platform)) {
            desiredCapabilities.setCapability(PLATFORM_NAME, "android");
            desiredCapabilities.setCapability(DEVICE_NAME, "any name");
            desiredCapabilities.setCapability(AUTOMATION_NAME, "UiAutomator2");
            desiredCapabilities.setCapability(APP_PACKAGE, "com.google.android.calculator");
            desiredCapabilities.setCapability(APP_ACTIVITY, "com.android.calculator2.Calculator");
            desiredCapabilities.setCapability("noReset", true);
        } else if ("ios".equals(platform)) {
            desiredCapabilities.setCapability(PLATFORM_NAME, "iOS");
            desiredCapabilities.setCapability(DEVICE_NAME, "iPhone 11");
            desiredCapabilities.setCapability(AUTOMATION_NAME, "XCUITest");
            desiredCapabilities.setCapability(BUNDLE_ID, "com.shubham-iosdev.Calculator-UI");
        } else {
            throw new IllegalArgumentException(String.format("Platform %s no supported", platform));
        }

        driver = new AppiumDriver(new URL("http://127.0.0.1:4723/wd/hub"), desiredCapabilities);
        closePopupIfPresent();
    }

    private void closePopupIfPresent() {
        try {
            By[] popupButtons = new By[] {
                    By.xpath("//*[@text='OK']"),
                    By.xpath("//*[@text='Got it']"),
                    By.xpath("//*[@text='Close']"),
                    By.xpath("//*[@text='Закрыть']"),
                    By.xpath("//*[@text='Понятно']")
            };
            for (By locator : popupButtons) {
                if (!driver.findElements(locator).isEmpty()) {
                    driver.findElement(locator).click();
                    return;
                }
            }
            driver.navigate().back();
        } catch (Exception e) {
        }
    }

    @Test
    public void test() {
        MainScreen mainScreen = new MainScreen(driver);
        mainScreen.digitTwoButton.click();
        mainScreen.plusSignButton.click();
        mainScreen.digitTwoButton.click();
        mainScreen.equalsSignButton.click();
        Assertions.assertEquals("4", mainScreen.resultField.getText());
    }

    @AfterAll
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}