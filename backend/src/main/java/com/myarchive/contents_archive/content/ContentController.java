package com.myarchive.contents_archive.content;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") // 이 주소에서 오는 요청을 허용합니다.
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contents")
public class ContentController {

    private final ContentService contentService;

    /**
     * 키워드로 콘텐츠를 검색하는 API
     */
    @GetMapping("/search") // 주소: GET /api/contents/search?query=...
    public ResponseEntity<List<ContentSearchResponseDto>> searchContents(@RequestParam String query) {
        // @RequestParam: URL의 쿼리 파라미터(?query=...) 값을 가져옵니다.
        List<ContentSearchResponseDto> results = contentService.searchByKeyword(query);
        return ResponseEntity.ok(results);
    }
}
