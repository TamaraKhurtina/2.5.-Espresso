package ru.netology.qa.screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

public class MainScreen {

    private final AppiumDriver driver;

    @AndroidFindBy(id = "com.google.android.calculator:id/digit_2")
    public MobileElement digitTwoButton;

    @AndroidFindBy(id = "com.google.android.calculator:id/op_add")
    public MobileElement plusSignButton;

    @AndroidFindBy(id = "com.google.android.calculator:id/eq")
    public MobileElement equalsSignButton;

    @AndroidFindBy(id = "com.google.android.calculator:id/formula")
    public MobileElement resultField;

    public MainScreen(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
}