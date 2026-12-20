package com.pageobjectmodel;


import Interfaceelements.ResumeUploadInterfaceElements;
import com.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;



public class ResumeUpload extends BaseClass implements ResumeUploadInterfaceElements {
    @FindBy(linkText = add_linkText)
    private static WebElement add;

    public ResumeUpload() {
        PageFactory.initElements(driver,this);
    }


    public static void resumeUploads() throws AWTException, InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        clickOnElement(add);
        Thread.sleep(2000);
    Robot robot = new Robot();
    StringSelection sel = new StringSelection("C:\\Users\\NANDINI\\Downloads\\BugSmashers_BugReport.docx");
    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel,null);
    robot.delay(2000);
    robot.keyPress(KeyEvent.VK_CONTROL);
    robot.keyPress(KeyEvent.VK_V);
    robot.keyPress(KeyEvent.VK_ENTER);

}
}
