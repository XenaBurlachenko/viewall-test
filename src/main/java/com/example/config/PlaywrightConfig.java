package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

@Configuration
public class PlaywrightConfig {
    
    @Bean
    public Page page() {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch();
        return browser.newPage();
    }
}
