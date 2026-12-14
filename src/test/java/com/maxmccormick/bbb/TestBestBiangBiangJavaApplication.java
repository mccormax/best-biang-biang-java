package com.maxmccormick.bbb;

import org.springframework.boot.SpringApplication;

/**
 * Runs the app against a throwaway Postgres container, with the {@code conformance} profile (which provides
 * {@code POST /test/reset}): {@code ./mvnw spring-boot:test-run}.
 */
public class TestBestBiangBiangJavaApplication {

    public static void main(String[] args) {
        SpringApplication.from(BestBiangBiangJavaApplication::main)
                .with(TestcontainersConfiguration.class)
                .withAdditionalProfiles("conformance")
                .run(args);
    }
}
