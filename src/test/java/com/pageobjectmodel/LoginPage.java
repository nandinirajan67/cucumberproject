package com.pageobjectmodel;


import Interfaceelements.LoginPageInterfaceElements;
import com.base.BaseClass;

import com.utility.ExcelUtility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.io.InterruptedIOException;


public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
@FindBy(xpath = login_xpath)
private static WebElement login;
    @FindBy(xpath = username_xpath)
    private static WebElement username;
    @FindBy(xpath = password_xpath)
    private static WebElement password;
    @FindBy (xpath = signin_xpath)
    private static WebElement signin;

    public LoginPage() {

        PageFactory.initElements(driver, this);
    }
    public static void getUsername(String user){
        passInput(username,user);
    }
    public static void getPassword(String pass){
        passInput(password,pass);
    }
    public static void getLogin(){
        clickOnElement(signin);
    }
    public static void getTitle() throws IOException , InterruptedIOException {

            validation(title, ExcelUtility.getCellValue("DATA","ID","TITLE"));
System.out.println("cucumberpage");
    }

}
