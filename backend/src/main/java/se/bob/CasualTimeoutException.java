package se.bob;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class CasualTimeoutException extends WebApplicationException {

    public CasualTimeoutException(String message) {
        super(Response.status(Response.Status.GATEWAY_TIMEOUT)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ErrorResponse(message))
                .build());
    }
}
