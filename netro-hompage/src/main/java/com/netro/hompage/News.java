package com.netro.hompage;

import java.time.LocalDate;

public class News {
    private Long id;
    private String title;
    private String imageUrl;
    private LocalDate date;
    private String content;
    private String type; // "news" or "blog"

    public News() {
    }

    public News(Long id, String title, String imageUrl, LocalDate date, String content) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.date = date;
        this.content = content;
        // 제목에 [NEWS]가 포함되어 있으면 뉴스, 아니면 블로그
        this.type = (title != null && title.contains("[NEWS]")) ? "news" : "blog";
    }

    public News(Long id, String title, String imageUrl, LocalDate date, String content, String type) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.date = date;
        this.content = content;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getFormattedDate() {
        if (date == null) {
            return "";
        }
        return date.toString().replace("-", ".");
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}









