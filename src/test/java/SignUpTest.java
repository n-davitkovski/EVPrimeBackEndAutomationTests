import client.EVPrimeClient;
import models.request.SignUpLoginRequest;
import org.junit.Test;
import io.restassured.response.Response;
import models.response.SignUpResponse;


import static org.junit.Assert.*;

public class SignUpTest {

    @Test
    public void signUpTest() {

        EVPrimeClient client = new EVPrimeClient();

        String uniqueEmail = "davitkovskinikola16@gmail.com" + System.currentTimeMillis() + "Developer#1103";

        SignUpLoginRequest request = SignUpLoginRequest.builder()
                .email("davitkovskinikola16@gmail.com")
                .password("Developer#1103")
                .build();

        Response response = client.signUp(request);

        response.then().log().all();

        assertEquals(422, response.statusCode());
    }
}
