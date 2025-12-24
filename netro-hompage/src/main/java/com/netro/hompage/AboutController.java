package com.netro.hompage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/about")
public class AboutController {
    
    @GetMapping("/company")
    public String company() {
        return "about/company";
    }
    
    @GetMapping("/ceo")
    public String ceo() {
        return "about/ceo";
    }
    
    @GetMapping("/history")
    public String history() {
        return "about/history";
    }
    
    @GetMapping("/awards")
    public String awards() {
        return "about/awards";
    }
}













