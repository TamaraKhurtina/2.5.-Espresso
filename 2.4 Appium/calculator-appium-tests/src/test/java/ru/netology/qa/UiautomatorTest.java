package ru.netology.qa;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.junit.jupiter.api.*;
import org.openqa.selenium.remote.DesiredCapabilities;
import ru.netology.qa.screens.UiautomatorScreen;

import java.net.MalformedURLException;
import java.net.URL;

import static io.appium.java_client.remote.AndroidMobileCapabilityType.APP_ACTIVITY;
import static io.appium.java_client.remote.AndroidMobileCapabilityType.APP_PACKAGE;
import static io.appium.java_client.remote.MobileCapabilityType.AUTOMATION_NAME;
import static io.appium.java_client.remote.MobileCapabilityType.DEVICE_NAME;
import static org.junit.jupiter.api.TestInstance.Lifecycle;
import static org.openqa.selenium.remote.CapabilityType.PLATFORM_NAME;

@TestInstance(Lifecycle.PER_CLASS)
public class UiautomatorTest {

    private AppiumDriver<MobileElement> driver;
    private UiautomatorScreen screen;

    private static final String TEXT_TO_SET = "Netology";
    private static final String SPACES = "  ";
    private static final String GREETINGS = "Hello UiAutomator!";

    @BeforeAll
    public void createDriver() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(PLATFORM_NAME, "android");
        capabilities.setCapability(DEVICE_NAME, "any name");
        capabilities.setCapability(AUTOMATION_NAME, "UiAutomator2");
        capabilities.setCapability(APP_PACKAGE, "ru.netology.testing.uiautomator");
        capabilities.setCapability(APP_ACTIVITY, "ru.netology.testing.uiautomator.MainActivity");

        driver = new AppiumDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
        screen = new UiautomatorScreen(driver);
    }

    @Test
    public void testEmptyInputField() {
        screen.userInput.clear();
        screen.userInput.sendKeys(SPACES);
        screen.buttonChange.click();

        Assertions.assertEquals(GREETINGS, screen.textToBeChanged.getText());
    }

    @Test
    public void comparisonOfActivitiesInNewWindow() {
        screen.userInput.clear();
        screen.userInput.sendKeys(TEXT_TO_SET);
        screen.buttonActivity.click();

        Assertions.assertEquals(TEXT_TO_SET, screen.newScreenText.getText());
    }

    @AfterAll
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}