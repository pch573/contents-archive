package com.myarchive.contents_archive.review;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") // 이 주소에서 오는 요청을 허용합니다.
@RestController // 이 클래스가 REST API를 처리하는 컨트롤러임을 나타냅니다. 메서드의 반환값은 자동으로 JSON으로 변환됩니다.
@RequiredArgsConstructor
@RequestMapping("/api/reviews") // 이 컨트롤러의 모든 API는 '/api/reviews' 라는 주소로 시작합니다.
public class ReviewController {
    private final ReviewService reviewService; // '총괄 셰프(Service)'를 주입받습니다.

    /**
     * 새로운 리뷰를 저장하는 API
     */
    @PostMapping // HTTP POST 요청을 처리합니다. 주소: POST /api/reviews
    public ResponseEntity<Long> save(
            @RequestPart("requestDto") ReviewSaveRequestDto requestDto,
            @RequestPart(value = "imageFile", required = false)MultipartFile imageFile) {

        Long savedReviewId = reviewService.save(requestDto, imageFile);

        // ResponseEntity: HTTP 응답을 더 세밀하게 제어하기 위한 클래스입니다.
        // 여기서는 "성공적으로 생성되었다"는 의미의 201 Created 상태 코드와 함께,
        // 생성된 리뷰의 ID를 응답 본문에 담아 반환합니다.
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReviewId);
    }

    /**
     * 내가 작성한 모든 리뷰를 조회하는 API
     */
    @GetMapping("/me") // HTTP GET 요청을 처리합니다. 주소: GET /api/reviews/me
    public ResponseEntity<List<ReviewResponseDto>> findMyReviews() {
        // Phase 1에서는 테스트를 위해 사용자 ID를 1로 고정합니다.
        Long testUserId = 1L;
        List<ReviewResponseDto> myReviews = reviewService.findMyReviews(testUserId);

        // "요청이 성공했다"는 의미의 200 OK 상태 코드와 함께,
        // 리뷰 목록을 응답 본문에 담아 반환합니다.
        return ResponseEntity.ok(myReviews);
    }

    @PutMapping("/{reviewId}") // 주소: PUT /api/reviews/{수정할 리뷰 ID}
    public ResponseEntity<Long> update(@PathVariable Long reviewId, @RequestBody ReviewUpdateRequestDto requestDto) {
        Long updatedReviewId = reviewService.update(reviewId, requestDto);
        return ResponseEntity.ok(updatedReviewId);
    }

    @DeleteMapping("/{reviewId}") // 주소: DELETE /api/reviews/{삭제할 리뷰 ID}
    public ResponseEntity<Void> delete(@PathVariable Long reviewId) {
        reviewService.delete(reviewId);
        return ResponseEntity.ok().build(); // 성공 시 내용 없이 200 OK 응답
    }
}
