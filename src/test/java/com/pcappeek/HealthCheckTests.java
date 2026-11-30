package com.pcappeek;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HealthCheckTests {
    
    @Autowired 
    private TestRestTemplate rest;
    @Test
    void healthCheck200() {
        ResponseEntity<String> res = rest.getForEntity("/health", String.class);
        assertThat(res.getStatusCode().value()).isEqualTo(200);
    }
}