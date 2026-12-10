package com.astrix.services.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Stateless REST resource illustrating JSON binding and boundary validation.
 */
@Path("/echo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class EchoResource {

    /** Request representation. */
    public record EchoRequest(
            @NotBlank @Size(max = 200) String message) {
    }

    /** Response representation. */
    public record EchoResponse(String message, String status) {
    }

    /**
     * Validates and returns the supplied message.
     *
     * @param request request representation
     * @return a JSON response
     */
    @POST
    public Response echo(@Valid EchoRequest request) {
        if (request == null || request.message() == null
                || request.message().isBlank() || request.message().length() > 200) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new EchoResponse("", "INVALID_MESSAGE"))
                    .build();
        }

        return Response.ok(new EchoResponse(request.message().strip(), "ACCEPTED")).build();
    }
}
