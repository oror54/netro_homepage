package com.netro.hompage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/solution")
public class SolutionController {
    
    @GetMapping("/digital-twin")
    public String digitalTwin() {
        return "solution/digital-twin";
    }
    
    @GetMapping("/ax-ai")
    public String axAi() {
        return "solution/ax-ai";
    }
    
    @GetMapping("/disaster-safety")
    public String disasterSafety() {
        return "solution/disaster-safety";
    }
    
    @GetMapping("/internal-control")
    public String internalControl() {
        return "solution/internal-control";
    }
    
    @GetMapping("/smart-monitoring")
    public String smartMonitoring() {
        return "solution/smart-monitoring";
    }
    
    @GetMapping("/data-platform")
    public String dataPlatform() {
        return "solution/data-platform";
    }
    
    @GetMapping("/ip-camera")
    public String ipCamera() {
        return "solution/ip-camera";
    }
}











