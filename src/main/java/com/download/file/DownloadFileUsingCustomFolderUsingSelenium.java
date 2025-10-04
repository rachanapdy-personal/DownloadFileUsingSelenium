package com.download.file;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DownloadFileUsingCustomFolderUsingSelenium {
    public static void main(String[] args) throws InterruptedException {
        //alternate way of using this = String downloadFolderPath = "/Users/rachanapandey/IdeaProjects/DownloadFileUsingSelenium/JenkinsDownload";
        String downloadFolderPath = System.getProperty("user.dir")+File.separator+"JenkinsDownload";
        File jenkinsDownloadDir = new File(downloadFolderPath);

        if (!jenkinsDownloadDir.exists()) {
            System.out.println("Jenkins folder does not exist!");
            if (jenkinsDownloadDir.mkdir()) {
                System.out.println("Created Jenkins download directory.");
            }
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadFolderPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("safebrowsing.enabled", true); // optional but recommended

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setExperimentalOption("prefs", prefs);  //

        WebDriver wd = new ChromeDriver(chromeOptions);

        // ⚠️ Might not always work reliably for file downloads
        wd.get("https://get.jenkins.io/war-stable/2.516.3/jenkins.war");

        // check if the file is downloaded successfully or not

        File jenkinsFile = new File(jenkinsDownloadDir , "jenkins.war");
        int timeOutSeconds = 60;
        int elapsedTime = 0;
        while(elapsedTime < timeOutSeconds && !jenkinsFile.exists())
        {
            Thread.sleep(2000);
            System.out.println("Waiting for file to download.......");
        }

        if(jenkinsFile.exists())
        {
            System.out.println("File downloaded successfully......");
        }
        else
        {
            System.err.println("File could not be downloaded ... TimeOut Error!!!!!!");
        }

    }
}
