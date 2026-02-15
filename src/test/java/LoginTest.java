import client.EVPrimeClient;
import models.request.SignUpLoginRequest;
import io.restassured.response.Response;
import org.junit.Test;

import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void loginTest() {

        EVPrimeClient client = new EVPrimeClient();

        SignUpLoginRequest request = SignUpLoginRequest.builder()
                .email("davitkovskinikola16@gmail.com")
                .password("Developer#1103")
                .build();

        Response response = client.login(request);

        response.then().log().all();

        assertEquals(200, response.statusCode());
    }
}
