//package com.example.demo.PlaywrightConfig;
//
//import com.microsoft.playwright.*;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.nio.file.Paths;
//
//@Configuration
//public class PlaywrightConfig {
//
//    @Value("${playwright.headless}")
//    private boolean headless;
//
//    @Value("${playwright.browser:chromium}")
//    private String browserType;
//
//    @Value("${playwright.video.dir:videos}")
//    private String videoDir;
//
//    @Bean
//    public Playwright playwright() {
//        return Playwright.create();
//    }
//
//
//    @Bean
//    public Browser browser(Playwright playwright) {
//        BrowserType type;
//
//        switch (browserType.toLowerCase()) {
//            case "firefox":
//                type = playwright.firefox();
//                break;
//            case "webkit":
//                type = playwright.webkit();
//                break;
//            case "chromium":
//            default:
//                type = playwright.chromium();
//                break;
//        }
//
//        return type.launch(new BrowserType.LaunchOptions().setHeadless(headless));
//    }
//
//       // ✅ Create BrowserContext with video recording enabled
//    @Bean(destroyMethod = "close")
//    public BrowserContext browserContext(Browser browser) {
//        return browser.newContext(new Browser.NewContextOptions()
//                .setRecordVideoDir(Paths.get(videoDir))   // save videos in folder
//                .setRecordVideoSize(1280, 720)            // set resolution
//        );
//    }
//
//
//    @Bean
//    public Page page(BrowserContext context) {
//        return context.newPage();
//    }
//}
