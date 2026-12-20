package com.pageobjectmodel;



import Interfaceelements.ResumeHeadlinePageInterfaceElements;
import com.base.BaseClass;
import com.utility.ExcelUtility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import java.io.IOException;

public class ResumeHeadlinePage extends BaseClass implements ResumeHeadlinePageInterfaceElements {

    @FindBy(xpath = resume_xpath)
    private static WebElement resume;
@FindBy(xpath = headline_xpath)
private static WebElement headline;
@FindBy(xpath = save_xpath)
private static WebElement save;
    public ResumeHeadlinePage() {
        PageFactory.initElements(driver,this);
    }

    public static void resumeHeadLine() throws IOException {
        clickOnElement(resume);
        clickOnElement(headline);
        passInput(headline, ExcelUtility.getCellValue("DATA","ID","Resume headline"));
        clickOnElement(save);


    }
}
