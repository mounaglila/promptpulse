
package com.novastack.promptpulse.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "engineers";
    }

    @GetMapping("/engineers")
    public String engineers() {
        return "engineers";
    }
}
