package com.myarchive.contents_archive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing // JPA Auditing 기능을 활성화합니다.
@SpringBootApplication
public class ContentsArchiveApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContentsArchiveApplication.class, args);
	}

}
