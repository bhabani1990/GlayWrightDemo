package com.example.demo.pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.springframework.stereotype.Component;

@Component
public class HomePage {


    private Page page;
    private Locator lnkLogin;
    private Locator lnkEmployeeList;

    public HomePage(Page page) {
        this.page = page;
        lnkLogin = page.locator("text=Login");
        lnkEmployeeList = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Employee List"));

    }


    public void clickLogin() {
        //lnkLogin.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(60000));
        lnkLogin.click();
    }

    public void clickEmployeeList() {
        lnkEmployeeList.click();
    }

    }

