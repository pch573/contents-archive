package com.myarchive.contents_archive.content;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContentService {

    // application-local.properties 파일에 저장된 API 키를 읽어옵니다.
    @Value("${tmdb.api.key}")
    private String tmdbApiKey;

    @Value("${tmdb.api.image-base-url}")
    private String tmdbImageBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<ContentSearchResponseDto> searchByKeyword(String keyword) {
        // TMDB 검색 API의 기본 URL
        String baseUrl = "https://api.themoviedb.org/3/search/movie";

        // URL에 필요한 파라미터(api_key, query, language)를 추가합니다.
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl)
                .queryParam("api_key", tmdbApiKey)
                .queryParam("query", keyword)
                .queryParam("language", "ko-KR"); // 결과를 한국어로 받습니다.

        String url = builder.toUriString();

        // --- 디버깅을 위한 print문 추가 ---
        System.out.println("TMDB 요청 URL: " + url);
        // --- 추가 끝 ---

        try {
            // RestTemplate을 이용해 TMDB API에 GET 요청을 보냅니다.
            String response = restTemplate.getForObject(url, String.class);

            // 받아온 JSON 응답에서 'results' 배열 부분만 추출합니다.
            JsonNode root = objectMapper.readTree(response);
            JsonNode results = root.path("results");

            // Add base URL to poster_path
            for (JsonNode result : results) {
                String posterPath = result.path("poster_path").asText(null);
                if (posterPath != null && !posterPath.isEmpty()) {
                    ((com.fasterxml.jackson.databind.node.ObjectNode) result).put("poster_path", tmdbImageBaseUrl + posterPath);
                }
            }

            List<ContentSearchResponseDto> searchResults = new ArrayList<>();
            for (JsonNode result : results) {
                // 각 검색 결과를 DTO 객체로 변환하여 리스트에 추가합니다.
                searchResults.add(objectMapper.treeToValue(result, ContentSearchResponseDto.class));
            }
            return searchResults;

        } catch (Exception e) {
            // API 호출 중 오류 발생 시 예외 처리
            e.printStackTrace();
            return List.of(); // 빈 리스트 반환
        }
    }
}
