package com.myarchive.contents_archive.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository를 상속받습니다. <관리할 엔티티, ID타입>
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA가 메서드 이름을 분석하여 자동으로 쿼리를 만들어줍니다.
    // 'findByUsername' -> 'WHERE username =?' 이라는 SQL을 자동으로 생성합니다.
    Optional<User> findByUsername(String username);
}
