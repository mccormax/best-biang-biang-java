package com.maxmccormick.bbb;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/** A throwaway Postgres for tests and {@code spring-boot:test-run}; Boot builds the DataSource from it. */
@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        // Same major version as compose.yaml and the bunny pod.
        return new PostgreSQLContainer(DockerImageName.parse("postgres:18"));
    }
}
