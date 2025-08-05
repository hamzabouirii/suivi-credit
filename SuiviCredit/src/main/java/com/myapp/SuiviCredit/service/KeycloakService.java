package com.myapp.SuiviCredit.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class KeycloakService {

    @Value("${keycloak.auth-server-url}")
    private String keycloakUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    @Value("${keycloak.credentials.secret}")
    private String clientSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    public void createUser(String username, String password, String role) {
        String accessToken = getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> user = new HashMap<>();
        user.put("username", username);
        user.put("enabled", true);
        user.put("emailVerified", true);

        Map<String, String> credentials = new HashMap<>();
        credentials.put("type", "password");
        credentials.put("value", password);
        credentials.put("temporary", "false");

        user.put("credentials", List.of(credentials));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(user, headers);

        // Create user
        String createUserUrl = keycloakUrl + "/admin/realms/" + realm + "/users";
        ResponseEntity<Void> response = restTemplate.postForEntity(createUserUrl, request, Void.class);

        if (response.getStatusCode() == HttpStatus.CREATED) {
            System.out.println("✅ User created in Keycloak");

            // Get user ID
            String getUsersUrl = keycloakUrl + "/admin/realms/" + realm + "/users?username=" + username;
            ResponseEntity<List> usersResponse = restTemplate.exchange(getUsersUrl, HttpMethod.GET, new HttpEntity<>(headers), List.class);
            String userId = ((Map<String, String>) usersResponse.getBody().get(0)).get("id");

            // Assign role
            String roleUrl = keycloakUrl + "/admin/realms/" + realm + "/roles/" + role;
            ResponseEntity<Map> roleResp = restTemplate.exchange(roleUrl, HttpMethod.GET, new HttpEntity<>(headers), Map.class);

            Map<String, Object> roleRepresentation = new HashMap<>();
            roleRepresentation.put("id", roleResp.getBody().get("id"));
            roleRepresentation.put("name", role);

            String assignRoleUrl = keycloakUrl + "/admin/realms/" + realm + "/users/" + userId + "/role-mappings/realm";
            restTemplate.postForEntity(assignRoleUrl, new HttpEntity<>(List.of(roleRepresentation), headers), Void.class);

            System.out.println("🔐 Role assigned: " + role);
        } else {
            throw new RuntimeException("Failed to create user in Keycloak");
        }
    }

    private String getAccessToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        String tokenUrl = keycloakUrl + "/realms/master/protocol/openid-connect/token";

        String body = "client_id=admin-cli"
                + "&grant_type=password"
                + "&username=admin"
                + "&password=admin";

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(tokenUrl, HttpMethod.POST, request, Map.class);
        return (String) response.getBody().get("access_token");
    }
}
