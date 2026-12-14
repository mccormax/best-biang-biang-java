package com.maxmccormick.bbb.conformance;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Test hook for the BBB conformance suite, which calls it before every test. Lives in test sources, so it only exists
 * when the app runs from the test classpath ({@code spring-boot:test-run}), and only under {@code conformance}, the one
 * profile that allows Flyway to clean.
 */
@RestController
@Profile("conformance")
@RequestMapping("/test")
class ResetController {

    private final Flyway flyway;

    ResetController(Flyway flyway) {
        this.flyway = flyway;
    }

    /** Drops everything in the schema, then re-runs the schema and seed migrations. */
    @PostMapping("/reset")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void reset() {
        flyway.clean();
        flyway.migrate();
    }
}
