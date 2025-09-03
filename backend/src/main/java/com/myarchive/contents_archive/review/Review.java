package com.myarchive.contents_archive.review;

import com.myarchive.contents_archive.content.Content;
import com.myarchive.contents_archive.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@Builder // 빌더 패턴을 사용할 수 있도록 @Builder 어노테이션을 추가합니다.
@AllArgsConstructor // @Builder는 모든 필드를 사용하는 생성자가 필요합니다.
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class) // Auditing 기능을 이 엔티티에 적용합니다.
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    // 다른 테이블과 관계 설정

    @ManyToOne(fetch =FetchType.LAZY) // Review(N) : User(1) 관계. 여러 리뷰는 한 명의 사용자에 의해 작성될 수 있습니다.
    @JoinColumn(name = "user_id") // reiews 테이블의 user_id 컬럼을 통해 users 테이블과 연결됩니다.
    private User user;

    // --- IDE 인식을 위한 수동 Getter 추가 ---
    // ReviewResponseDto에서 사용하는 필드들의 Getter를 직접 작성해줍니다.

    @ManyToOne(fetch = FetchType.LAZY) // Review(N) : Content(1) 관계. 여러 리뷰는 하나의 콘텐츠에 대해 작성될 수 있습니다.
    @JoinColumn(name = "content_id")   // reviews 테이블의 content_id 컬럼을 통해 contents 테이블과 연결됩니다.
    private Content content;

    // --- ------------------------------------ ---

    @Column(name = "review_title", nullable = false)
    private String reviewTitle;

    @Column(name = "review_text", columnDefinition = "TEXT") // 긴 텍스트를 위한 설정
    private String reviewText;

    @Column(name = "rating", nullable = false)
    private double rating;

    @Column(name = "is_spoiler")
    private boolean isSpoiler = false;

    @Column(name = "is_public")
    private boolean isPublic = true;

    // --- 시간 자동 기록 필드 수정 ---
    @CreatedDate // 엔티티가 처음 저장될 때의 시간을 자동으로 저장합니다.
    @Column(name = "created_at", updatable = false) // 생성 시간은 업데이트되지 않도록 설정
    private LocalDateTime createdAt;

    @LastModifiedDate // 엔티티가 수정될 때마다 시간을 자동으로 갱신합니다.
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public void update(ReviewUpdateRequestDto requestDto) {
        this.reviewTitle = requestDto.getReviewTitle();
        this.reviewText = requestDto.getReviewText();
        this.rating = requestDto.getRating();
        this.isSpoiler = requestDto.isSpoiler();
        this.isPublic = requestDto.isPublic();
    }
}
