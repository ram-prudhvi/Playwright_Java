package org.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class first_test {
    public static void main(String[] args)
    {
        Playwright pw=Playwright.create();
        Browser browser=pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page= browser.newPage();
        page.navigate("https://zepto.com");
       // page.close();
        browser.close();
        pw.close();
    }
}
