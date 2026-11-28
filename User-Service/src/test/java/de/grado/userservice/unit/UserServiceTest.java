package de.grado.userservice.unit;

import de.grado.userservice.dto.LoginResponse;
import de.grado.userservice.dto.UserRequest;
import de.grado.userservice.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.http.HttpMethod.POST;

class UserServiceTest
{
    @Test
    void loginSendsPasswordGrantToKeycloak()
    {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        UserService userService = new UserService(builder);
        ReflectionTestUtils.setField(userService, "serverUrl", "http://keycloak");
        ReflectionTestUtils.setField(userService, "realm", "test");
        ReflectionTestUtils.setField(userService, "clientId", "user-service");
        ReflectionTestUtils.setField(userService, "clientSecret", "secret");

        server.expect(requestTo("http://keycloak/realms/test/protocol/openid-connect/token"))
                .andExpect(method(POST))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(content().string(org.hamcrest.Matchers.allOf(
                        org.hamcrest.Matchers.containsString("grant_type=password"),
                        org.hamcrest.Matchers.containsString("username=matteo"),
                        org.hamcrest.Matchers.containsString("password=correct"))))
                .andRespond(withSuccess("""
                        {"access_token":"token","expires_in":300,"refresh_expires_in":600,"refresh_token":"refresh","token_type":"Bearer","scope":"openid"}
                        """, MediaType.APPLICATION_JSON));

        UserRequest request = new UserRequest();
        request.setUsername("matteo");
        request.setPassword("correct");

        LoginResponse response = userService.login(request);

        assertThat(response.accessToken()).isEqualTo("token");
        server.verify();
    }
}
