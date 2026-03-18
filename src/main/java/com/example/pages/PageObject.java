package com.example.pages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.locators.Locators;
import com.microsoft.playwright.Page;

@Component
public class PageObject {
    
    @Autowired
    private Page page;
    
    @Autowired
    private Locators locators;
    
    public void openPage(String url) {
        page.navigate(url);
    }
    
    public void clickApplyButton() {
        page.locator(locators.applyButton).click();
    }
    
    public String getCurrentUrl() {
        return page.url();
    }
}
