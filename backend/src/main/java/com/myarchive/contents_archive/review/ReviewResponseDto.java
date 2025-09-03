package com.myarchive.contents_archive.review;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReviewResponseDto {
    // 프론트엔드에 보여줄 리뷰 정보들
    private final Long id;
    private final String reviewTitle;
    private final String reviewText;
    private final double rating;
    private final LocalDateTime createdAt;
    private final ContentInfo content; // 콘텐츠 정보는 별도의 클래스로 묶어서 전달

    // Entity를 DTO로 변환하는 생성자
    public ReviewResponseDto(Review review) {
        this.id = review.getId();
        this.reviewTitle = review.getReviewTitle();
        this.reviewText = review.getReviewText();
        this.rating = review.getRating();
        this.createdAt = review.getCreatedAt();
        this.content = new ContentInfo(review.getContent());
    }

    // 리뷰 목록에 포함될 간단한 콘텐츠 정보를 담는 내부 클래스
    @Getter
    private static class ContentInfo {
        private final String title;
        private final String posterUrl;

        public ContentInfo(com.myarchive.contents_archive.content.Content content) {
            this.title = content.getTitle();
            this.posterUrl = content.getPosterUrl();
        }
    }
}