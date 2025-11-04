// Add this to your existing controller package
package com.sportX.SportX.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class testController {

    @GetMapping("/")
    public String showErrorGuide() {
        return "hello world"; // This will resolve to templates/error-guide.html
    }
}
