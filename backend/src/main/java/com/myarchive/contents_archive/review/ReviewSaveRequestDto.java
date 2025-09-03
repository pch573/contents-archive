package com.myarchive.contents_archive.review;

import com.myarchive.contents_archive.content.Content;
import com.myarchive.contents_archive.user.User;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ReviewSaveRequestDto {
    // 리뷰를 저장하기 위해 프론트엔드에서 받아야 할 정보들

    // 콘텐츠 정보
    private Long tmdbId;
    private String type;
    private String title;
    private String posterUrl;
    private String releaseDate;
    private boolean isAdult; // isAdult 필드 추가

    // 리뷰 정보
    private String reviewTitle;
    private String reviewText;
    private double rating;
    private boolean isSpoiler;
    private boolean isPublic;

    // DTO를 실제 데이터베이스에 저장될 Entity로 변환하는 메서드
    public Review toEntity(User user, Content content) {
        return Review.builder()
                .user(user)
                .content(content)
                .reviewTitle(this.reviewTitle)
                .reviewText(this.reviewText)
                .rating(this.rating)
                .isSpoiler(this.isSpoiler)
                .isPublic(this.isPublic)
                .build();
    }
}
