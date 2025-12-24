package com.netro.hompage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/news")
public class NewsController {
    
    @Autowired
    private NewsService newsService;
    
    @GetMapping
    public String redirectToNews() {
        return "redirect:/news/news";
    }
    
    @GetMapping("/news")
    public String newsList(Model model) {
        List<News> newsList = newsService.getNewsByType("news");
        model.addAttribute("newsList", newsList);
        model.addAttribute("activeSubMenu", "news");
        return "news/list";
    }
    
    @GetMapping("/blog")
    public String blogList(Model model) {
        List<News> newsList = newsService.getNewsByType("blog");
        model.addAttribute("newsList", newsList);
        model.addAttribute("activeSubMenu", "blog");
        return "news/list";
    }
    
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        News news = newsService.getNewsById(id);
        if (news == null) {
            return "error";
        }
        model.addAttribute("news", news);
        model.addAttribute("activeSubMenu", news.getType());
        
        // 이전글/다음글 추가
        News previousNews = newsService.getPreviousNews(id, news.getType());
        News nextNews = newsService.getNextNews(id, news.getType());
        model.addAttribute("previousNews", previousNews);
        model.addAttribute("nextNews", nextNews);
        
        return "news/detail";
    }
}




