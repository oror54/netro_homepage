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
    
    @GetMapping("/manufacturing-dx")
    public String manufacturingDx() {
        return "solution/manufacturing-dx";
    }
    
    @GetMapping("/ai-data-platform")
    public String aiDataPlatform() {
        return "solution/ai-data-platform";
    }
    
    @GetMapping("/digital-green-sw")
    public String digitalGreenSw() {
        return "solution/digital-green-sw";
    }
    
    @GetMapping("/data-dam")
    public String dataDam() {
        return "solution/data-dam";
    }
    
    @GetMapping("/data-platform")
    public String dataPlatform() {
        return "solution/data-platform";
    }
    
    @GetMapping("/system-integration")
    public String systemIntegration() {
        return "solution/system-integration";
    }
    
    @GetMapping("/subscription-business")
    public String subscriptionBusiness() {
        return "solution/subscription-business";
    }
}












