package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Integration tests for the Application endpoints.
 * Uses Spring Boot's TestRestTemplate and AssertJ assertions.
 * Tests run with a random port and full Spring context.
 * 
 * Note: In Spring Boot 4.0, TestRestTemplate needs to be manually instantiated
 * or we can inject RestClient.Builder instead.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("Application Integration Tests")
class ApplicationIntegrationTest {

    @LocalServerPort
    private int port;

    private final TestRestTemplate restTemplate = new TestRestTemplate();

    @Test
    @DisplayName("Should return 'Hello World!' when GET / is called")
    void shouldReturnHelloWorld() {
        // Given
        String url = "http://localhost:" + port + "/";

        // When
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode())
                .as("HTTP status should be 200 OK")
                .isEqualTo(HttpStatus.OK);
        assertThat(response.getBody())
                .as("Response body should contain 'Hello World!'")
                .isNotNull()
                .isEqualTo("Hello World! Visit /actuator for monitoring endpoints.");
    }

    @Test
    @DisplayName("Should have correct content type for GET /")
    void shouldHaveCorrectContentType() {
        // Given
        String url = "http://localhost:" + port + "/";

        // When
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // Then
        assertThat(response.getHeaders().getContentType())
                .as("Content-Type should be text/plain")
                .isNotNull()
                .hasToString("text/plain;charset=UTF-8");
    }

    @Test
    @DisplayName("Should return non-empty response body")
    void shouldReturnNonEmptyResponseBody() {
        // Given
        String url = "http://localhost:" + port + "/";

        // When
        String body = restTemplate.getForObject(url, String.class);

        // Then
        assertThat(body)
                .as("Response body should not be null or empty")
                .isNotNull()
                .isNotEmpty()
                .isNotBlank();
    }

    @Test
    @DisplayName("Should have expected response length")
    void shouldHaveExpectedResponseLength() {
        // Given
        String url = "http://localhost:" + port + "/";
        String expectedMessage = "Hello World! Visit /actuator for monitoring endpoints.";

        // When
        String body = restTemplate.getForObject(url, String.class);

        // Then
        assertThat(body)
                .as("Response body length should match expected message")
                .hasSize(expectedMessage.length())
                .isEqualTo(expectedMessage);
    }

    @Test
    @DisplayName("Should contain specific text in response")
    void shouldContainSpecificTextInResponse() {
        // Given
        String url = "http://localhost:" + port + "/";

        // When
        String body = restTemplate.getForObject(url, String.class);

        // Then
        assertThat(body)
                .as("Response should contain 'Hello' and 'World'")
                .contains("Hello")
                .contains("World")
                .startsWith("Hello")
                .endsWith("endpoints.");
    }

    @Test
    @DisplayName("Should respond consistently across multiple requests")
    void shouldRespondConsistentlyAcrossMultipleRequests() {
        // Given
        String url = "http://localhost:" + port + "/";
        String expectedResponse = "Hello World! Visit /actuator for monitoring endpoints.";

        // When & Then - Make 5 requests and verify consistency
        for (int i = 0; i < 5; i++) {
            String response = restTemplate.getForObject(url, String.class);
            assertThat(response)
                    .as("Response should be consistent across multiple requests (request #" + (i + 1) + ")")
                    .isEqualTo(expectedResponse);
        }
    }

    @Test
    @DisplayName("Should verify server is running on expected port")
    void shouldVerifyServerIsRunningOnExpectedPort() {
        // Then
        assertThat(port)
                .as("Server port should be greater than 0")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("Should have RestTemplate available")
    void shouldHaveRestTemplateAvailable() {
        // Then
        assertThat(restTemplate)
                .as("TestRestTemplate should be available")
                .isNotNull();
    }
}
