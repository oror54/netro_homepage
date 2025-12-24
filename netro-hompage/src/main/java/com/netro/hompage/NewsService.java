package com.netro.hompage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NewsService {
    
    private List<News> newsList;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostConstruct
    public void initializeNews() {
        try {
            // JSON 파일에서 더미 데이터 로드
            ClassPathResource resource = new ClassPathResource("data/news.json");
            InputStream inputStream = resource.getInputStream();
            
            List<NewsData> newsDataList = objectMapper.readValue(inputStream, new TypeReference<List<NewsData>>() {});
            
            // 날짜 순으로 정렬 (최신순)
            newsDataList.sort((a, b) -> {
                LocalDate dateA = LocalDate.parse(a.getDate());
                LocalDate dateB = LocalDate.parse(b.getDate());
                return dateB.compareTo(dateA); // 내림차순 (최신이 먼저)
            });
            
            // 날짜 순으로 정렬된 데이터에 자동으로 ID 할당 (1부터 시작)
            this.newsList = new ArrayList<>();
            for (int i = 0; i < newsDataList.size(); i++) {
                NewsData data = newsDataList.get(i);
                String type = data.getType();
                if (type == null || type.isEmpty()) {
                    // 타입이 없으면 제목으로 판단
                    type = (data.getTitle() != null && data.getTitle().contains("[NEWS]")) ? "news" : "blog";
                }
                // 자동으로 ID 할당 (최신 날짜가 1번)
                Long autoId = (long) (i + 1);
                this.newsList.add(new News(
                    autoId,
                    data.getTitle(),
                    data.getImageUrl(),
                    LocalDate.parse(data.getDate()),
                    data.getContent(),
                    type
                ));
            }
                
        } catch (IOException e) {
            // JSON 파일 로드 실패 시 빈 리스트로 초기화
            System.err.println("뉴스 데이터 파일을 로드할 수 없습니다: " + e.getMessage());
            this.newsList = new ArrayList<>();
        }
    }
    
    // JSON 파싱을 위한 내부 클래스
    // id 필드는 선택적 (있으면 사용, 없으면 자동 생성)
    // Jackson이 리플렉션으로 setter/getter를 사용하므로 @SuppressWarnings 추가
    @SuppressWarnings("unused")
    private static class NewsData {
        private Long id;
        private String title;
        private String imageUrl;
        private String date;
        private String content;
        private String type;

        // 기본 생성자 (Jackson이 필요로 함)
        public NewsData() {
        }

        // Getter 메서드들
        public Long getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public String getDate() {
            return date;
        }

        public String getContent() {
            return content;
        }

        public String getType() {
            return type;
        }

        // Setter 메서드들 (Jackson이 리플렉션으로 사용)
        public void setId(Long id) {
            this.id = id;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    public List<News> getAllNews() {
        return new ArrayList<>(newsList);
    }

    public List<News> getLatestNews(int limit) {
        return newsList.stream()
            .sorted(Comparator.comparing(News::getDate).reversed())
            .limit(limit)
            .collect(Collectors.toList());
    }

    public News getNewsById(Long id) {
        return newsList.stream()
            .filter(news -> news.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<News> getNewsByType(String type) {
        return newsList.stream()
            .filter(news -> type.equals(news.getType()))
            .sorted(Comparator.comparing(News::getDate).reversed())
            .collect(Collectors.toList());
    }

    public List<News> getLatestNewsByType(String type, int limit) {
        return newsList.stream()
            .filter(news -> type.equals(news.getType()))
            .sorted(Comparator.comparing(News::getDate).reversed())
            .limit(limit)
            .collect(Collectors.toList());
    }

    public News getPreviousNews(Long currentId, String type) {
        News currentNews = getNewsById(currentId);
        if (currentNews == null) {
            return null;
        }
        
        List<News> sameTypeNews = getNewsByType(type);
        int currentIndex = -1;
        for (int i = 0; i < sameTypeNews.size(); i++) {
            if (sameTypeNews.get(i).getId().equals(currentId)) {
                currentIndex = i;
                break;
            }
        }
        
        // 다음 인덱스가 있으면 반환 (날짜가 더 오래된 것, 리스트에서 더 아래쪽)
        if (currentIndex >= 0 && currentIndex < sameTypeNews.size() - 1) {
            return sameTypeNews.get(currentIndex + 1);
        }
        return null;
    }

    public News getNextNews(Long currentId, String type) {
        News currentNews = getNewsById(currentId);
        if (currentNews == null) {
            return null;
        }
        
        List<News> sameTypeNews = getNewsByType(type);
        int currentIndex = -1;
        for (int i = 0; i < sameTypeNews.size(); i++) {
            if (sameTypeNews.get(i).getId().equals(currentId)) {
                currentIndex = i;
                break;
            }
        }
        
        // 이전 인덱스가 있으면 반환 (날짜가 더 최신인 것, 리스트에서 더 위쪽)
        if (currentIndex > 0) {
            return sameTypeNews.get(currentIndex - 1);
        }
        return null;
    }
}
