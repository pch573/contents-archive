package com.myarchive.contents_archive.content;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContentRepository extends JpaRepository<Content, Long> {

    // 'findBySourceApiAndApiId' -> 'WHERE source_api = ? AND api_id = ?'
    // 외부 API에서 가져온 콘텐츠가 이미 우리 DB에 저장되어 있는지 확인할 때 사용합니다.
    Optional<Content> findBySourceApiAndApiId(String sourceApi, String apiId);
}
