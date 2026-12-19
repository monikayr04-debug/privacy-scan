
package com.privacyscan.privacy_scan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/welcome")
    public String home() {
        return "Welcome to PrivacyScan - Smart Sensitive Information Detector!";
    }
}
