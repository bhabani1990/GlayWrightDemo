package com.example.demo.Utility;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.springframework.stereotype.Component;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


@Component
public class AssertionsUtils {

    public static void verifyVisible(Locator element) {
        assertThat(element).isVisible();
    }

    public static void verifyHidden(Locator element) {
        assertThat(element).isHidden();
    }

    public static void verifyText(Locator element, String expectedText) {
        assertThat(element).hasText(expectedText);
    }

    public static void verifyContainsText(Locator element, String partialText) {
        assertThat(element).containsText(partialText);
    }

    public static void verifyCount(Locator element, int expectedCount) {
        assertThat(element).hasCount(expectedCount);
    }

    public static void verifyURL(Page page, String expectedURL) {
        assertThat(page).hasURL(expectedURL);
    }

    public static void verifyTitle(Page page, String expectedTitle) {
        assertThat(page).hasTitle(expectedTitle);
    }
}
