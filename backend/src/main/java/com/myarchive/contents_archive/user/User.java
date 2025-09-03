package com.myarchive.contents_archive.user;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity         // 이 클래스가 데이터베이스 테이블과 매핑되는 엔티티 클래스임을 나타냅니다.
@Getter         // Lombok: 모든 필드에 대한 getter 메서드를 자동으로 생성해줍니다.
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Lombok: 파라미터가 없는 기본 생성자를 생성합니다. (JPA는 기본 생성자가 필요합니다)
@Table(name = "users")// 데이터베이스의 'users' 테이블과 연결됩니다.
public class User {

    @Id // 이 필드가 테이블의 기본 키(Primary Key)임을 나타냅니다.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 기본 키 값을 데이터베이스가 자동으로 생성(AUTO_INCREMENT)하도록 설정합니다.
    @Column(name = "id", updatable = false)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "nickname", nullable = false, unique = true)
    private String nickname;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(name = "is_profile_public")
    private boolean isProfilePublic = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
