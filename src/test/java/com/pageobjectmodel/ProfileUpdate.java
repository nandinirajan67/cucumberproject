package com.pageobjectmodel;


import Interfaceelements.ProfileUpdateInterfaceElements;
import com.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfileUpdate extends BaseClass implements ProfileUpdateInterfaceElements {
    @FindBy(xpath = profileupdate_xpath)
    private static WebElement update;

    public ProfileUpdate(){
        PageFactory.initElements(driver,this);
    }
    public static void profile() throws InterruptedException {
        Thread.sleep(4000);
        clickOnElement(update);

    }
}
