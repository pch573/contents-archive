package com.myarchive.contents_archive.review;


import com.myarchive.contents_archive.content.Content;
import com.myarchive.contents_archive.content.ContentRepository;
import com.myarchive.contents_archive.user.User;
import com.myarchive.contents_archive.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service // 이 클래스가 비즈니스 로직을 담당하는 서비스 계층임을 나타냅니다.
@RequiredArgsConstructor // final 필드에 대한 생성자를 자동으로 만들어주는 Lombok 어노테이션입니다.
public class ReviewService {

    // 필요한 '주방 도구(Repository)'들을 주입받습니다.
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ContentRepository contentRepository;
    // private final FileUploadService fileUploadService; // TODO: 파일 업로드 서비스 주입

    @Transactional // 이 메서드 내의 모든 DB 작업이 하나의 트랜잭션으로 처리되도록 보장합니다.
    public Long save(ReviewSaveRequestDto requestDto, MultipartFile imageFile) {
        // 1. 작성자 정보 가져오기 (Phase 1에서는 테스트를 위해 ID가 1인 사용자를 하드코딩합니다)
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다. id=" + 1L));

        // 2. 콘텐츠 정보 확인 및 저장
        // TMDB ID를 기준으로 이미 우리 DB에 저장된 콘텐츠인지 확인합니다.
        Content content = contentRepository.findBySourceApiAndApiId("tmdb", String.valueOf(requestDto.getTmdbId()))
                .orElseGet(() -> {
                    String posterUrl = requestDto.getPosterUrl(); // TMDB의 포스터 URL을 기본값으로 사용

                    // 직접 입력 시 이미지 파일이 있다면 업로드하고 URL을 덮어쓴다.
                    if (imageFile != null && !imageFile.isEmpty()) {
                        // posterUrl = fileUploadService.upload(imageFile); // TODO: 파일 업로드 로직 구현
                    }

                    String releaseDateStr = requestDto.getReleaseDate();
                    LocalDate releaseDate = (releaseDateStr != null && !releaseDateStr.isEmpty())
                            ? LocalDate.parse(releaseDateStr)
                            : null;

                    return contentRepository.save(Content.builder()
                            .apiId(String.valueOf(requestDto.getTmdbId()))
                            .sourceApi("tmdb")
                            .type(requestDto.getType())
                            .title(requestDto.getTitle())
                            .posterUrl(requestDto.getPosterUrl())
                            .releaseDate(releaseDate) // 안전하게 변환된 값 사용
                            .isAdult(requestDto.isAdult()) // isAdult 정보 저장 로직 추가
                            .build());
                });

        // 3. DTO를 Entity로 변환하여 리뷰 저장
        Review savedReview = reviewRepository.save(requestDto.toEntity(user, content));
        return savedReview.getId();
    }

    @Transactional
    public Long update(Long reviewId, ReviewUpdateRequestDto requestDto) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("해당 리뷰를 찾을 수 없습니다. id=" + reviewId));

        // TODO: 현재 로그인한 사용자가 리뷰 작성자인지 확인하는 보안 로직 추가 필요

        // Review 엔티티에 만든 update 메서드를 호출하여 값 변경
        review.update(requestDto);

        return reviewId;
    }

    @Transactional
    public void delete(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("해당 리뷰를 찾을 수 없습니다. id=" + reviewId));

        // TODO: 현재 로그인한 사용자가 리뷰 작성자인지 확인하는 보안 로직 추가 필요

        reviewRepository.delete(review);
    }

    @Transactional(readOnly = true) // 읽기 전용 트랜잭션으로, 조회 성능이 향상됩니다.
    public List<ReviewResponseDto> findMyReviews(Long userId) {
        // 1. 특정 사용자가 작성한 모든 리뷰를 DB에서 조회합니다.
        List<Review> myReviews = reviewRepository.findAllByUserId(userId);

        // 2. 조회된 Entity 목록을 DTO 목록으로 변환하여 반환합니다.
        return myReviews.stream()
                .map(ReviewResponseDto::new) // 각 Review 객체를 ReviewResponseDto 객체로 변환
                .collect(Collectors.toList());
    }
}
