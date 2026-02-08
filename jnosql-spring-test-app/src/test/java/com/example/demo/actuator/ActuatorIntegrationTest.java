package com.example.demo.actuator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("Actuator Endpoints Integration Tests")
class ActuatorIntegrationTest {

    @LocalServerPort
    private int port;

    private final TestRestTemplate restTemplate = new TestRestTemplate();

    @Test
    @DisplayName("Should access actuator health endpoint")
    void shouldAccessHealthEndpoint() {
        String url = "http://localhost:" + port + "/actuator/health";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).containsKey("status");
        assertThat(response.getBody().get("status")).isEqualTo("UP");
        assertThat(response.getBody()).containsKey("components");
    }

    @Test
    @DisplayName("Should access actuator info endpoint")
    void shouldAccessInfoEndpoint() {
        String url = "http://localhost:" + port + "/actuator/info";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    @DisplayName("Should access actuator metrics endpoint")
    void shouldAccessMetricsEndpoint() {
        String url = "http://localhost:" + port + "/actuator/metrics";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).containsKey("names");
    }

    @Test
    @DisplayName("Health endpoint should show disk space details")
    void healthEndpointShouldShowDiskSpaceDetails() {
        String url = "http://localhost:" + port + "/actuator/health";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getBody()).isNotNull();
        Map<String, Object> components = (Map<String, Object>) response.getBody().get("components");
        assertThat(components).containsKey("diskSpace");
        
        Map<String, Object> diskSpace = (Map<String, Object>) components.get("diskSpace");
        assertThat(diskSpace.get("status")).isEqualTo("UP");
        assertThat(diskSpace).containsKey("details");
    }

    @Test
    @DisplayName("Health endpoint should show liveness state")
    void healthEndpointShouldShowLivenessState() {
        String url = "http://localhost:" + port + "/actuator/health";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getBody()).isNotNull();
        Map<String, Object> components = (Map<String, Object>) response.getBody().get("components");
        assertThat(components).containsKey("livenessState");
        
        Map<String, Object> liveness = (Map<String, Object>) components.get("livenessState");
        assertThat(liveness.get("status")).isEqualTo("UP");
    }

    @Test
    @DisplayName("Health endpoint should show readiness state")
    void healthEndpointShouldShowReadinessState() {
        String url = "http://localhost:" + port + "/actuator/health";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        
        assertThat(response.getBody()).isNotNull();
        Map<String, Object> components = (Map<String, Object>) response.getBody().get("components");
        assertThat(components).containsKey("readinessState");
        
        Map<String, Object> readiness = (Map<String, Object>) components.get("readinessState");
        assertThat(readiness.get("status")).isEqualTo("UP");
    }
}
