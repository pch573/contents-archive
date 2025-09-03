package com.myarchive.contents_archive.review;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // 'findAllByUserId' -> 'WHERE user_id = ?'
    // 특정 사용자가 작성한 모든 리뷰를 찾아올 때 사용합니다.
    List<Review> findAllByUserId(Long userId);
}
