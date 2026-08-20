package com.jupiter.gym_app;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Map;

@Component
public class AuthFilter extends OncePerRequestFilter {

    // Spring's built-in web browser for making external API calls
    private final RestTemplate restTemplate = new RestTemplate();

    //TODO: Replace this with actual server URL
    private final String AUTH_SERVICE_URL = "http://localhost:8081/api/authorize";

    @Override
    protected void doFilterInternal (HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {

        // 1. Check if the request has an Authorization header
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer")) {
          response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
          response.getWriter().write("Missing or invalid token");
          return;
        }
        try {
          // 2. Prepare the walkie-talkie request to my dad's server
          HttpHeaders headers = new HttpHeaders();
          headers.set("Authorization", authHeader); //passes the token along
          HttpEntity entity = new HttpEntity<>(headers);

          // 3. Make the call to the Auth Service
          ResponseEntity authResponse = restTemplate.exchange(
                  AUTH_SERVICE_URL,
                  HttpMethod.POST,
                  entity,
                  Map.class
          );
          // 4. If successful, extract the user ID and attach it to the request
          if (authResponse.getStatusCode().is2xxSuccessful() && authResponse.getBody() != null) {
              // TODO: Adjust "id" if server calls it something else (like "userId" or "sub")
              Map<String, Object> responseBody = (Map<String, Object>) authResponse.getBody();
              String userId = (String) responseBody.get("id");
              // We stick the ID onto the request like a Post-It note for the Controller to read
              request.setAttribute("userId", userId);
              //Let the request through the tollbooth
              filterChain.doFilter(request, response);
          } else {
              response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
          }
        } catch (Exception e) {
          // If the auth server is down or rejects the token, block the request
          response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
          response.getWriter().write("Token validation failed");
        }
     }
    }
