package com.example.demo.pages;


import com.example.demo.Utility.ExtentListener;
import com.example.demo.Utility.Utility;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AutoClose;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.demo.Utility.Utility;

import java.time.Duration;


@Component
public class EmployeeDetailsPage extends Utility{

    @Autowired
    Utility utility;



    private Locator lnkEmployeeList;
    private Locator createNewButton;
    private  Locator  employeeName;
    private Locator buttonCreateEmployee;
    private  Locator salary;
    private  Locator email;
    private Locator duration;
    private Locator empnameAssert;



    public EmployeeDetailsPage(Page page) {
        lnkEmployeeList=page.getByText("Employee List");
        createNewButton=page.locator(".btn.btn-primary");
        employeeName= page.locator("#Name");
        buttonCreateEmployee= page.locator("input[value='Create']");
        salary= page.locator("#Salary");
        email=page.locator("#Email");
        duration=page.locator("#DurationWorked");
        empnameAssert=page.locator("tbody tr:nth-child(9) td:nth-child(1)");

    }

    public void clickEmployeeList() {
        lnkEmployeeList.click();
        ExtentListener.getExtent().info("Employee List link clicked: ");
    }

    public void createNew() {
        createNewButton.click();
        ExtentListener.getExtent().info("Create New Button clicked: ");
    }

    public void enterUsername(String username) {
        Utility.typeText(employeeName, username);
        ExtentListener.getExtent().info("UserName entered: ");
    }

    public void enterEmail(String Email) {
        Utility.typeText(email, Email);
        ExtentListener.getExtent().info("Email entered: ");
    }

    public void enterSalary(String Salary) {
        Utility.typeText(salary, Salary);
        ExtentListener.getExtent().info("Salary entered: ");
    }

    public void clickCreateEmployee(){
        buttonCreateEmployee.click();
        ExtentListener.getExtent().info("Employee Button clicked: ");
    }

    public void enterDurationHours(String Duration){
        Utility.typeText(duration, Duration);
        ExtentListener.getExtent().info("Duration Entered clicked: ");
    }

    public String empNameAssertText(){
        return empnameAssert.innerText();
    }
}
