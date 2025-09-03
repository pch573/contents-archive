package com.myarchive.contents_archive.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class FileUploadService {
    @Value("${file.upload-dir}")
    private String uploadDir;

    public String upload(MultipartFile multipartFile) {
        if (multipartFile.isEmpty()) {
            return null;
        }

        // 1. 원본 파일 이름 가져오기
        String originalFilename = multipartFile.getOriginalFilename();
        // 2. 고유한 파일 이름 생성 (UUID 사용)
        String storedFilename = UUID.randomUUID().toString() + "_" + originalFilename;
        // 3. 저장할 전체 경로 설정
        String fullPath = uploadDir + storedFilename;

        try {
            // 4. 파일을 지정된 경로에 저장
            multipartFile.transferTo(new File(fullPath));
        } catch (IOException e) {
            // 파일 저장 중 에러 발생 시 예외 처리
            // (실제 프로젝트에서는 로깅 및 구체적인 예외 처리가 필요)
            throw new RuntimeException("파일을 저장하는 데 실패했습니다.", e);
        }

        // 5. 웹에서 접근 가능한 URL 반환 (예: /images/고유한이름.jpg)
        return "/images/" + storedFilename;
    }
}
