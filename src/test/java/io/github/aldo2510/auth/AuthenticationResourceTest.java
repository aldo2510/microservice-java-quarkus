package io.github.aldo2510.auth;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.common.QuarkusTestResource;
import io.quarkus.test.oidc.server.OidcWiremockTestResource;
import io.quarkus.test.security.TestSecurity;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.containsString;

@QuarkusTest
@QuarkusTestResource(OidcWiremockTestResource.class)
class AuthenticationResourceTest {
    @Test
    void anonymousUserIsRedirectedToIdentityProvider() {
        given().redirects().follow(false)
                .when().get("/auth/me")
                .then().statusCode(302)
                .header("Location", containsString("/auth/realms/quarkus?"))
                .header("Location", containsString("code_challenge_method=S256"))
                .header("Set-Cookie", containsString("Secure"));
    }

    @Test
    @TestSecurity(user = "customer")
    void authenticatedUserCanSeeTheirIdentity() {
        given().when().get("/auth/me")
                .then().statusCode(200)
                .header("Cache-Control", "no-store")
                .body("name", equalTo("customer"));
    }
}
