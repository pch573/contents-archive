package com.myarchive.contents_archive.content;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// TMDB API의 응답 JSON을 Java 객체로 변환하기 위한 DTO입니다.
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter // RestTemplate이 JSON을 객체로 변환할 때 필요합니다.
@NoArgsConstructor
public class ContentSearchResponseDto {

    // TMDB API 응답의 필드명과 Java 필드명을 매핑합니다.
    @JsonProperty("id")
    private Long tmdbId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("name")
    private String name;

    @JsonProperty("poster_path")
    private String posterPath;

    @JsonProperty("release_date")
    private String releaseDate;

    @JsonProperty("first_air_date")
    private String firstAirDate;

    // --- adult 필드 추가 ---
    @JsonProperty("adult")
    private boolean adult;

    public String getTitle() {
        return title != null ? title : name;
    }

    public String getReleaseDate() {
        return releaseDate != null ? releaseDate : firstAirDate;
    }

    // poster_path는 파일 경로만 오므로, 전체 URL을 만들어주는 편의 메서드
    public String getPosterUrl() {
        if (posterPath != null && !posterPath.isEmpty()) {
            return "https://image.tmdb.org/t/p/w500" + posterPath;
        }
        return null; // 포스터가 없는 경우
    }
}
