package com.example.tests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import com.example.config.PlaywrightConfig;
import com.example.locators.Locators;
import com.example.pages.PageObject;

@SpringJUnitConfig(classes = {PlaywrightConfig.class, PageObject.class, Locators.class})
public class ApplyButtonTest {
    
    @Autowired
    private PageObject pageObject;
    
    @Test
    public void testApplyButton() {
        pageObject.openPage("https://algosstile.github.io/vue-app/index.html");
        pageObject.clickApplyButton();
        System.out.println("URL: " + pageObject.getCurrentUrl());
    }
}