package com.myarchive.contents_archive.content;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Builder  // 빌더 패턴을 사용할 수 있도록 @Builder 어노테이션을 추가합니다.
@AllArgsConstructor // @Builder는 모든 필드를 사용하는 생성자가 필요합니다.
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "contents")
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @Column(name = "api_id", nullable = false)
    private String apiId;

    @Column(name = "source_api", nullable = false)
    private String sourceApi;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "creator")
    private String creator;

    @Column(name = "poster_url")
    private String posterUrl;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    // --- is_adult 필드 추가 ---
    @Column(name = "is_adult")
    private boolean isAdult;
}
