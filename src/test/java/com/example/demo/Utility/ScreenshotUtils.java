package com.example.demo.Utility;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Page;

public class ScreenshotUtils {

    public static void logWithScreenshot(Page page, String message) {
        try {
            // capture screenshot as Base64
            String base64Screenshot = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true)
            ).toString(); // Playwright returns byte[], so we'll convert

            // Convert byte[] -> Base64
            base64Screenshot = java.util.Base64.getEncoder().encodeToString(
                    page.screenshot(new Page.ScreenshotOptions().setFullPage(true))
            );

            // log message with embedded screenshot
            ExtentListener.getExtent().info(message,
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

        } catch (Exception e) {
            ExtentListener.getExtent().warning("Failed to capture screenshot: " + e.getMessage());
        }
    }
}

