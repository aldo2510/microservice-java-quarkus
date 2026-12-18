package io.github.aldo2510.auth;

import io.quarkus.security.Authenticated;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
public class AuthenticationResource {
    @Inject
    SecurityIdentity identity;

    @GET
    @Path("/me")
    @Authenticated
    @Produces(MediaType.APPLICATION_JSON)
    public Response me() {
        return Response.ok(new User(identity.getPrincipal().getName()))
                .header("Cache-Control", "no-store")
                .build();
    }

    public record User(String name) {
    }
}
