package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

/**
 * Integration tests using MockMvc for the Application endpoints.
 * MockMvc provides a more lightweight testing approach without starting a full HTTP server.
 * Uses AssertJ for assertions.
 */
@SpringBootTest
@DisplayName("Application MockMvc Integration Tests")
class ApplicationMockMvcIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Test
    @DisplayName("Should return 'Hello World!' when GET / is called using MockMvc")
    void shouldReturnHelloWorldWithMockMvc() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When & Then
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World! Visit /actuator for monitoring endpoints."));
    }

    @Test
    @DisplayName("Should have correct content type using MockMvc")
    void shouldHaveCorrectContentTypeWithMockMvc() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When & Then
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("text/plain;charset=UTF-8"));
    }

    @Test
    @DisplayName("Should verify response with AssertJ using MockMvc")
    void shouldVerifyResponseWithAssertJAndMockMvc() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When
        MvcResult result = mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andReturn();

        // Then
        String content = result.getResponse().getContentAsString();
        assertThat(content)
                .as("Response should match expected message")
                .isNotNull()
                .isNotEmpty()
                .isEqualTo("Hello World! Visit /actuator for monitoring endpoints.")
                .hasSize("Hello World! Visit /actuator for monitoring endpoints.".length())
                .startsWith("Hello")
                .endsWith("endpoints.")
                .contains("Hello", "World", "actuator");
    }

    @Test
    @DisplayName("Should verify HTTP status code with AssertJ")
    void shouldVerifyHttpStatusCodeWithAssertJ() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When
        MvcResult result = mockMvc.perform(get("/"))
                .andReturn();

        // Then
        int statusCode = result.getResponse().getStatus();
        assertThat(statusCode)
                .as("Status code should be 200")
                .isEqualTo(200)
                .isBetween(200, 299);
    }

    @Test
    @DisplayName("Should verify response headers with AssertJ")
    void shouldVerifyResponseHeadersWithAssertJ() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When
        MvcResult result = mockMvc.perform(get("/"))
                .andReturn();

        // Then
        String contentType = result.getResponse().getContentType();
        assertThat(contentType)
                .as("Content-Type header should be set")
                .isNotNull()
                .contains("text/plain")
                .contains("UTF-8");
    }

    @Test
    @DisplayName("Should handle GET request without errors")
    void shouldHandleGetRequestWithoutErrors() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When
        MvcResult result = mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andReturn();

        // Then
        assertThat(result.getResolvedException())
                .as("No exception should be thrown during request processing")
                .isNull();
    }

    @Test
    @DisplayName("Should verify response encoding with AssertJ")
    void shouldVerifyResponseEncodingWithAssertJ() throws Exception {
        // Given
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // When
        MvcResult result = mockMvc.perform(get("/"))
                .andReturn();

        // Then
        String encoding = result.getResponse().getCharacterEncoding();
        assertThat(encoding)
                .as("Character encoding should be UTF-8")
                .isNotNull()
                .isEqualToIgnoringCase("UTF-8");
    }

    @Test
    @DisplayName("Should verify WebApplicationContext is available")
    void shouldVerifyWebApplicationContextIsAvailable() {
        // Then
        assertThat(webApplicationContext)
                .as("WebApplicationContext should be autowired and available")
                .isNotNull();
    }
}
