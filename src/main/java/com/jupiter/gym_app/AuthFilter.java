package com.jupiter.gym_app;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Base64;
import java.util.Map;

@Component
public class AuthFilter extends OncePerRequestFilter {

    private final RestTemplate restTemplate = new RestTemplate();
    // Using the real URL from your Postman test!
    private final String AUTH_SERVICE_URL = "https://auth.lhamacorp.com/api/authorize";
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader);
            HttpEntity<String> entity = new HttpEntity<>(headers);

            // 1. Send the POST request to the walkie-talkie channel
            ResponseEntity<String> authResponse = restTemplate.exchange(
                    AUTH_SERVICE_URL,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            // 2. If his server gives a 200 OK, the token is legit!
            if (authResponse.getStatusCode().is2xxSuccessful()) {

                // 3. Isolate the token text and crack it open
                String token = authHeader.substring(7);
                String[] chunks = token.split("\\.");
                String payloadAsJson = new String(Base64.getUrlDecoder().decode(chunks[1]));

                // 4. TypeReference completely eliminates the yellow warning!
                Map<String, Object> payloadMap = objectMapper.readValue(payloadAsJson, new TypeReference<Map<String, Object>>() {});
                System.out.println("TOKEN PAYLOAD: " + payloadMap); //testing error 400

                // Look for the "id" first, but fall back to using the "sub" (username) if "id" is missing
                String userId = (String) payloadMap.getOrDefault("id", payloadMap.get("sub"));

                request.setAttribute("userId", userId);
                filterChain.doFilter(request, response);

            } else {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        }
    }
}