package com.maxmccormick.bbb;

import com.maxmccormick.bbb.api.HealthController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

/** Uses HealthController as a stand-in for any controller in the api package. */
@WebMvcTest(HealthController.class)
class WebConfigTest {

    @Autowired
    MockMvcTester mvc;

    @Test
    void apiControllersAreServedUnderApiPrefix() {
        assertThat(mvc.get().uri("/api/health")).hasStatus(HttpStatus.NO_CONTENT);
        assertThat(mvc.get().uri("/health")).hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    void apiResponsesAreNotStored() {
        assertThat(mvc.get().uri("/api/health")).hasHeader(HttpHeaders.CACHE_CONTROL, "no-store");
    }

    @Test
    void otherResponsesHaveNoCacheControl() {
        assertThat(mvc.get().uri("/health")).doesNotContainHeader(HttpHeaders.CACHE_CONTROL);
    }
}
