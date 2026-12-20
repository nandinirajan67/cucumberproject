package com.pageobectmanager;


import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.ProfileUpdate;
import com.pageobjectmodel.ResumeHeadlinePage;
import com.utility.FileReaderManager;

public class PageObjectManager {
        private static LoginPage loginpage;
private static FileReaderManager fileReader;
private static PageObjectManager pageObjectManager;
private static ProfileUpdate profileUpdate;
private static ResumeHeadlinePage resumeHeadlinePage;



    public LoginPage getLoginpage() {
        if (loginpage == null) {
            loginpage = new LoginPage();
        }
        return loginpage;
    }

    public static FileReaderManager getFileReader() {
        if(PageObjectManager.fileReader==null){
            fileReader=new FileReaderManager();
        }
        return fileReader;
    }

    public static PageObjectManager getPageObjectManager() {
        if(pageObjectManager==null){
            pageObjectManager=new PageObjectManager();
        }
        return pageObjectManager;
    }

    public static ProfileUpdate getProfileUpdate() {
        if(profileUpdate==null){
            profileUpdate=new ProfileUpdate();
        }
        return profileUpdate;
    }

    public static ResumeHeadlinePage getResumeHeadlinePage() {
        if(resumeHeadlinePage==null){
            resumeHeadlinePage=new ResumeHeadlinePage();
        }
        return resumeHeadlinePage;
    }
}
