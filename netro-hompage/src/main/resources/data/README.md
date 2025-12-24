# 더미 데이터 관리

## 파일 위치
- 뉴스 데이터: `src/main/resources/data/news.json`

## 데이터 형식

### news.json 구조
```json
[
  {
    "id": 1,
    "title": "뉴스 제목",
    "imageUrl": "/images/main/sec03_item01.jpg",
    "date": "2025-06-17",
    "content": "뉴스 내용"
  }
]
```

## 데이터 추가/수정 방법

1. `news.json` 파일을 열어서 뉴스 항목을 추가하거나 수정합니다.
2. 날짜 형식: `YYYY-MM-DD` (예: 2025-06-17)
3. 이미지 경로: `/images/`로 시작하는 경로를 사용합니다.
4. 애플리케이션을 재시작하면 변경사항이 반영됩니다.

## 주의사항

- `id`는 고유해야 합니다.
- 날짜는 최신순으로 정렬되어 홈페이지에 표시됩니다.
- 이미지 파일은 `src/main/resources/static/images/` 폴더에 있어야 합니다.










