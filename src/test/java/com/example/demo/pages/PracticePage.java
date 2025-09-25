package com.example.demo.pages;

import com.example.demo.Utility.Utility;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.testng.Assert;

import java.sql.SQLOutput;
import java.util.List;

@Component
public class PracticePage extends Utility {


    @Autowired
    Page page;

    @Autowired
    BrowserContext context;


    private Locator popUpLink;
    private Locator SimpleAlert;
    private Locator ConfirmationAlert;
    private Locator TabLink;
    private Locator NewTabAssert;
    private Locator popUptext;
    private Locator searchtext;
    private Locator popUpWindow;
    private Locator mouseHoverText;
    private String doubleText = "text=Copy Text";
    private String droppable = "#droppable";
    private String draggable = "#droppable";
    private String drpDown="text=Scrolling DropDown";
    private String dropDownClick="input[placeholder='Select an item']";


    public PracticePage(Page page) {
        popUpLink = page.locator("#confirmBtn");
        SimpleAlert = page.getByText("Simple Alert");
        ConfirmationAlert = page.locator("#confirmBtn");
        TabLink = page.locator("button[onclick='myFunction()']");
        NewTabAssert = page.locator("h1[class='title']");
        popUptext = page.locator("div[id='BlogSearch1'] h2[class='title']");
        searchtext = page.locator("input[title='search'][name='q']");
        popUpWindow = page.locator("#PopUp");
        mouseHoverText = page.locator("text=Point Me");


    }

    public static String getAndAcceptAlert(Page page) {
        final String[] message = new String[1];
        page.onceDialog(dialog -> {
            message[0] = dialog.message();
            dialog.accept();
        });
        return message[0];
    }

    public void alertAccept() {
        page.click("popUpLink");
        Utility.acceptAlert(page, null);

    }

    public void alertAcceptType() {
        page.locator("#alertBtn").evaluate("element => element.scrollIntoView(true)");
        SimpleAlert.click();
        Utility.acceptAlert(page, null);

    }

    public void alertConformationAcceptType() {
        page.locator("#alertBtn").evaluate("element => element.scrollIntoView(true)");
        ConfirmationAlert.click();
        Utility.acceptAlert(page, null);

    }

    public void alertConformationAcceptType2() {
        page.locator("#alertBtn").evaluate("element => element.scrollIntoView(true)");
        ConfirmationAlert.click();
        String text = getAndAcceptAlert(page);
        System.out.println("Alert Message is :  " + text);

    }

    //Switch to Tab
    public void validateTab() throws InterruptedException {
        Page popup = page.waitForPopup(() -> {
            TabLink.nth(0).click();
        });
        String url = popup.url();
        System.out.println("New tab url is : " + url);
    }

    public void validateTab2() throws InterruptedException {
        switchToFinalTab(page, TabLink);
    }

    public void validateWindow() throws InterruptedException {
        switchToFinalTab(page, popUpWindow);
    }

    public void mouseOverTest() throws InterruptedException {
        Utility.mouseHover(page, "text=Point Me");
        Thread.sleep(10000);

    }

    public void mouseDoubleClick() throws InterruptedException {
        Thread.sleep(4000);
        Utility.doubleClick(page, doubleText);
    }

    public void testDragDrop() throws InterruptedException {
        Thread.sleep(5000);
        Utility.dragAndDrop(page, draggable, droppable);
    }

    public void testAlert(){
        page.click("text=Simple Alert");
        alertExplore();
    }

    public void testDropDown(){
        page.locator(drpDown).evaluate("element => element.scrollIntoView(true)");
        page.click(dropDownClick);
        selectFromCustomDropdown(page,dropDownClick,"Item 6");
    }

    public void uploadFileTestNew() throws InterruptedException {

        uploadFile(page,"//input[@id='singleFileInput']","C:\\Users\\sunit\\Pictures\\Screenshots\\Test.png");
        Thread.sleep(10000);
        System.out.println("File Uploaded successfully");
    }

    public void testCheckBoxRadioButton() throws InterruptedException {
        checkCheckbox(page,"text=Monday");
        System.out.println("Checkbox selected");
        Thread.sleep(10000);
        selectRadioButton(page,"label[for='female']");
        System.out.println("Radio button selected");

    }

    public void shadoDOMTest(){
        ElementHandle input = getShadowElement(page, "#shadow_host", "input[type='text']");
        input.fill("Hello Shadow DOM!");
        page.waitForTimeout(3000);
    }

    public void calenderTest(){

        page.locator("text=Date Picker 1 (mm/dd/yyyy): ").evaluate("element => element.scrollIntoView(true)");
        //selectCalenderDate(page, "p > input#datepicker", 2025, 8, 22);
        //selectCalenderDate(page, "#start-date", 2025, 8, 22);
        selectDate(page,"#start-date", 2025, 8, 22);
        System.out.println("Test successful");

    }

    public void multiSelectColor(){

        // Multi-select dropdown
        Locator colorSelect = page.locator("select#colors"); // Replace with your selector

        // Select multiple values
        colorSelect.selectOption(new String[]{"Red", "Green", "Blue"});
    }




    public void alertExplore() {
        page.onDialog(dialog -> {
            try {
                Thread.sleep(90000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            try {
                Thread.sleep(40000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(dialog.message());
            dialog.accept();
        });
    }
}


