package com.recruitment.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiSecurityTest {

    @Value("${local.server.port}")
    int port;

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(URI.create("http://localhost:" + port + path));
    }

    private int status(HttpRequest.Builder builder) throws Exception {
        return HttpClient.newHttpClient()
                .send(builder.build(), HttpResponse.BodyHandlers.discarding())
                .statusCode();
    }

    @Test
    void healthIsPublic() throws Exception {
        assertEquals(200, status(request("/api/health")));
    }

    @Test
    void jobsNeedLogin() throws Exception {
        assertEquals(401, status(request("/api/jobs")));
    }

    @Test
    void candidatesNeedLogin() throws Exception {
        assertEquals(401, status(request("/api/candidates")));
    }

    @Test
    void invalidRegistrationIsRejected() throws Exception {
        assertEquals(400, status(request("/api/recruiters/register")
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(
                        "{\"name\":\"\",\"email\":\"bad\",\"password\":\"1\"}"))));
    }
}