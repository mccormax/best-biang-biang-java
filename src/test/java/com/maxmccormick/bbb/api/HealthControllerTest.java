package com.maxmccormick.bbb.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@WebMvcTest(HealthController.class)
class HealthControllerTest {

    @Autowired
    MockMvcTester mvc;

    @Test
    void respondsNoContentWithEmptyBody() {
        assertThat(mvc.get().uri("/api/health"))
                .hasStatus(HttpStatus.NO_CONTENT)
                .bodyText().isEmpty();
    }
}
