package com.netro.hompage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class IndexController {
    
    @Autowired
    private NewsService newsService;
    
    @GetMapping("/")
    public String index(Model model) {
        // 최신 뉴스 타입만 5개 가져오기
        List<News> latestNews = newsService.getLatestNewsByType("news", 10);
        model.addAttribute("latestNews", latestNews);
        return "home/index";
    }
}
