package REST_API;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

public class Main {

    private static final String URL = "http://94.198.50.185:7081/api/users";

    public static void main(String[] args) {

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.getForEntity(URL, String.class);
        String sessionId = response.getHeaders().getFirst(HttpHeaders.SET_COOKIE);

        System.out.println("Session ID: " + sessionId);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Cookie", sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        User user = new User(3L, "James", "Brown", (byte) 25);
        HttpEntity<User> requestPost = new HttpEntity<>(user, headers);

        ResponseEntity<String> postResponse =
                restTemplate.exchange(URL, HttpMethod.POST, requestPost, String.class);

        String code1 = postResponse.getBody();
        System.out.println("POST code: " + code1);

        User updated = new User(3L, "Thomas", "Shelby", (byte) 25);
        HttpEntity<User> requestPut = new HttpEntity<>(updated, headers);

        ResponseEntity<String> putResponse =
                restTemplate.exchange(URL, HttpMethod.PUT, requestPut, String.class);

        String code2 = putResponse.getBody();
        System.out.println("PUT code: " + code2);

        HttpEntity<User> requestDelete = new HttpEntity<>(headers);

        ResponseEntity<String> deleteResponse =
                restTemplate.exchange(URL + "/3", HttpMethod.DELETE, requestDelete, String.class);

        String code3 = deleteResponse.getBody();
        System.out.println("DELETE code: " + code3);

        System.out.println("FINAL CODE = " + code1 + code2 + code3);
    }
}