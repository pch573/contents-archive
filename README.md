# 🎬 나만의 콘텐츠 아카이브 (My Contents Archive)

영화, 드라마 등 감상한 콘텐츠의 리뷰와 평점을 기록하고, 이를 갤러리 형태로 모아보는 개인 아카이브 서비스입니다. 개인적인 감상 기록을 체계적으로 관리하고, 장기적으로는 다른 사용자들과 공유하는 소셜 커뮤니티로 발전시키는 것을 목표로 합니다.

<br>

## ✨ 주요 기능

- **나만의 리뷰 갤러리**
    - 작성한 모든 리뷰를 카드 형태의 갤러리 뷰로 한눈에 모아볼 수 있습니다.
    - [여기에 리뷰 갤러리 화면 GIF 또는 스크린샷 추가]
- **리뷰 작성 및 콘텐츠 관리**
    - **외부 API 연동 검색**: TMDB API를 이용해 리뷰를 작성할 콘텐츠를 스마트하게 검색합니다.
    - **콘텐츠 직접 입력**: 검색 결과가 없을 경우, 사용자가 직접 콘텐츠 제목, 개봉 연도, 포스터 이미지를 등록할 수 있습니다.
    - **이미지 파일 업로드**: 직접 콘텐츠 등록 시, 로컬 컴퓨터의 이미지 파일을 포스터로 업로드할 수 있습니다.
    - [여기에 리뷰 작성 (검색 -> 직접입력 -> 이미지 업로드) 과정 GIF 또는 스크린샷 추가]
- **리뷰 수정 및 삭제 (CRUD)**
    - 작성한 리뷰의 제목, 내용, 평점 등을 자유롭게 수정할 수 있습니다.
    - 불필요한 리뷰는 간단하게 삭제할 수 있습니다.
    - [여기에 리뷰 수정/삭제 기능 GIF 또는 스크린샷 추가]

<br>

## 🛠️ 기술 스택

| 구분 | 기술 |
| --- | --- |
| **Backend** | `Java`, `Spring Boot`, `Spring Data JPA` (Hibernate) |
| **Frontend** | `React`, `JavaScript`, `Axios` |
| **Database** | `H2` (개발용), `MySQL` (운영용) |
| **Storage** | 로컬 파일 시스템 (향후 AWS S3로 확장 고려) |

<br>

## 📋 API 명세

| Method | Endpoint | 설명 |
| --- | --- | --- |
| `GET` | `/api/contents/search` | 키워드로 외부(TMDB) 콘텐츠를 검색합니다. |
| `GET` | `/api/reviews/me` | 내가 작성한 모든 리뷰 목록을 조회합니다. |
| `POST` | `/api/reviews` | 새 리뷰를 저장합니다. (이미지 파일 포함 가능) |
| `PUT` | `/api/reviews/{reviewId}` | 특정 ID의 리뷰를 수정합니다. |
| `DELETE` | `/api/reviews/{reviewId}` | 특정 ID의 리뷰를 삭제합니다. |

<br>

## 📦 DB 스키마 (ERD)

프로젝트는 크게 `User`, `Content`, `Review` 세 가지 핵심 엔티티로 구성됩니다.

- 하나의 `User`는 여러 `Review`를 작성할 수 있습니다. (1:N)
- 하나의 `Content`는 여러 `Review`에 해당할 수 있습니다. (1:N)

[여기에 ERD 이미지 추가 (e.g., [draw.io](http://draw.io/), ERDCloud 등으로 제작)]

<br>

## 🚀 설치 및 실행 방법

### Backend (Spring Boot)

1. 프로젝트를 클론합니다.
    
    ```bash
    git clone [저장소 URL]
    cd [프로젝트 폴더]/backend
    
    ```
    
2. `src/main/resources/` 경로에 `application-local.properties` 파일을 생성하고 아래 내용을 채워주세요.
    
    ```
    # TMDB API 설정
    tmdb.api.key=[발급받은 TMDB API 키]
    tmdb.api.image-base-url=[<https://image.tmdb.org/t/p/w500>](<https://image.tmdb.org/t/p/w500>)
    
    # 파일 업로드 경로 설정 (Windows 예시)
    file.upload-dir=C:/uploads/
    
    ```
    
3. 프로젝트를 실행합니다. (IntelliJ 또는 IDE의 실행 기능 사용)

### Frontend (React)

1. 프론트엔드 프로젝트 폴더로 이동합니다.
    
    ```bash
    cd [프로젝트 폴더]/frontend/conArchive_front
    
    ```
    
2. 의존성을 설치합니다.
    
    ```bash
    npm install
    
    ```
    
3. 개발 서버를 실행합니다.
    
    ```bash
    npm run dev
    
    ```
    
4. 브라우저에서 `http://localhost:5173`으로 접속합니다.