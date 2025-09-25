package com.example.demo.Utility;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.BrowserContext.WaitForPageOptions;
import org.springframework.stereotype.Component;
import com.microsoft.playwright.Locator;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


@Component
public class Utility {

    public static void acceptAlert(Page page, String text) {
        page.onceDialog(dialog -> {
            System.out.println("Dialog Type: " + dialog.type());
            System.out.println("Dialog Message: " + dialog.message());

            if (text != null) {
                dialog.accept(text);
            } else {
                dialog.accept();
            }
        });
    }

    public static void dismissAlert(Page page) {
        page.onceDialog(Dialog::dismiss);
    }

    public static boolean isAlertPresent(Page page, int timeoutMillis) {
        final boolean[] alertAppeared = {false};

        try {
            // Listen for the next dialog
            page.onceDialog(dialog -> {
                alertAppeared[0] = true;
                dialog.accept(); // optional: accept the alert
            });

            // Wait for a short time to allow alert to appear
            Thread.sleep(timeoutMillis);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return alertAppeared[0];
    }

    public static Frame getFrameByName(Page page, String frameName) {
        return page.frames()
                .stream()
                .filter(f -> frameName.equals(f.name()))
                .findFirst()
                .orElse(null);
    }


    public static Frame getFrameByIndex(Page page, int index) {
        if (index < page.frames().size()) {
            return page.frames().get(index);
        }
        return null;
    }

    public static void clickInsideFrame(Frame frame, String locator) {
        Locator element = frame.locator(locator);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.click();
    }


    public static void typeInsideFrame(Frame frame, String locator, String text) {
        Locator element = frame.locator(locator);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.fill(text);
    }

    public static String getTextFromFrame(Frame frame, String locator) {
        Locator element = frame.locator(locator);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        return element.textContent();
    }

    //check if its running
    public static Page waitForNewTab(BrowserContext context, int timeoutMillis, Runnable action) {
        return context.waitForPage((WaitForPageOptions) action, (Runnable) new WaitForPageOptions().setTimeout(timeoutMillis));
    }




    public static Page switchToTab(BrowserContext context, int index) {
        List<Page> pages = context.pages();
        if (index >= 0 && index < pages.size()) {
            return pages.get(index);
        }
        return null;
    }



    public static Page switchToLatestTab(BrowserContext context) {
        List<Page> pages = context.pages();
        Page latestTab = pages.get(pages.size() - 1); // last opened tab
        latestTab.bringToFront();
        return latestTab;
    }


    public static Page getCurrentTab(BrowserContext context) {
        List<Page> pages = context.pages();
        return pages.isEmpty() ? null : pages.get(pages.size() - 1);
    }



    public static void mouseHover(Page page, String locator) {
        Locator element = page.locator(locator);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.hover();
    }

    public static void mouseHoverFrame(Frame frame, String locator) {
        Locator element = frame.locator(locator);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.hover();
    }


    public static void clickShadowElement(Page page, String hostSelector, String shadowSelector) {
        Locator element = page.locator(hostSelector + " >> " + shadowSelector);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.click();
    }

    public static void typeShadowElement(Page page, String hostSelector, String shadowSelector, String text) {
        Locator element = page.locator(hostSelector + " >> " + shadowSelector);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        element.fill(text);
    }

    public static String getTextFromShadowElement(Page page, String hostSelector, String shadowSelector) {
        Locator element = page.locator(hostSelector + " >> " + shadowSelector);
        element.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        return element.textContent();
    }

    public static void uploadFile(Page page, String selector, String filePath) {
        page.setInputFiles(selector, Paths.get(filePath));
    }

    public static void downloadFile(Page page, String selector, String downloadPath) {
        Download download = page.waitForDownload(() -> {
            page.click(selector);
        });

        // Save the downloaded file
        Path path = Paths.get(downloadPath, download.suggestedFilename());
        download.saveAs(path);
        System.out.println("File downloaded to: " + path.toAbsolutePath());
    }

    public static BrowserContext createAuthContext(Playwright playwright, String username, String password) {
        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));

        // Use Browser.NewContextOptions instead of BrowserContext.NewContextOptions
        Browser.NewContextOptions options = new Browser.NewContextOptions()
                .setHttpCredentials(username, password);

        return browser.newContext(options);
    }

    /**
     * Open a page in an authenticated context
     * @param context BrowserContext with authentication
     * @param url URL to navigate
     * @return Authenticated Page
     */
    public static Page openPageWithAuth(BrowserContext context, String url) {
        Page page = context.newPage();
        page.navigate(url);
        return page;
    }

    public static void hoverAndClick(Page page, String selector) {
        Locator element = page.locator(selector);
        element.hover();   // Hover over the element
        element.click();   // Click after hover
    }

    public static void hoverOnly(Page page, String selector) {
        page.locator(selector).hover();
    }

    public static void hoverParentClickChild(Page page, String parentSelector, String childSelector) {
        page.locator(parentSelector).hover();
        page.locator(childSelector).click();
    }

    public static void dragAndDrop(Page page, String sourceSelector, String targetSelector) {
        Locator source = page.locator(sourceSelector);
        Locator target = page.locator(targetSelector);

        // Perform drag and drop
        source.dragTo(target);
    }

    public static void dragByOffset(Page page, String sourceSelector, int xOffset, int yOffset) {
        Locator source = page.locator(sourceSelector);
        source.hover(); // Hover before drag
        page.mouse().down();
        page.mouse().move(source.boundingBox().x + xOffset, source.boundingBox().y + yOffset);
        page.mouse().up();
    }

    /**
     * Get current value of the slider
     * @param page Playwright page
     * @param sliderSelector CSS/XPath selector of the slider
     * @return current value
     */
    public static int getSliderValue(Page page, String sliderSelector) {
        Locator slider = page.locator(sliderSelector);
        String value = slider.evaluate("el => el.value").toString();
        return Integer.parseInt(value);
    }

    /**
     * Set slider value directly (works for input[type=range])
     * @param page Playwright page
     * @param sliderSelector CSS/XPath selector of the slider
     * @param value Value to set
     */
    public static void setSliderValue(Page page, String sliderSelector, int value) {
        Locator slider = page.locator(sliderSelector);
        slider.evaluate("el => el.value = " + value);
        slider.dispatchEvent("input"); // Trigger input event
        slider.dispatchEvent("change"); // Trigger change event
    }


    //uncomment later
//    public static void typeText(Page page, String selector, String text) {
//        page.locator(selector).fill(""); // Clear existing text
//        page.locator(selector).type(text);
//    }
    public static void typeText(Locator locator, String text) {
        locator.fill("");  // Clear existing text
        locator.type(text);
    }

    /**
     * Press a single key
     * @param page Playwright page object
     * @param key Key to press (e.g., "Enter", "Tab", "ArrowDown")
     */
    public static void pressKey(Page page, String key) {
        page.keyboard().press(key);
    }

    /**
     * Press a combination of keys (e.g., Ctrl+C)
     * @param page Playwright page object
     * @param keys Combination string (e.g., "Control+C", "Shift+Tab")
     */
    public static void pressKeyCombination(Page page, String keys) {
        page.keyboard().press(keys);
    }

    /**
     * Type text with delay between keystrokes
     * @param page Playwright page object
     * @param selector CSS/XPath selector
     * @param text Text to type
     * @param delayMillis Delay in milliseconds between each keystroke
     */
    public static void typeTextWithDelay(Page page, String selector, String text, int delayMillis) {
        page.locator(selector).fill("");
        page.locator(selector).type(text, new Locator.TypeOptions().setDelay((double) delayMillis));
    }


    public static void selectByVisibleText(Page page, String selector, String visibleText) {
        page.locator(selector).evaluate("el => { " +
                "for (const option of el.options) { " +
                "if (option.text === '" + visibleText + "') { option.selected = true; break; } " +
                "} " +
                "el.dispatchEvent(new Event('change')); " +
                "}");
    }

    /**
     * Select a value from a standard HTML <select> dropdown by value attribute
     * @param page Playwright page object
     * @param selector CSS/XPath selector of the <select> element
     * @param value Value attribute to select
     */
    public static void selectByValue(Page page, String selector, String value) {
        page.locator(selector).selectOption(value);
    }


    /**
     * Select a value from a custom dropdown (clickable options)
     * @param page Playwright page object
     * @param dropdownSelector CSS/XPath selector for the dropdown to open
     * @param optionSelector CSS/XPath selector for the options
     * @param value Text value of the option to select
     */
    public static void selectCustomDropdown(Page page, String dropdownSelector, String optionSelector, String value) {
        page.locator(dropdownSelector).click(); // Open the dropdown
        page.locator(optionSelector).filter(new Locator.FilterOptions().setHasText(value)).click();
    }

    public static List<String> getAllDropdownValues(Page page, String selector) {
        Locator dropdown = page.locator(selector + " option");
        List<String> values = new ArrayList<>();
        int count = dropdown.count();
        for (int i = 0; i < count; i++) {
            values.add(dropdown.nth(i).textContent().trim());
        }
        return values;
    }

    /**
     * Get all mandatory fields on a page or inside a form
     * Looks for 'required' attribute and common CSS classes
     * @param page Playwright page object
     * @param containerSelector CSS/XPath selector of form or container (use "body" for entire page)
     * @return List of Locator objects for mandatory fields
     */
    public static List<Locator> getMandatoryFields(Page page, String containerSelector) {
        List<Locator> mandatoryFields = new ArrayList<>();

        // Locate input, textarea, select elements inside container
        Locator inputs = page.locator(containerSelector + " input[required], " +
                containerSelector + " textarea[required], " +
                containerSelector + " select[required], " +
                containerSelector + " .required, " +
                containerSelector + " .mandatory");

        int count = inputs.count();
        for (int i = 0; i < count; i++) {
            mandatoryFields.add(inputs.nth(i));
        }
        return mandatoryFields;
    }


    /**
     * Get labels/texts of all mandatory fields
     * @param page Playwright page object
     * @param containerSelector Selector of form/container
     * @return List of strings representing mandatory field labels or placeholder
     */
    public static List<String> getMandatoryFieldLabels(Page page, String containerSelector) {
        List<Locator> fields = getMandatoryFields(page, containerSelector);
        List<String> labels = new ArrayList<>();
        for (Locator field : fields) {
            // Try label using 'for' attribute
            String id = field.getAttribute("id");
            if (id != null) {
                Locator label = page.locator("label[for='" + id + "']");
                if (label.count() > 0) {
                    labels.add(label.nth(0).textContent().trim());
                    continue;
                }
            }
            // Fallback to placeholder or name
            String placeholder = field.getAttribute("placeholder");
            if (placeholder != null && !placeholder.isEmpty()) {
                labels.add(placeholder);
            } else {
                String name = field.getAttribute("name");
                labels.add(name != null ? name : "Unknown Field");
            }
        }
        return labels;
    }

    //Usages

    // Get all mandatory fields as Locators
//    List<Locator> mandatoryFields = FormUtils.getMandatoryFields(page, "form#myForm");
//    System.out.println("Mandatory fields count: " + mandatoryFields.size());
//
//    // Get labels or placeholders of mandatory fields
//    List<String> fieldLabels = FormUtils.getMandatoryFieldLabels(page, "form#myForm");
//     System.out.println("Mandatory field labels: " + fieldLabels);

    public static void checkCheckbox(Page page, String selector) {
        Locator checkbox = page.locator(selector);
        if (!checkbox.isChecked()) {
            checkbox.check();
            System.out.println("Checkbox selected: " + selector);
        } else {
            System.out.println("Checkbox already selected: " + selector);
        }
    }

    /**
     * Deselect a checkbox (only if currently selected)
     * @param page Playwright page object
     * @param selector CSS/XPath selector of the checkbox
     */
    public static void uncheckCheckbox(Page page, String selector) {
        Locator checkbox = page.locator(selector);
        if (checkbox.isChecked()) {
            checkbox.uncheck();
            System.out.println("Checkbox deselected: " + selector);
        } else {
            System.out.println("Checkbox already deselected: " + selector);
        }
    }

    /**
     * Toggle checkbox state
     * @param page Playwright page object
     * @param selector CSS/XPath selector of the checkbox
     * @param checkState true = select, false = deselect
     */
    public static void toggleCheckbox(Page page, String selector, boolean checkState) {
        Locator checkbox = page.locator(selector);
        if (checkState) {
            checkCheckbox(page, selector);
        } else {
            uncheckCheckbox(page, selector);
        }
    }

    public static Page switchToTabByTitle(BrowserContext context, String expectedTitle) {
        for (Page tab : context.pages()) {
            if (tab.title().equalsIgnoreCase(expectedTitle)) {
                tab.bringToFront();
                return tab;
            }
        }
        throw new RuntimeException("No tab found with title: " + expectedTitle);
    }


    public static Page switchToTabByUrl(BrowserContext context, String partialUrl) {
        for (Page tab : context.pages()) {
            if (tab.url().contains(partialUrl)) {
                tab.bringToFront();
                return tab;
            }
        }
        throw new RuntimeException("No tab found with URL containing: " + partialUrl);
    }


    public void switchToFinalTab(Page page,Locator locator) throws InterruptedException {
        Page popup = page.waitForPopup(locator::click);
        String url =popup.url();
        System.out.println("New tab url is : "+url);
    }

    public static void doubleClick(Page page, String selector) {
        page.locator(selector).dblclick();
    }

    public static void doubleClick(Page page, String selector, Locator.ClickOptions options) {
        options.setClickCount(2);
        page.locator(selector).click(options);
    }

    public static void doubleClick1(Page page, Locator locator) {
        page.locator(String.valueOf(locator)).dblclick();
    }

    public static void selectFromCustomDropdown(Page page, String dropdown, String optionText) {
        page.click(dropdown);
        // 2. Wait for the option to be visible
        Locator option = page.getByText(optionText, new Page.GetByTextOptions().setExact(true));
        option.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));
        // 3. Click the option
        option.click();

    }

    /**
     * Selects a radio button safely
     * @param page Playwright Page object
     * @param radioSelector CSS/XPath selector for the radio button
     */
    public static void selectRadioButton(Page page, String radioSelector) {
        Locator radio = page.locator(radioSelector);

        // Wait for the radio button to be visible and enabled
        radio.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        // Only click if it's not already checked
        if (!radio.isChecked()) {
            radio.click();
        }
    }

    public static ElementHandle getShadowElement(Page page, String hostSelector, String innerSelector) {
        ElementHandle host = page.querySelector(hostSelector);
        JSHandle shadowRoot = host.evaluateHandle("el => el.shadowRoot");
        ElementHandle innerElement = shadowRoot
                .evaluateHandle("root => root.querySelector(\"" + innerSelector + "\")")
                .asElement();
        return innerElement;
    }

    public static ElementHandle getNestedShadowElement(Page page, String... selectors) {
        if (selectors.length == 0)
            return null;

        // Start from the first host
        ElementHandle element = page.querySelector(selectors[0]);

        for (int i = 1; i < selectors.length; i++) {
            String selector = selectors[i];
            JSHandle shadowRoot = element.evaluateHandle("el => el.shadowRoot");
            element = shadowRoot.evaluateHandle("root => root.querySelector(\"" + selector + "\")").asElement();
        }

        return element;
    }

    /**
     * Select a date in a calendar widget
     *
     * @param page                Playwright page
     * @param calendarInputSelector Selector for the input or icon to open the calendar
     * @param year                Year to select (e.g., 2025)
     * @param month               Month to select (1-12)
     * @param day                 Day to select (1-31)
     */
    public static void selectCalenderDate(Page page, String calendarInputSelector, int year, int month, int day) {
        // 1️⃣ Click the input or icon to open calendar
        Locator calendarInput = page.locator(calendarInputSelector);
        calendarInput.click();

        // 2️⃣ Select year (assumes a dropdown or clickable year in calendar)
        Locator yearLocator = page.locator("[data-role='year'], select.year, .calendar-year");
        if (yearLocator.isVisible()) {
            if (yearLocator.evaluate("el => el.tagName") != null && yearLocator.evaluate("el => el.tagName").equals("SELECT")) {
                yearLocator.selectOption(String.valueOf(year));
            } else {
                yearLocator.locator("text='" + year + "'").click();
            }
        }

        // 3️⃣ Select month (assumes dropdown or clickable month)
        Locator monthLocator = page.locator("[data-role='month'], select.month, .calendar-month");
        if (monthLocator.isVisible()) {
            if (monthLocator.evaluate("el => el.tagName") != null && monthLocator.evaluate("el => el.tagName").equals("SELECT")) {
                monthLocator.selectOption(String.valueOf(month));
            } else {
                monthLocator.locator("text='" + month + "'").click();
            }
        }

        // 4️⃣ Select day by text
        Locator dayLocator = page.locator("td, button").filter(new Locator.FilterOptions().setHasText(String.valueOf(day)));
        dayLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        dayLocator.scrollIntoViewIfNeeded();
        dayLocator.click();
        System.out.println("Selected");
    }

    public static void selectDate(Page page, String calendarSelector, int year, int month, int day) {
        // 1️⃣ Open calendar if needed
        Locator calendarInput = page.locator(calendarSelector);
        calendarInput.click();

        // 2️⃣ Calendar container
        Locator calendar = page.locator("#ui-datepicker-div"); // adjust if your calendar container differs
        calendar.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        // 3️⃣ Navigate to the correct month/year
        while (true) {
            int displayedMonth = Integer.parseInt(calendar.locator(".ui-datepicker-month").innerText());
            int displayedYear = Integer.parseInt(calendar.locator(".ui-datepicker-year").innerText());

            if (displayedMonth == month - 1 && displayedYear == year) {
                break; // correct month/year displayed
            }

            if (displayedYear > year || (displayedYear == year && displayedMonth > month - 1)) {
                calendar.locator(".ui-datepicker-prev").click();
            } else {
                calendar.locator(".ui-datepicker-next").click();
            }

            calendar.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        }

        // 4️⃣ Select day
        Locator dayLocator = calendar.locator("td[data-handler='selectDay']")
                .filter(new Locator.FilterOptions().setHasText(String.valueOf(day)));
        dayLocator.scrollIntoViewIfNeeded();
        dayLocator.first().click();
    }
}
