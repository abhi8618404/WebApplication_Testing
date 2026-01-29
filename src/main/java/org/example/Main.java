//package org.example;
//
//import com.microsoft.playwright.*;
//
//public class Main {
//
//
//    public static void main(String[] args) {
//
//        Playwright playwright = Playwright.create();
//        Browser browser = playwright.chromium().launch(
//                new BrowserType.LaunchOptions().setHeadless(false)
//        );
//
//        Page page = browser.newPage();
//
//        // Step 1: Open login page
//        page.navigate("https://blog-application-01.onrender.com/login");
//
//        // Step 2: Enter valid credentials
//        page.fill("#username", "abhi");
//        page.fill("#password", "1234");
//
//        // Step 3: Click login
//        page.click("button[type='submit']");
//
//        // Step 4: Validate successful login
//        page.waitForURL("**/dashboard**");
//
//        System.out.println("✅ Login successful");
//
//        browser.close();
//        playwright.close();
//    }
//}
